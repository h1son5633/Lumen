package com.songguomusic.app.player

import android.app.Notification
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.SystemClock
import coil3.SingletonImageLoader
import coil3.asDrawable
import coil3.request.ImageRequest
import coil3.request.SuccessResult
import coil3.request.allowHardware
import coil3.size.Scale
import com.songguomusic.app.R
import com.songguomusic.app.data.model.Song
import com.songguomusic.app.data.prefs.FluidLiveUpdatesFeatureConfig
import com.songguomusic.app.data.prefs.SettingsRepository
import com.songguomusic.app.util.ArtworkRequest
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.atomic.AtomicBoolean
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

/**
 * Coordinates all Android 16+ / ColorOS 16+ Fluid Cloud Live Update capsules:
 * 1. Sleep timer countdown (zero-polling native chronometer + periodic progress bar update)
 * 2. In-app APK update download & install-ready handoff
 * 3. Optional experimental short-text lyric capsule (off by default, throttled & deduplicated)
 */
@Singleton
class FluidLiveUpdateCoordinator @Inject constructor(
    @ApplicationContext private val context: Context,
    private val settingsRepository: SettingsRepository,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    @Volatile private var featureConfig: FluidLiveUpdatesFeatureConfig = FluidLiveUpdatesFeatureConfig()
    @Volatile private var liveLyricsEnabled: Boolean = true

    private val sleepTimerFeatureEnabled: Boolean
        get() = featureConfig.masterEnabled && featureConfig.sleepTimer
    private val updateDownloadFeatureEnabled: Boolean
        get() = featureConfig.masterEnabled && featureConfig.updateDownload
    private val experimentalLyricFeatureEnabled: Boolean
        get() = featureConfig.masterEnabled && featureConfig.experimentalLyric

    private val settingsObserved = AtomicBoolean(false)
    private val sleepTimerObserved = AtomicBoolean(false)

    private var sleepTimerTickJob: Job? = null
    private var updateReadyDismissJob: Job? = null
    private var expCoverLoadJob: Job? = null
    private var expLyricScrollJob: Job? = null

    @Volatile private var lastSleepTimerState: SleepTimerState = SleepTimerState()
    @Volatile private var lastExpLyricText: String = ""
    @Volatile private var lastExpLyricSubtitle: String = ""
    @Volatile private var lastExpLyricSongKey: String = ""
    @Volatile private var lastExpLyricPostElapsedMs: Long = 0L
    @Volatile private var cachedExpCoverKey: String? = null
    @Volatile private var cachedExpCoverBitmap: Bitmap? = null

    private fun ensureSettingsObserved() {
        if (!settingsObserved.compareAndSet(false, true)) return
        scope.launch {
            combine(
                settingsRepository.fluidLiveUpdatesFeatureConfig,
                settingsRepository.systemLiveLyricsEnabled,
            ) { features, liveLyrics -> features to liveLyrics }
                .collectLatest { (features, liveLyrics) ->
                    featureConfig = features
                    liveLyricsEnabled = liveLyrics
                    if (!sleepTimerFeatureEnabled) {
                        sleepTimerTickJob?.cancel()
                        sleepTimerTickJob = null
                        FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_SLEEP_TIMER)
                    } else if (lastSleepTimerState.isActive) {
                        refreshSleepTimerCapsule(lastSleepTimerState)
                    }
                    if (!updateDownloadFeatureEnabled) {
                        updateReadyDismissJob?.cancel()
                        FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_UPDATE_DOWNLOAD)
                    }
                    if (!experimentalLyricFeatureEnabled) {
                        clearExperimentalLyric()
                    }
                }
        }
    }

    internal fun attachSleepTimer(playerController: PlayerController) {
        ensureSettingsObserved()
        if (!sleepTimerObserved.compareAndSet(false, true)) return
        scope.launch {
            combine(
                playerController.sleepTimerState,
                settingsRepository.fluidLiveUpdatesFeatureConfig,
            ) { timer, features -> timer to features }
                .collectLatest { (timer, features) ->
                    lastSleepTimerState = timer
                    featureConfig = features
                    if (!sleepTimerFeatureEnabled || !timer.isActive || !FluidLiveUpdatePublisher.isPlatformSupported()) {
                        sleepTimerTickJob?.cancel()
                        sleepTimerTickJob = null
                        FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_SLEEP_TIMER)
                    } else {
                        refreshSleepTimerCapsule(timer)
                    }
                }
        }
    }

    private fun refreshSleepTimerCapsule(timer: SleepTimerState) {
        sleepTimerTickJob?.cancel()
        sleepTimerTickJob = scope.launch {
            while (sleepTimerFeatureEnabled && timer.isActive) {
                val now = System.currentTimeMillis()
                val remainingMs = timer.endEpochMs?.let { (it - now).coerceAtLeast(0L) } ?: 0L
                val shortChip = formatSleepTimerShortChip(remainingMs, timer.waitingForTrackEnd)
                val progress = computeSleepTimerProgress(
                    endEpochMs = timer.endEpochMs,
                    durationMinutes = timer.durationMinutes,
                    nowMs = now,
                    waitingForTrackEnd = timer.waitingForTrackEnd,
                )
                val title = if (timer.waitingForTrackEnd) "播完本曲后停止播放" else "Lumen 定时进行中"
                val detail = when {
                    timer.waitingForTrackEnd -> "当前曲目播放完毕后将自动暂停"
                    timer.finishCurrentTrack -> "倒计时结束后将播完当前歌曲"
                    else -> "倒计时结束后将自动暂停播放"
                }
                val actions = listOf(
                    FluidLiveActionSpec(
                        label = "+15 分钟",
                        pendingIntent = FluidLiveUpdatePublisher.actionBroadcastIntent(
                            context,
                            FLUID_ACTION_SLEEP_EXTEND_15M,
                            requestCode = 3101,
                        ),
                    ),
                    FluidLiveActionSpec(
                        label = "取消定时",
                        pendingIntent = FluidLiveUpdatePublisher.actionBroadcastIntent(
                            context,
                            FLUID_ACTION_SLEEP_CANCEL,
                            requestCode = 3102,
                        ),
                    ),
                )
                FluidLiveUpdatePublisher.postPromotedProgress(
                    context = context,
                    notificationId = FLUID_LIVE_UPDATE_NOTIFICATION_SLEEP_TIMER,
                    slotName = "sleep_timer",
                    smallIconRes = R.drawable.ic_live_sleep_timer,
                    title = title,
                    text = detail,
                    shortCriticalText = shortChip,
                    progress = progress,
                    segments = listOf(FluidProgressSegmentSpec(SLEEP_TIMER_PROGRESS_SCALE, COLOR_SLEEP_ACCENT)),
                    styledByProgress = !timer.waitingForTrackEnd,
                    ongoing = true,
                    category = Notification.CATEGORY_PROGRESS,
                    countdownEndEpochMs = if (timer.waitingForTrackEnd) null else timer.endEpochMs,
                    actions = actions,
                )
                if (timer.waitingForTrackEnd) break
                // Align to next minute boundary (> 60s left) or 15s steps (< 60s left) to minimize wakeups;
                // the expanded chronometer ticks locally in SystemUI with zero CPU wakeups.
                val nextDelayMs = when {
                    remainingMs <= 0L -> break
                    remainingMs <= 60_000L -> minOf(remainingMs, 15_000L).coerceAtLeast(1_000L)
                    else -> ((remainingMs % 60_000L).takeIf { it > 0L } ?: 60_000L).coerceIn(5_000L, 60_000L)
                }
                delay(nextDelayMs)
            }
        }
    }

    internal fun onUpdateDownloadProgress(versionName: String, percent: Int) {
        ensureSettingsObserved()
        if (!updateDownloadFeatureEnabled || !FluidLiveUpdatePublisher.isPlatformSupported()) return
        updateReadyDismissJob?.cancel()
        val clamped = percent.coerceIn(0, 100)
        val verifying = clamped >= 100
        val shortChip = formatDownloadShortChip("更新", clamped, verifying = verifying, completed = false)
        val title = if (verifying) "正在校验 Lumen v$versionName" else "正在下载 Lumen v$versionName"
        val detail = if (verifying) "校验安装包完整性与签名" else "已完成 $clamped%"
        val actions = if (!verifying) {
            listOf(
                FluidLiveActionSpec(
                    label = "取消下载",
                    pendingIntent = FluidLiveUpdatePublisher.actionBroadcastIntent(
                        context,
                        FLUID_ACTION_UPDATE_CANCEL,
                        requestCode = 3104,
                    ),
                ),
            )
        } else {
            emptyList()
        }
        FluidLiveUpdatePublisher.postPromotedProgress(
            context = context,
            notificationId = FLUID_LIVE_UPDATE_NOTIFICATION_UPDATE_DOWNLOAD,
            slotName = "update_download",
            smallIconRes = R.drawable.ic_live_update_download,
            title = title,
            text = detail,
            shortCriticalText = shortChip,
            progress = if (verifying) 960 else (clamped * 9).coerceIn(0, 900),
            segments = listOf(
                FluidProgressSegmentSpec(900, COLOR_UPDATE_DOWNLOAD),
                FluidProgressSegmentSpec(100, COLOR_MODEL_VERIFY),
            ),
            styledByProgress = true,
            ongoing = true,
            actions = actions,
        )
    }

    internal fun onUpdateReadyToInstall(versionName: String, directInstallIntent: Intent?) {
        ensureSettingsObserved()
        if (!updateDownloadFeatureEnabled || !FluidLiveUpdatePublisher.isPlatformSupported()) return
        val tapIntent = if (directInstallIntent != null && context.packageManager.canRequestPackageInstalls()) {
            PendingIntent.getActivity(
                context,
                3105,
                directInstallIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
        } else {
            FluidLiveUpdatePublisher.defaultAppContentIntent(context, 3106)
        }
        FluidLiveUpdatePublisher.postPromotedProgress(
            context = context,
            notificationId = FLUID_LIVE_UPDATE_NOTIFICATION_UPDATE_DOWNLOAD,
            slotName = "update_ready",
            smallIconRes = R.drawable.ic_live_update_download,
            title = "Lumen v$versionName 已就绪",
            text = "点击立即安装更新",
            shortCriticalText = "可安装",
            progress = 1000,
            segments = listOf(FluidProgressSegmentSpec(1000, COLOR_MODEL_VERIFY)),
            styledByProgress = false,
            ongoing = false,
            contentIntent = tapIntent,
        )
        updateReadyDismissJob?.cancel()
        updateReadyDismissJob = scope.launch {
            delay(30_000L)
            FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_UPDATE_DOWNLOAD)
        }
    }

    internal fun clearUpdateDownload() {
        updateReadyDismissJob?.cancel()
        FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_UPDATE_DOWNLOAD)
    }

    /**
     * Experimental opt-in short-text lyric capsule on Android 16+.
     * Uses compact promoted notification with real rounded album cover & clean typography
     * (no distracting progress bar or navigation tracker arrow), throttled & deduplicated.
     */
    internal fun onExperimentalLyricLine(
        song: Song,
        lineText: String,
        translation: String?,
        playing: Boolean,
    ) {
        ensureSettingsObserved()
        if (!playing || !experimentalLyricFeatureEnabled || !FluidLiveUpdatePublisher.isPlatformSupported()) {
            clearExperimentalLyric()
            return
        }
        val cleanLine = lineText.replace('\r', ' ').replace('\n', ' ').trim()
        if (cleanLine.isEmpty()) {
            clearExperimentalLyric()
            return
        }
        val songKey = song.stableKey
        val nowElapsed = SystemClock.elapsedRealtime()
        if (songKey == lastExpLyricSongKey && cleanLine == lastExpLyricText) return
        if (songKey == lastExpLyricSongKey && nowElapsed - lastExpLyricPostElapsedMs < EXPERIMENTAL_LYRIC_MIN_INTERVAL_MS) {
            return
        }
        val subtitle = translation?.trim()?.takeIf { it.isNotEmpty() && !it.equals(cleanLine, ignoreCase = true) }
            ?: listOf(song.title.trim(), song.displayArtist.trim()).filter { it.isNotEmpty() }.joinToString(" · ")
        lastExpLyricSongKey = songKey
        lastExpLyricText = cleanLine
        lastExpLyricSubtitle = subtitle
        lastExpLyricPostElapsedMs = nowElapsed

        if (cachedExpCoverKey != songKey) {
            cachedExpCoverKey = songKey
            cachedExpCoverBitmap = null
            loadExperimentalCoverAsync(song, songKey)
        }
        postExperimentalLyricCard(cleanLine, subtitle, cachedExpCoverBitmap)
    }

    private fun loadExperimentalCoverAsync(song: Song, expectedKey: String) {
        expCoverLoadJob?.cancel()
        val uri = song.albumArtUri.takeIf { it != Uri.EMPTY } ?: return
        expCoverLoadJob = scope.launch(Dispatchers.IO) {
            val rounded = runCatching {
                val request = ImageRequest.Builder(context)
                    .data(ArtworkRequest(uri))
                    .size(160)
                    .scale(Scale.FILL)
                    .allowHardware(false)
                    .build()
                val result = SingletonImageLoader.get(context).execute(request)
                val drawable = (result as? SuccessResult)?.image?.asDrawable(context.resources)
                val raw = (drawable as? BitmapDrawable)?.bitmap?.takeIf { !it.isRecycled }
                raw?.let { createRoundedCoverBitmap(it, sizePx = 144, radiusPx = 28f) }
            }.getOrNull() ?: return@launch
            if (cachedExpCoverKey == expectedKey && lastExpLyricSongKey == expectedKey && lastExpLyricText.isNotEmpty()) {
                cachedExpCoverBitmap = rounded
                // While the chip window is scrolling, the scroll loop picks the cover up on its
                // next tick; reposting here would restart the scroll from the line start.
                if (expLyricScrollJob?.isActive != true) {
                    postExperimentalLyricCard(lastExpLyricText, lastExpLyricSubtitle, rounded)
                }
            }
        }
    }

    /**
     * Capsule layout: music-note icon on the left, fixed ~10-CJK-char window on the right.
     * Lines longer than the window scroll left inside it (one code point per tick, reposting the
     * same notification); the system chip has no native marquee, so the window is advanced here.
     * Short lines post once and stay still. The expanded card still shows the full line as title.
     */
    private fun postExperimentalLyricCard(line: String, subtitle: String, cover: Bitmap?) {
        expLyricScrollJob?.cancel()
        expLyricScrollJob = null
        val maxOffset = lyricChipMaxOffset(line)
        if (maxOffset <= 0) {
            postExperimentalLyricChip(lyricChipWindow(line, 0), line, subtitle, cover)
            return
        }
        expLyricScrollJob = scope.launch {
            var offset = 0
            while (true) {
                postExperimentalLyricChip(
                    lyricChipWindow(line, offset),
                    line,
                    subtitle,
                    cachedExpCoverBitmap ?: cover,
                )
                if (offset >= maxOffset) break
                offset++
                delay(EXPERIMENTAL_LYRIC_SCROLL_STEP_MS)
            }
        }
    }

    private fun postExperimentalLyricChip(windowText: String, line: String, subtitle: String, cover: Bitmap?) {
        FluidLiveUpdatePublisher.postPromotedCompactCard(
            context = context,
            notificationId = FLUID_LIVE_UPDATE_NOTIFICATION_EXPERIMENTAL_LYRIC,
            slotName = "experimental_lyric",
            smallIconRes = R.drawable.ic_live_lyric_capsule,
            title = line,
            text = subtitle,
            shortCriticalText = windowText,
            largeIcon = cover,
            ongoing = true,
            category = Notification.CATEGORY_STATUS,
            actions = emptyList(),
        )
    }

    private fun createRoundedCoverBitmap(source: Bitmap, sizePx: Int, radiusPx: Float): Bitmap {
        val output = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(output)
        val paint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
        val rect = RectF(0f, 0f, sizePx.toFloat(), sizePx.toFloat())
        canvas.drawRoundRect(rect, radiusPx, radiusPx, paint)
        paint.xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC_IN)
        val srcSize = minOf(source.width, source.height).coerceAtLeast(1)
        val left = (source.width - srcSize) / 2
        val top = (source.height - srcSize) / 2
        canvas.drawBitmap(
            source,
            Rect(left, top, left + srcSize, top + srcSize),
            Rect(0, 0, sizePx, sizePx),
            paint,
        )
        return output
    }

    internal fun clearExperimentalLyric() {
        expLyricScrollJob?.cancel()
        expLyricScrollJob = null
        expCoverLoadJob?.cancel()
        expCoverLoadJob = null
        cachedExpCoverKey = null
        cachedExpCoverBitmap = null
        if (lastExpLyricText.isEmpty() && lastExpLyricSongKey.isEmpty()) {
            FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_EXPERIMENTAL_LYRIC)
            return
        }
        lastExpLyricText = ""
        lastExpLyricSubtitle = ""
        lastExpLyricSongKey = ""
        lastExpLyricPostElapsedMs = 0L
        FluidLiveUpdatePublisher.cancel(context, FLUID_LIVE_UPDATE_NOTIFICATION_EXPERIMENTAL_LYRIC)
    }

    private companion object {
        const val EXPERIMENTAL_LYRIC_MIN_INTERVAL_MS = 1_200L
        /** Chip window scroll step: one code point left every 400 ms. */
        const val EXPERIMENTAL_LYRIC_SCROLL_STEP_MS = 400L
        val COLOR_SLEEP_ACCENT = Color.parseColor("#5B8C75")
        val COLOR_MODEL_DOWNLOAD = Color.parseColor("#4D79A8")
        val COLOR_MODEL_VERIFY = Color.parseColor("#3E9B6E")
        val COLOR_UPDATE_DOWNLOAD = Color.parseColor("#D96B52")
        val COLOR_LYRIC_ACCENT = Color.parseColor("#6B8F78")
    }
}

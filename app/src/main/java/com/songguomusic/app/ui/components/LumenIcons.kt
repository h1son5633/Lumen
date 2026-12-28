package com.songguomusic.app.ui.components

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Lumen 图标集：照苹果 SF Symbols 路数重绘的实心饱满字形（24 网格、圆角收尾、
 * 无珍珠高光）。语义与原 Soft Liquid 图标一致，只换 artwork；尺寸、tint、
 * 选中态颜色与布局仍由调用点决定。填充色为黑，实际颜色由 Icon/SoftLiquidIcon
 * 的 tint 决定。
 */
object LumenIcons {

    val Play: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenPlay", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.2f, 5.4f)
                quadTo(8.2f, 4.1f, 9.4f, 4.8f)
                lineTo(18.4f, 10.7f)
                quadTo(19.5f, 12.0f, 18.4f, 13.3f)
                lineTo(9.4f, 19.2f)
                quadTo(8.2f, 19.9f, 8.2f, 18.6f)
                close()
            }
        }.build()
    }

    val Pause: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenPause", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.0f, 5.0f)
                lineTo(8.2f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 9.9f, 6.7f)
                lineTo(9.9f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 8.2f, 19.0f)
                lineTo(8.0f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 6.3f, 17.3f)
                lineTo(6.3f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 8.0f, 5.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.8f, 5.0f)
                lineTo(16.0f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 17.7f, 6.7f)
                lineTo(17.7f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 16.0f, 19.0f)
                lineTo(15.8f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 14.1f, 17.3f)
                lineTo(14.1f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 15.8f, 5.0f)
                close()
            }
        }.build()
    }

    val Previous: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenPrevious", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.6f, 5.6f)
                lineTo(5.9f, 5.6f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 7.3f, 7.0f)
                lineTo(7.3f, 17.0f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 5.9f, 18.4f)
                lineTo(5.6f, 18.4f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 4.2f, 17.0f)
                lineTo(4.2f, 7.0f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 5.6f, 5.6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.6f, 6.2f)
                quadTo(19.6f, 5.0f, 18.5f, 5.7f)
                lineTo(9.8f, 10.9f)
                quadTo(8.7f, 12.0f, 9.8f, 13.1f)
                lineTo(18.5f, 18.3f)
                quadTo(19.6f, 19.0f, 19.6f, 17.8f)
                close()
            }
        }.build()
    }

    val Next: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenNext", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.1f, 5.6f)
                lineTo(18.4f, 5.6f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 19.8f, 7.0f)
                lineTo(19.8f, 17.0f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 18.4f, 18.4f)
                lineTo(18.1f, 18.4f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 16.7f, 17.0f)
                lineTo(16.7f, 7.0f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 18.1f, 5.6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.4f, 6.2f)
                quadTo(4.4f, 5.0f, 5.5f, 5.7f)
                lineTo(14.2f, 10.9f)
                quadTo(15.3f, 12.0f, 14.2f, 13.1f)
                lineTo(5.5f, 18.3f)
                quadTo(4.4f, 19.0f, 4.4f, 17.8f)
                close()
            }
        }.build()
    }

    val PlayNext: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenPlayNext", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.6f, 6.2f)
                quadTo(4.6f, 5.0f, 5.7f, 5.7f)
                lineTo(14.0f, 10.9f)
                quadTo(15.1f, 12.0f, 14.0f, 13.1f)
                lineTo(5.7f, 18.3f)
                quadTo(4.6f, 19.0f, 4.6f, 17.8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.3f, 5.6f)
                lineTo(18.6f, 5.6f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 20.0f, 7.0f)
                lineTo(20.0f, 17.0f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 18.6f, 18.4f)
                lineTo(18.3f, 18.4f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 16.9f, 17.0f)
                lineTo(16.9f, 7.0f)
                arcTo(1.4f, 1.4f, 0.0f, false, true, 18.3f, 5.6f)
                close()
            }
        }.build()
    }

    val Shuffle: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenShuffle", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.8f, 6.8f)
                lineTo(7.6f, 6.8f)
                curveTo(11.6f, 6.8f, 12.4f, 17.2f, 16.4f, 17.2f)
                lineTo(19.2f, 17.2f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(16.9f, 14.9f)
                lineTo(19.4f, 17.2f)
                lineTo(16.9f, 19.5f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.8f, 17.2f)
                lineTo(7.6f, 17.2f)
                curveTo(11.6f, 17.2f, 12.4f, 6.8f, 16.4f, 6.8f)
                lineTo(19.2f, 6.8f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(16.9f, 4.5f)
                lineTo(19.4f, 6.8f)
                lineTo(16.9f, 9.1f)
            }
        }.build()
    }

    val LoopAll: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenLoopAll", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(16.4f, 4.6f)
                lineTo(19.6f, 7.8f)
                lineTo(16.4f, 11.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(19.6f, 7.8f)
                lineTo(8.6f, 7.8f)
                arcTo(3.8f, 3.8f, 0.0f, false, false, 4.8f, 11.6f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(7.6f, 19.4f)
                lineTo(4.4f, 16.2f)
                lineTo(7.6f, 13.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.4f, 16.2f)
                lineTo(15.4f, 16.2f)
                arcTo(3.8f, 3.8f, 0.0f, false, false, 19.2f, 12.4f)
            }
        }.build()
    }

    val RepeatOne: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenRepeatOne", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(16.4f, 4.6f)
                lineTo(19.6f, 7.8f)
                lineTo(16.4f, 11.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(19.6f, 7.8f)
                lineTo(8.6f, 7.8f)
                arcTo(3.8f, 3.8f, 0.0f, false, false, 4.8f, 11.6f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(7.6f, 19.4f)
                lineTo(4.4f, 16.2f)
                lineTo(7.6f, 13.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.4f, 16.2f)
                lineTo(15.4f, 16.2f)
                arcTo(3.8f, 3.8f, 0.0f, false, false, 19.2f, 12.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(10.9f, 10.5f)
                lineTo(12.1f, 9.5f)
                lineTo(12.1f, 14.8f)
            }
        }.build()
    }

    val Sequential: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenSequential", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 6.2f)
                lineTo(13.5f, 6.2f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 12.0f)
                lineTo(13.5f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 17.8f)
                lineTo(13.5f, 17.8f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(16.4f, 8.7f)
                lineTo(20.5f, 11.5f)
                quadTo(21.0f, 12.0f, 20.5f, 12.5f)
                lineTo(16.4f, 15.3f)
                quadTo(15.7f, 15.7f, 15.7f, 14.9f)
                lineTo(15.7f, 9.1f)
                quadTo(15.7f, 8.3f, 16.4f, 8.7f)
                close()
            }
        }.build()
    }

    val Queue: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenQueue", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(3.45f, 6.4f)
                arcTo(1.55f, 1.55f, 0.0f, true, false, 6.55f, 6.4f)
                arcTo(1.55f, 1.55f, 0.0f, true, false, 3.45f, 6.4f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(3.45f, 12.0f)
                arcTo(1.55f, 1.55f, 0.0f, true, false, 6.55f, 12.0f)
                arcTo(1.55f, 1.55f, 0.0f, true, false, 3.45f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(3.45f, 17.6f)
                arcTo(1.55f, 1.55f, 0.0f, true, false, 6.55f, 17.6f)
                arcTo(1.55f, 1.55f, 0.0f, true, false, 3.45f, 17.6f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(9.6f, 6.4f)
                lineTo(20.0f, 6.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(9.6f, 12.0f)
                lineTo(20.0f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(9.6f, 17.6f)
                lineTo(20.0f, 17.6f)
            }
        }.build()
    }

    val Timer: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenTimer", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.7f, 12.0f)
                arcTo(8.3f, 8.3f, 0.0f, true, false, 20.3f, 12.0f)
                arcTo(8.3f, 8.3f, 0.0f, true, false, 3.7f, 12.0f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 7.6f)
                lineTo(12.0f, 12.2f)
                lineTo(15.4f, 14.2f)
            }
        }.build()
    }

    val Comment: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenComment", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.8f, 4.2f)
                lineTo(16.2f, 4.2f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 20.4f, 8.4f)
                lineTo(20.4f, 12.2f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 16.2f, 16.4f)
                lineTo(10.8f, 16.4f)
                lineTo(6.4f, 20.3f)
                quadTo(5.5f, 21.0f, 5.6f, 19.9f)
                lineTo(6.0f, 16.1f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 3.6f, 12.2f)
                lineTo(3.6f, 8.4f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 7.8f, 4.2f)
                close()
            }
        }.build()
    }

    val Settings: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenSettings", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(9.2f, 5.25f)
                quadTo(10.27f, 4.8f, 10.53f, 3.59f)
                quadTo(10.78f, 2.38f, 12.0f, 2.38f)
                quadTo(13.22f, 2.38f, 13.47f, 3.59f)
                quadTo(13.73f, 4.8f, 14.8f, 5.25f)
                quadTo(15.87f, 5.69f, 16.91f, 5.01f)
                quadTo(17.95f, 4.34f, 18.8f, 5.2f)
                quadTo(19.66f, 6.05f, 18.99f, 7.09f)
                quadTo(18.31f, 8.13f, 18.75f, 9.2f)
                quadTo(19.2f, 10.27f, 20.41f, 10.53f)
                quadTo(21.62f, 10.78f, 21.62f, 12.0f)
                quadTo(21.62f, 13.22f, 20.41f, 13.47f)
                quadTo(19.2f, 13.73f, 18.75f, 14.8f)
                quadTo(18.31f, 15.87f, 18.99f, 16.91f)
                quadTo(19.66f, 17.95f, 18.8f, 18.8f)
                quadTo(17.95f, 19.66f, 16.91f, 18.99f)
                quadTo(15.87f, 18.31f, 14.8f, 18.75f)
                quadTo(13.73f, 19.2f, 13.47f, 20.41f)
                quadTo(13.22f, 21.62f, 12.0f, 21.62f)
                quadTo(10.78f, 21.62f, 10.53f, 20.41f)
                quadTo(10.27f, 19.2f, 9.2f, 18.75f)
                quadTo(8.13f, 18.31f, 7.09f, 18.99f)
                quadTo(6.05f, 19.66f, 5.2f, 18.8f)
                quadTo(4.34f, 17.95f, 5.01f, 16.91f)
                quadTo(5.69f, 15.87f, 5.25f, 14.8f)
                quadTo(4.8f, 13.73f, 3.59f, 13.47f)
                quadTo(2.38f, 13.22f, 2.38f, 12.0f)
                quadTo(2.38f, 10.78f, 3.59f, 10.53f)
                quadTo(4.8f, 10.27f, 5.25f, 9.2f)
                quadTo(5.69f, 8.13f, 5.01f, 7.09f)
                quadTo(4.34f, 6.05f, 5.2f, 5.2f)
                quadTo(6.05f, 4.34f, 7.09f, 5.01f)
                quadTo(8.13f, 5.69f, 9.2f, 5.25f)
                close()
                moveTo(8.9f, 12.0f)
                arcTo(3.1f, 3.1f, 0.0f, true, false, 15.1f, 12.0f)
                arcTo(3.1f, 3.1f, 0.0f, true, false, 8.9f, 12.0f)
                close()
            }
        }.build()
    }

    val Home: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenHome", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0f, 3.8f)
                lineTo(20.5f, 11.0f)
                quadTo(21.1f, 11.6f, 20.3f, 11.6f)
                lineTo(18.8f, 11.6f)
                lineTo(18.8f, 19.2f)
                quadTo(18.8f, 20.4f, 17.6f, 20.4f)
                lineTo(14.2f, 20.4f)
                lineTo(14.2f, 15.4f)
                quadTo(14.2f, 14.2f, 13.0f, 14.2f)
                lineTo(11.0f, 14.2f)
                quadTo(9.8f, 14.2f, 9.8f, 15.4f)
                lineTo(9.8f, 20.4f)
                lineTo(6.4f, 20.4f)
                quadTo(5.2f, 20.4f, 5.2f, 19.2f)
                lineTo(5.2f, 11.6f)
                lineTo(3.7f, 11.6f)
                quadTo(2.9f, 11.6f, 3.5f, 11.0f)
                close()
            }
        }.build()
    }

    val Library: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenLibrary", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.9f, 5.0f)
                lineTo(6.2f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 7.9f, 6.7f)
                lineTo(7.9f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 6.2f, 19.0f)
                lineTo(5.9f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 4.2f, 17.3f)
                lineTo(4.2f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 5.9f, 5.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.85f, 5.0f)
                lineTo(12.15f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 13.85f, 6.7f)
                lineTo(13.85f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 12.15f, 19.0f)
                lineTo(11.85f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 10.15f, 17.3f)
                lineTo(10.15f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 11.85f, 5.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.8f, 5.0f)
                lineTo(18.1f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 19.8f, 6.7f)
                lineTo(19.8f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 18.1f, 19.0f)
                lineTo(17.8f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 16.1f, 17.3f)
                lineTo(16.1f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 17.8f, 5.0f)
                close()
            }
        }.build()
    }

    val Immersive: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenImmersive", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.9f, 15.4f)
                arcTo(8.7f, 8.7f, 0.0f, true, true, 8.6f, 4.1f)
                arcTo(7.0f, 7.0f, 0.0f, true, false, 19.9f, 15.4f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(17.6f, 2.6f)
                quadTo(18.2f, 4.8f, 20.4f, 5.4f)
                quadTo(18.2f, 6.0f, 17.6f, 8.2f)
                quadTo(17.0f, 6.0f, 14.8f, 5.4f)
                quadTo(17.0f, 4.8f, 17.6f, 2.6f)
                close()
            }
        }.build()
    }

    val User: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenUser", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.9f, 8.1f)
                arcTo(4.1f, 4.1f, 0.0f, true, false, 16.1f, 8.1f)
                arcTo(4.1f, 4.1f, 0.0f, true, false, 7.9f, 8.1f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.4f, 20.6f)
                curveTo(4.4f, 16.4f, 7.9f, 14.1f, 12.0f, 14.1f)
                curveTo(16.1f, 14.1f, 19.6f, 16.4f, 19.6f, 20.6f)
                close()
            }
        }.build()
    }

    val Appearance: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenAppearance", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.7f, 12.0f)
                arcTo(8.3f, 8.3f, 0.0f, true, false, 20.3f, 12.0f)
                arcTo(8.3f, 8.3f, 0.0f, true, false, 3.7f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0f, 3.7f)
                arcTo(8.3f, 8.3f, 0.0f, false, false, 12.0f, 20.3f)
                close()
            }
        }.build()
    }

    val PlaybackSearch: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenPlaybackSearch", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.8f, 10.6f)
                arcTo(6.8f, 6.8f, 0.0f, true, false, 17.4f, 10.6f)
                arcTo(6.8f, 6.8f, 0.0f, true, false, 3.8f, 10.6f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.7f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(15.7f, 15.7f)
                lineTo(20.4f, 20.4f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.3f, 8.3f)
                lineTo(13.3f, 10.6f)
                lineTo(9.3f, 12.9f)
                quadTo(8.8f, 13.2f, 8.8f, 12.6f)
                lineTo(8.8f, 8.6f)
                quadTo(8.8f, 8.0f, 9.3f, 8.3f)
                close()
            }
        }.build()
    }

    val ListeningArchive: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenListeningArchive", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(7.6f, 3.8f)
                lineTo(16.4f, 3.8f)
                arcTo(2.6f, 2.6f, 0.0f, false, true, 19.0f, 6.4f)
                lineTo(19.0f, 17.6f)
                arcTo(2.6f, 2.6f, 0.0f, false, true, 16.4f, 20.2f)
                lineTo(7.6f, 20.2f)
                arcTo(2.6f, 2.6f, 0.0f, false, true, 5.0f, 17.6f)
                lineTo(5.0f, 6.4f)
                arcTo(2.6f, 2.6f, 0.0f, false, true, 7.6f, 3.8f)
                close()
                moveTo(8.2f, 15.8f)
                arcTo(2.2f, 1.8f, 0.0f, true, false, 12.6f, 15.8f)
                arcTo(2.2f, 1.8f, 0.0f, true, false, 8.2f, 15.8f)
                close()
                moveTo(12.8f, 8.4f)
                lineTo(12.9f, 8.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 13.7f, 9.2f)
                lineTo(13.7f, 15.0f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 12.9f, 15.8f)
                lineTo(12.8f, 15.8f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 12.0f, 15.0f)
                lineTo(12.0f, 9.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 12.8f, 8.4f)
                close()
                moveTo(13.7f, 8.4f)
                curveTo(15.4f, 8.9f, 16.3f, 10.2f, 16.4f, 12.0f)
                curveTo(15.5f, 10.8f, 14.7f, 10.1f, 13.7f, 9.8f)
                close()
            }
        }.build()
    }

    val BackupRestore: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenBackupRestore", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(8.6f, 11.4f)
                lineTo(8.6f, 4.8f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(6.2f, 7.2f)
                lineTo(8.6f, 4.6f)
                lineTo(11.0f, 7.2f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(15.4f, 4.8f)
                lineTo(15.4f, 11.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(13.0f, 9.0f)
                lineTo(15.4f, 11.6f)
                lineTo(17.8f, 9.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 14.6f)
                lineTo(4.0f, 18.6f)
                arcTo(1.9f, 1.9f, 0.0f, false, false, 5.9f, 20.5f)
                lineTo(18.1f, 20.5f)
                arcTo(1.9f, 1.9f, 0.0f, false, false, 20.0f, 18.6f)
                lineTo(20.0f, 14.6f)
            }
        }.build()
    }

    val UpdateDownload: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenUpdateDownload", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 3.8f)
                lineTo(12.0f, 14.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(7.4f, 10.2f)
                lineTo(12.0f, 14.8f)
                lineTo(16.6f, 10.2f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.4f, 16.8f)
                lineTo(4.4f, 18.8f)
                arcTo(1.9f, 1.9f, 0.0f, false, false, 6.3f, 20.7f)
                lineTo(17.7f, 20.7f)
                arcTo(1.9f, 1.9f, 0.0f, false, false, 19.6f, 18.8f)
                lineTo(19.6f, 16.8f)
            }
        }.build()
    }

    val Statement: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenStatement", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(12.0f, 3.4f)
                lineTo(19.0f, 5.8f)
                lineTo(19.0f, 11.4f)
                curveTo(19.0f, 16.4f, 16.0f, 19.4f, 12.0f, 20.8f)
                curveTo(8.0f, 19.4f, 5.0f, 16.4f, 5.0f, 11.4f)
                lineTo(5.0f, 5.8f)
                close()
                moveTo(8.2f, 11.7f)
                lineTo(9.5f, 10.5f)
                lineTo(11.1f, 12.3f)
                lineTo(14.9f, 8.5f)
                lineTo(16.1f, 9.7f)
                lineTo(11.2f, 15.3f)
                close()
            }
        }.build()
    }

    val Album: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenAlbum", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(3.4f, 12.0f)
                arcTo(8.6f, 8.6f, 0.0f, true, false, 20.6f, 12.0f)
                arcTo(8.6f, 8.6f, 0.0f, true, false, 3.4f, 12.0f)
                close()
                moveTo(6.5f, 12.0f)
                arcTo(5.5f, 5.5f, 0.0f, true, false, 17.5f, 12.0f)
                arcTo(5.5f, 5.5f, 0.0f, true, false, 6.5f, 12.0f)
                close()
                moveTo(9.6f, 12.0f)
                arcTo(2.4f, 2.4f, 0.0f, true, false, 14.4f, 12.0f)
                arcTo(2.4f, 2.4f, 0.0f, true, false, 9.6f, 12.0f)
                close()
            }
        }.build()
    }


    val Roam: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenRoam", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(5.0f, 11.9f)
                arcTo(6.7f, 6.7f, 0.0f, true, false, 18.4f, 11.9f)
                arcTo(6.7f, 6.7f, 0.0f, true, false, 5.0f, 11.9f)
                close()
                moveTo(9.35f, 11.9f)
                arcTo(2.35f, 2.35f, 0.0f, true, false, 14.05f, 11.9f)
                arcTo(2.35f, 2.35f, 0.0f, true, false, 9.35f, 11.9f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 1.9f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(2.5f, 14.8f)
                curveTo(1.7f, 12.9f, 4.5f, 10.0f, 9.6f, 8.0f)
                curveTo(14.7f, 6.0f, 19.7f, 5.8f, 20.9f, 7.6f)
                curveTo(22.1f, 9.4f, 19.1f, 12.6f, 13.8f, 14.7f)
                curveTo(8.6f, 16.8f, 3.5f, 16.7f, 2.5f, 14.8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.9f, 14.8f)
                quadTo(19.15f, 14.1f, 19.4f, 14.8f)
                lineTo(20.0f, 16.4f)
                lineTo(21.6f, 17.0f)
                quadTo(22.3f, 17.25f, 21.6f, 17.5f)
                lineTo(20.0f, 18.1f)
                lineTo(19.4f, 19.7f)
                quadTo(19.15f, 20.4f, 18.9f, 19.7f)
                lineTo(18.3f, 18.1f)
                lineTo(16.7f, 17.5f)
                quadTo(16.0f, 17.25f, 16.7f, 17.0f)
                lineTo(18.3f, 16.4f)
                close()
            }
        }.build()
    }

    val Heartbeat: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenHeartbeat", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(12.0f, 20.9f)
                curveTo(11.6f, 20.9f, 11.2f, 20.75f, 10.85f, 20.45f)
                curveTo(6.15f, 16.45f, 2.5f, 13.25f, 2.5f, 8.95f)
                curveTo(2.5f, 5.65f, 5.05f, 3.2f, 8.2f, 3.2f)
                curveTo(9.95f, 3.2f, 11.35f, 4.0f, 12.0f, 5.15f)
                curveTo(12.65f, 4.0f, 14.05f, 3.2f, 15.8f, 3.2f)
                curveTo(18.95f, 3.2f, 21.5f, 5.65f, 21.5f, 8.95f)
                curveTo(21.5f, 13.25f, 17.85f, 16.45f, 13.15f, 20.45f)
                curveTo(12.8f, 20.75f, 12.4f, 20.9f, 12.0f, 20.9f)
                close()
                moveTo(5.5f, 10.65f)
                curveTo(5.1f, 10.65f, 4.8f, 10.95f, 4.8f, 11.35f)
                curveTo(4.8f, 11.75f, 5.1f, 12.05f, 5.5f, 12.05f)
                lineTo(8.05f, 12.05f)
                curveTo(8.35f, 12.05f, 8.62f, 11.86f, 8.72f, 11.58f)
                lineTo(9.65f, 9.05f)
                lineTo(11.25f, 14.65f)
                curveTo(11.35f, 14.98f, 11.65f, 15.2f, 11.98f, 15.2f)
                curveTo(12.31f, 15.2f, 12.6f, 14.97f, 12.69f, 14.65f)
                lineTo(13.92f, 10.35f)
                lineTo(14.55f, 11.65f)
                curveTo(14.68f, 11.9f, 14.94f, 12.05f, 15.22f, 12.05f)
                lineTo(18.5f, 12.05f)
                curveTo(18.9f, 12.05f, 19.2f, 11.75f, 19.2f, 11.35f)
                curveTo(19.2f, 10.95f, 18.9f, 10.65f, 18.5f, 10.65f)
                lineTo(15.68f, 10.65f)
                lineTo(14.55f, 8.35f)
                curveTo(14.41f, 8.08f, 14.13f, 7.92f, 13.83f, 7.95f)
                curveTo(13.53f, 7.98f, 13.28f, 8.19f, 13.19f, 8.48f)
                lineTo(11.98f, 12.7f)
                lineTo(10.38f, 7.15f)
                curveTo(10.29f, 6.83f, 10.0f, 6.6f, 9.67f, 6.6f)
                curveTo(9.34f, 6.6f, 9.05f, 6.81f, 8.95f, 7.12f)
                lineTo(7.52f, 10.65f)
                lineTo(5.5f, 10.65f)
                close()
            }
        }.build()
    }

    val FavoriteFilled: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenFavoriteFilled", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0f, 20.3f)
                curveTo(6.0f, 16.2f, 3.6f, 13.0f, 3.6f, 9.6f)
                curveTo(3.6f, 6.8f, 5.7f, 4.8f, 8.2f, 4.8f)
                curveTo(11.4f, 4.8f, 11.2f, 5.6f, 12.0f, 6.8f)
                curveTo(12.8f, 5.6f, 12.6f, 4.8f, 15.8f, 4.8f)
                curveTo(18.3f, 4.8f, 20.4f, 6.8f, 20.4f, 9.6f)
                curveTo(20.4f, 13.0f, 18.0f, 16.2f, 12.0f, 20.3f)
                close()
            }
        }.build()
    }

    val FavoriteOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenFavoriteOutline", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(12.0f, 20.3f)
                curveTo(6.0f, 16.2f, 3.6f, 13.0f, 3.6f, 9.6f)
                curveTo(3.6f, 6.8f, 5.7f, 4.8f, 8.2f, 4.8f)
                curveTo(11.4f, 4.8f, 11.2f, 5.6f, 12.0f, 6.8f)
                curveTo(12.8f, 5.6f, 12.6f, 4.8f, 15.8f, 4.8f)
                curveTo(18.3f, 4.8f, 20.4f, 6.8f, 20.4f, 9.6f)
                curveTo(20.4f, 13.0f, 18.0f, 16.2f, 12.0f, 20.3f)
                close()
                moveTo(12.0f, 18.25f)
                curveTo(7.56f, 15.21f, 5.78f, 12.84f, 5.78f, 10.33f)
                curveTo(5.78f, 8.26f, 7.34f, 6.78f, 9.19f, 6.78f)
                curveTo(11.56f, 6.78f, 11.41f, 7.37f, 12.0f, 8.26f)
                curveTo(12.59f, 7.37f, 12.44f, 6.78f, 14.81f, 6.78f)
                curveTo(16.66f, 6.78f, 18.22f, 8.26f, 18.22f, 10.33f)
                curveTo(18.22f, 12.84f, 16.44f, 15.21f, 12.0f, 18.25f)
                close()
            }
        }.build()
    }

    val Close: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenClose", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(6.0f, 6.0f)
                lineTo(18.0f, 18.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(18.0f, 6.0f)
                lineTo(6.0f, 18.0f)
            }
        }.build()
    }

    val ArrowBack: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenArrowBack", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(19.5f, 12.0f)
                lineTo(5.4f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(11.0f, 5.6f)
                lineTo(4.8f, 12.0f)
                lineTo(11.0f, 18.4f)
            }
        }.build()
    }

    val Search: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenSearch", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.2f, 10.8f)
                arcTo(6.6f, 6.6f, 0.0f, true, false, 17.4f, 10.8f)
                arcTo(6.6f, 6.6f, 0.0f, true, false, 4.2f, 10.8f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.7f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(15.8f, 15.8f)
                lineTo(20.4f, 20.4f)
            }
        }.build()
    }

    val Check: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenCheck", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.7f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.8f, 12.6f)
                lineTo(9.8f, 17.4f)
                lineTo(19.2f, 6.8f)
            }
        }.build()
    }

    val Refresh: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenRefresh", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(18.8f, 8.6f)
                arcTo(7.5f, 7.5f, 0.0f, true, true, 12.0f, 4.5f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.7f, 9.8f)
                lineTo(15.7f, 7.1f)
                lineTo(18.3f, 5.1f)
                close()
            }
        }.build()
    }

    val Delete: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenDelete", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.6f, 3.6f)
                lineTo(13.4f, 3.6f)
                arcTo(1.3f, 1.3f, 0.0f, false, true, 14.7f, 4.9f)
                lineTo(14.7f, 5.1f)
                arcTo(1.3f, 1.3f, 0.0f, false, true, 13.4f, 6.4f)
                lineTo(10.6f, 6.4f)
                arcTo(1.3f, 1.3f, 0.0f, false, true, 9.3f, 5.1f)
                lineTo(9.3f, 4.9f)
                arcTo(1.3f, 1.3f, 0.0f, false, true, 10.6f, 3.6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.1f, 6.4f)
                lineTo(18.9f, 6.4f)
                arcTo(1.1f, 1.1f, 0.0f, false, true, 20.0f, 7.5f)
                lineTo(20.0f, 7.6f)
                arcTo(1.1f, 1.1f, 0.0f, false, true, 18.9f, 8.7f)
                lineTo(5.1f, 8.7f)
                arcTo(1.1f, 1.1f, 0.0f, false, true, 4.0f, 7.6f)
                lineTo(4.0f, 7.5f)
                arcTo(1.1f, 1.1f, 0.0f, false, true, 5.1f, 6.4f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(6.1f, 10.2f)
                lineTo(6.9f, 19.3f)
                quadTo(7.0f, 20.4f, 8.1f, 20.4f)
                lineTo(15.9f, 20.4f)
                quadTo(17.0f, 20.4f, 17.1f, 19.3f)
                lineTo(17.9f, 10.2f)
                close()
                moveTo(10.0f, 12.4f)
                lineTo(10.0f, 12.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 10.8f, 13.2f)
                lineTo(10.8f, 17.0f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 10.0f, 17.8f)
                lineTo(10.0f, 17.8f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 9.2f, 17.0f)
                lineTo(9.2f, 13.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 10.0f, 12.4f)
                close()
                moveTo(14.0f, 12.4f)
                lineTo(14.0f, 12.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 14.8f, 13.2f)
                lineTo(14.8f, 17.0f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 14.0f, 17.8f)
                lineTo(14.0f, 17.8f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 13.2f, 17.0f)
                lineTo(13.2f, 13.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 14.0f, 12.4f)
                close()
            }
        }.build()
    }

    val DeleteOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenDeleteOutline", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(9.6f, 6.4f)
                lineTo(9.6f, 5.2f)
                quadTo(9.6f, 4.0f, 10.8f, 4.0f)
                lineTo(13.2f, 4.0f)
                quadTo(14.4f, 4.0f, 14.4f, 5.2f)
                lineTo(14.4f, 6.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.2f, 6.6f)
                lineTo(19.8f, 6.6f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(6.4f, 9.4f)
                lineTo(7.1f, 18.9f)
                quadTo(7.2f, 20.2f, 8.5f, 20.2f)
                lineTo(15.5f, 20.2f)
                quadTo(16.8f, 20.2f, 16.9f, 18.9f)
                lineTo(17.6f, 9.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(10.0f, 12.2f)
                lineTo(10.2f, 17.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(14.0f, 12.2f)
                lineTo(13.8f, 17.4f)
            }
        }.build()
    }

    val KeyboardArrowRight: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenKeyboardArrowRight", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(9.0f, 5.0f)
                lineTo(16.0f, 12.0f)
                lineTo(9.0f, 19.0f)
            }
        }.build()
    }

    val KeyboardArrowDown: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenKeyboardArrowDown", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 9.0f)
                lineTo(12.0f, 16.0f)
                lineTo(19.0f, 9.0f)
            }
        }.build()
    }

    val KeyboardArrowUp: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenKeyboardArrowUp", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 15.0f)
                lineTo(12.0f, 8.0f)
                lineTo(19.0f, 15.0f)
            }
        }.build()
    }

    val ChevronRight: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenChevronRight", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.9f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(9.5f, 5.5f)
                lineTo(15.5f, 12.0f)
                lineTo(9.5f, 18.5f)
            }
        }.build()
    }

    val Add: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenAdd", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 5.0f)
                lineTo(12.0f, 19.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 12.0f)
                lineTo(19.0f, 12.0f)
            }
        }.build()
    }

    val Remove: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenRemove", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 12.0f)
                lineTo(19.0f, 12.0f)
            }
        }.build()
    }

    val PlaylistAdd: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenPlaylistAdd", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 6.4f)
                lineTo(14.0f, 6.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 12.0f)
                lineTo(14.0f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 17.6f)
                lineTo(10.0f, 17.6f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(17.2f, 14.2f)
                lineTo(17.2f, 20.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(14.3f, 17.1f)
                lineTo(20.1f, 17.1f)
            }
        }.build()
    }

    val MoreHoriz: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenMoreHoriz", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(3.3f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 7.1f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 3.3f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.1f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 13.9f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 10.1f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(16.9f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 20.7f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 16.9f, 12.0f)
                close()
            }
        }.build()
    }

    val MoreVert: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenMoreVert", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.1f, 5.2f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 13.9f, 5.2f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 10.1f, 5.2f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.1f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 13.9f, 12.0f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 10.1f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.1f, 18.8f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 13.9f, 18.8f)
                arcTo(1.9f, 1.9f, 0.0f, true, false, 10.1f, 18.8f)
                close()
            }
        }.build()
    }

    val Info: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenInfo", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.7f, 12.0f)
                arcTo(8.3f, 8.3f, 0.0f, true, false, 20.3f, 12.0f)
                arcTo(8.3f, 8.3f, 0.0f, true, false, 3.7f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(10.5f, 8.0f)
                arcTo(1.5f, 1.5f, 0.0f, true, false, 13.5f, 8.0f)
                arcTo(1.5f, 1.5f, 0.0f, true, false, 10.5f, 8.0f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 11.4f)
                lineTo(12.0f, 16.8f)
            }
        }.build()
    }

    val Lock: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenLock", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.6f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(8.2f, 10.6f)
                lineTo(8.2f, 7.9f)
                arcTo(3.8f, 3.8f, 0.0f, false, true, 15.8f, 7.9f)
                lineTo(15.8f, 10.6f)
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(7.8f, 10.4f)
                lineTo(16.2f, 10.4f)
                arcTo(2.4f, 2.4f, 0.0f, false, true, 18.6f, 12.8f)
                lineTo(18.6f, 17.6f)
                arcTo(2.4f, 2.4f, 0.0f, false, true, 16.2f, 20.0f)
                lineTo(7.8f, 20.0f)
                arcTo(2.4f, 2.4f, 0.0f, false, true, 5.4f, 17.6f)
                lineTo(5.4f, 12.8f)
                arcTo(2.4f, 2.4f, 0.0f, false, true, 7.8f, 10.4f)
                close()
                moveTo(10.3f, 14.4f)
                arcTo(1.7f, 1.7f, 0.0f, true, false, 13.7f, 14.4f)
                arcTo(1.7f, 1.7f, 0.0f, true, false, 10.3f, 14.4f)
                close()
                moveTo(12.0f, 14.4f)
                lineTo(12.0f, 14.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 12.8f, 15.2f)
                lineTo(12.8f, 16.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 12.0f, 17.2f)
                lineTo(12.0f, 17.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 11.2f, 16.4f)
                lineTo(11.2f, 15.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 12.0f, 14.4f)
                close()
            }
        }.build()
    }

    val Tune: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenTune", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 7.0f)
                lineTo(20.0f, 7.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 12.0f)
                lineTo(20.0f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 17.0f)
                lineTo(20.0f, 17.0f)
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(6.7f, 7.0f)
                arcTo(2.3f, 2.3f, 0.0f, true, false, 11.3f, 7.0f)
                arcTo(2.3f, 2.3f, 0.0f, true, false, 6.7f, 7.0f)
                close()
                moveTo(8.0f, 7.0f)
                arcTo(1.0f, 1.0f, 0.0f, true, false, 10.0f, 7.0f)
                arcTo(1.0f, 1.0f, 0.0f, true, false, 8.0f, 7.0f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(13.2f, 12.0f)
                arcTo(2.3f, 2.3f, 0.0f, true, false, 17.8f, 12.0f)
                arcTo(2.3f, 2.3f, 0.0f, true, false, 13.2f, 12.0f)
                close()
                moveTo(14.5f, 12.0f)
                arcTo(1.0f, 1.0f, 0.0f, true, false, 16.5f, 12.0f)
                arcTo(1.0f, 1.0f, 0.0f, true, false, 14.5f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(5.2f, 17.0f)
                arcTo(2.3f, 2.3f, 0.0f, true, false, 9.8f, 17.0f)
                arcTo(2.3f, 2.3f, 0.0f, true, false, 5.2f, 17.0f)
                close()
                moveTo(6.5f, 17.0f)
                arcTo(1.0f, 1.0f, 0.0f, true, false, 8.5f, 17.0f)
                arcTo(1.0f, 1.0f, 0.0f, true, false, 6.5f, 17.0f)
                close()
            }
        }.build()
    }

    val QueueMusic: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenQueueMusic", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 6.4f)
                lineTo(15.0f, 6.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 11.0f)
                lineTo(15.0f, 11.0f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.1f, 17.8f)
                arcTo(2.5f, 2.0f, 0.0f, true, false, 18.1f, 17.8f)
                arcTo(2.5f, 2.0f, 0.0f, true, false, 13.1f, 17.8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.1f, 11.2f)
                lineTo(18.2f, 11.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 19.0f, 12.0f)
                lineTo(19.0f, 17.0f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 18.2f, 17.8f)
                lineTo(18.1f, 17.8f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 17.3f, 17.0f)
                lineTo(17.3f, 12.0f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 18.1f, 11.2f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(19.0f, 11.2f)
                curveTo(20.2f, 11.6f, 20.8f, 12.6f, 20.9f, 14.0f)
                curveTo(20.2f, 13.1f, 19.6f, 12.6f, 19.0f, 12.4f)
                close()
            }
        }.build()
    }

    val MusicNote: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenMusicNote", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.9f, 17.4f)
                arcTo(3.1f, 2.5f, 0.0f, true, false, 12.1f, 17.4f)
                arcTo(3.1f, 2.5f, 0.0f, true, false, 5.9f, 17.4f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.1f, 4.6f)
                lineTo(12.2f, 4.6f)
                arcTo(0.9f, 0.9f, 0.0f, false, true, 13.1f, 5.5f)
                lineTo(13.1f, 16.5f)
                arcTo(0.9f, 0.9f, 0.0f, false, true, 12.2f, 17.4f)
                lineTo(12.1f, 17.4f)
                arcTo(0.9f, 0.9f, 0.0f, false, true, 11.2f, 16.5f)
                lineTo(11.2f, 5.5f)
                arcTo(0.9f, 0.9f, 0.0f, false, true, 12.1f, 4.6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.1f, 4.6f)
                curveTo(16.0f, 5.4f, 17.6f, 7.6f, 17.8f, 10.8f)
                curveTo(16.2f, 8.7f, 14.8f, 7.6f, 13.1f, 7.2f)
                close()
            }
        }.build()
    }

    val Lyrics: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenLyrics", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 6.5f)
                lineTo(19.0f, 6.5f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 11.0f)
                lineTo(19.0f, 11.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 15.5f)
                lineTo(12.5f, 15.5f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(13.2f, 18.2f)
                arcTo(2.4f, 1.9f, 0.0f, true, false, 18.0f, 18.2f)
                arcTo(2.4f, 1.9f, 0.0f, true, false, 13.2f, 18.2f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.0f, 12.4f)
                lineTo(18.0f, 12.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 18.8f, 13.2f)
                lineTo(18.8f, 17.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 18.0f, 18.2f)
                lineTo(18.0f, 18.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 17.2f, 17.4f)
                lineTo(17.2f, 13.2f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 18.0f, 12.4f)
                close()
            }
        }.build()
    }

    val Edit: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenEdit", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black), pathFillType = PathFillType.EvenOdd) {
                moveTo(15.9f, 4.1f)
                lineTo(19.9f, 8.1f)
                lineTo(9.7f, 18.3f)
                lineTo(4.5f, 19.7f)
                lineTo(5.9f, 14.5f)
                close()
                moveTo(14.2f, 6.6f)
                lineTo(17.4f, 9.8f)
                lineTo(16.1f, 11.1f)
                lineTo(12.9f, 7.9f)
                close()
            }
        }.build()
    }

    val Cloud: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenCloud", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(7.2f, 18.8f)
                arcTo(4.5f, 4.5f, 0.0f, false, true, 6.4f, 10.0f)
                arcTo(6.1f, 6.1f, 0.0f, false, true, 18.1f, 8.8f)
                arcTo(4.3f, 4.3f, 0.0f, false, true, 17.6f, 18.8f)
                close()
            }
        }.build()
    }

    val CloudOff: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenCloudOff", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(7.2f, 18.8f)
                arcTo(4.5f, 4.5f, 0.0f, false, true, 6.4f, 10.0f)
                arcTo(6.1f, 6.1f, 0.0f, false, true, 18.1f, 8.8f)
                arcTo(4.3f, 4.3f, 0.0f, false, true, 17.6f, 18.8f)
                lineTo(7.2f, 18.8f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.5f, 4.5f)
                lineTo(19.5f, 19.5f)
            }
        }.build()
    }

    val Checklist: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenChecklist", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.8f, 6.5f)
                lineTo(5.4f, 8.1f)
                lineTo(8.0f, 4.7f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(11.0f, 6.4f)
                lineTo(20.0f, 6.4f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.8f, 12.0f)
                lineTo(5.4f, 13.6f)
                lineTo(8.0f, 10.2f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(11.0f, 12.0f)
                lineTo(20.0f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(3.8f, 17.5f)
                lineTo(5.4f, 19.1f)
                lineTo(8.0f, 15.7f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(11.0f, 17.6f)
                lineTo(20.0f, 17.6f)
            }
        }.build()
    }

    val Sort: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenSort", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 6.0f)
                lineTo(14.5f, 6.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 11.0f)
                lineTo(11.5f, 11.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(4.0f, 16.0f)
                lineTo(8.5f, 16.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(17.5f, 5.0f)
                lineTo(17.5f, 17.8f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(14.8f, 15.2f)
                lineTo(17.5f, 18.0f)
                lineTo(20.2f, 15.2f)
            }
        }.build()
    }

    val Logout: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenLogout", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(14.0f, 4.5f)
                lineTo(7.0f, 4.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, false, 5.0f, 6.5f)
                lineTo(5.0f, 17.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, false, 7.0f, 19.5f)
                lineTo(14.0f, 19.5f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(10.5f, 12.0f)
                lineTo(19.4f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(16.3f, 8.8f)
                lineTo(19.6f, 12.0f)
                lineTo(16.3f, 15.2f)
            }
        }.build()
    }

    val MyLocation: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenMyLocation", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.2f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.6f, 12.0f)
                arcTo(6.4f, 6.4f, 0.0f, true, false, 18.4f, 12.0f)
                arcTo(6.4f, 6.4f, 0.0f, true, false, 5.6f, 12.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(9.8f, 12.0f)
                arcTo(2.2f, 2.2f, 0.0f, true, false, 14.2f, 12.0f)
                arcTo(2.2f, 2.2f, 0.0f, true, false, 9.8f, 12.0f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 2.8f)
                lineTo(12.0f, 5.6f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 18.4f)
                lineTo(12.0f, 21.2f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(2.8f, 12.0f)
                lineTo(5.6f, 12.0f)
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.4f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(18.4f, 12.0f)
                lineTo(21.2f, 12.0f)
            }
        }.build()
    }

    val Headphones: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenHeadphones", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.5f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.2f, 17.2f)
                lineTo(5.2f, 13.2f)
                arcTo(6.8f, 6.8f, 0.0f, false, true, 18.8f, 13.2f)
                lineTo(18.8f, 17.2f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.3f, 13.6f)
                lineTo(5.4f, 13.6f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 7.2f, 15.4f)
                lineTo(7.2f, 18.4f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 5.4f, 20.2f)
                lineTo(5.3f, 20.2f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 3.5f, 18.4f)
                lineTo(3.5f, 15.4f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 5.3f, 13.6f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(18.6f, 13.6f)
                lineTo(18.7f, 13.6f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 20.5f, 15.4f)
                lineTo(20.5f, 18.4f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 18.7f, 20.2f)
                lineTo(18.6f, 20.2f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 16.8f, 18.4f)
                lineTo(16.8f, 15.4f)
                arcTo(1.8f, 1.8f, 0.0f, false, true, 18.6f, 13.6f)
                close()
            }
        }.build()
    }

    val ViewAgenda: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenViewAgenda", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.6f, 4.5f)
                lineTo(17.4f, 4.5f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 19.5f, 6.6f)
                lineTo(19.5f, 8.6f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 17.4f, 10.7f)
                lineTo(6.6f, 10.7f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 4.5f, 8.6f)
                lineTo(4.5f, 6.6f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 6.6f, 4.5f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.6f, 13.3f)
                lineTo(17.4f, 13.3f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 19.5f, 15.4f)
                lineTo(19.5f, 17.4f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 17.4f, 19.5f)
                lineTo(6.6f, 19.5f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 4.5f, 17.4f)
                lineTo(4.5f, 15.4f)
                arcTo(2.1f, 2.1f, 0.0f, false, true, 6.6f, 13.3f)
                close()
            }
        }.build()
    }

    val History: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenHistory", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(5.0f, 10.8f)
                arcTo(7.4f, 7.4f, 0.0f, true, true, 6.6f, 17.4f)
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(4.3f, 11.7f)
                lineTo(5.7f, 7.3f)
                lineTo(8.9f, 10.1f)
                close()
            }
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(12.0f, 8.2f)
                lineTo(12.0f, 12.4f)
                lineTo(15.0f, 14.2f)
            }
        }.build()
    }

    val GridView: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenGridView", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.5f, 4.5f)
                lineTo(9.2f, 4.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 11.2f, 6.5f)
                lineTo(11.2f, 9.2f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 9.2f, 11.2f)
                lineTo(6.5f, 11.2f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 4.5f, 9.2f)
                lineTo(4.5f, 6.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 6.5f, 4.5f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.8f, 4.5f)
                lineTo(17.5f, 4.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 19.5f, 6.5f)
                lineTo(19.5f, 9.2f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 17.5f, 11.2f)
                lineTo(14.8f, 11.2f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 12.8f, 9.2f)
                lineTo(12.8f, 6.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 14.8f, 4.5f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(6.5f, 12.8f)
                lineTo(9.2f, 12.8f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 11.2f, 14.8f)
                lineTo(11.2f, 17.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 9.2f, 19.5f)
                lineTo(6.5f, 19.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 4.5f, 17.5f)
                lineTo(4.5f, 14.8f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 6.5f, 12.8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(14.8f, 12.8f)
                lineTo(17.5f, 12.8f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 19.5f, 14.8f)
                lineTo(19.5f, 17.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 17.5f, 19.5f)
                lineTo(14.8f, 19.5f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 12.8f, 17.5f)
                lineTo(12.8f, 14.8f)
                arcTo(2.0f, 2.0f, 0.0f, false, true, 14.8f, 12.8f)
                close()
            }
        }.build()
    }

    val ChatBubbleOutline: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenChatBubbleOutline", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = null, stroke = SolidColor(Color.Black), strokeLineWidth = 2.3f, strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round) {
                moveTo(7.8f, 4.2f)
                lineTo(16.2f, 4.2f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 20.4f, 8.4f)
                lineTo(20.4f, 12.2f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 16.2f, 16.4f)
                lineTo(10.8f, 16.4f)
                lineTo(6.4f, 20.3f)
                quadTo(5.5f, 21.0f, 5.6f, 19.9f)
                lineTo(6.0f, 16.1f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 3.6f, 12.2f)
                lineTo(3.6f, 8.4f)
                arcTo(4.2f, 4.2f, 0.0f, false, true, 7.8f, 4.2f)
                close()
            }
        }.build()
    }

    val LibraryMusic: ImageVector by lazy {
        ImageVector.Builder(
            name = "LumenLibraryMusic", defaultWidth = 24.dp, defaultHeight = 24.dp,
            viewportWidth = 24f, viewportHeight = 24f,
        ).apply {
            path(fill = SolidColor(Color.Black)) {
                moveTo(5.9f, 5.0f)
                lineTo(6.2f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 7.9f, 6.7f)
                lineTo(7.9f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 6.2f, 19.0f)
                lineTo(5.9f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 4.2f, 17.3f)
                lineTo(4.2f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 5.9f, 5.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(11.85f, 5.0f)
                lineTo(12.15f, 5.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 13.85f, 6.7f)
                lineTo(13.85f, 17.3f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 12.15f, 19.0f)
                lineTo(11.85f, 19.0f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 10.15f, 17.3f)
                lineTo(10.15f, 6.7f)
                arcTo(1.7f, 1.7f, 0.0f, false, true, 11.85f, 5.0f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(15.1f, 16.8f)
                arcTo(2.5f, 2.0f, 0.0f, true, false, 20.1f, 16.8f)
                arcTo(2.5f, 2.0f, 0.0f, true, false, 15.1f, 16.8f)
                close()
            }
            path(fill = SolidColor(Color.Black)) {
                moveTo(20.1f, 9.6f)
                lineTo(20.2f, 9.6f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 21.0f, 10.4f)
                lineTo(21.0f, 16.0f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 20.2f, 16.8f)
                lineTo(20.1f, 16.8f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 19.3f, 16.0f)
                lineTo(19.3f, 10.4f)
                arcTo(0.8f, 0.8f, 0.0f, false, true, 20.1f, 9.6f)
                close()
            }
        }.build()
    }
}

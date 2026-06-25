package com.l2b.vendor.core.designsystem.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/** Figma: thin outline notification glyphs, 24×24 viewport. */
private const val NotificationIconStroke = 1.2f

private fun notificationIcon(
    name: String,
    block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit,
): ImageVector = ImageVector.Builder(
    name = name,
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f,
).apply {
    path(
        fill = null,
        stroke = SolidColor(Color.Black),
        strokeLineWidth = NotificationIconStroke,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathBuilder = block,
    )
}.build()

object NotificationIcons {
    val Alert: ImageVector = notificationIcon("NotificationAlert") {
        moveTo(12f, 2f)
        curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
        curveTo(2f, 17.52f, 6.48f, 22f, 12f, 22f)
        curveTo(17.52f, 22f, 22f, 17.52f, 22f, 12f)
        curveTo(22f, 6.48f, 17.52f, 2f, 12f, 2f)
        moveTo(12f, 7f)
        verticalLineTo(13f)
        moveTo(12f, 16f)
        horizontalLineTo(12.01f)
    }

    val LockKey: ImageVector = notificationIcon("NotificationLockKey") {
        moveTo(7f, 10f)
        verticalLineTo(8f)
        curveTo(7f, 5.79f, 8.79f, 4f, 11f, 4f)
        curveTo(13.21f, 4f, 15f, 5.79f, 15f, 8f)
        verticalLineTo(10f)
        moveTo(6f, 10f)
        horizontalLineTo(16f)
        curveTo(17.1f, 10f, 18f, 10.9f, 18f, 12f)
        verticalLineTo(17f)
        curveTo(18f, 18.1f, 17.1f, 19f, 16f, 19f)
        horizontalLineTo(6f)
        curveTo(4.9f, 19f, 4f, 18.1f, 4f, 17f)
        verticalLineTo(12f)
        curveTo(4f, 10.9f, 4.9f, 10f, 6f, 10f)
        moveTo(19.5f, 13.5f)
        lineTo(21f, 15f)
        moveTo(21f, 15f)
        lineTo(19.5f, 16.5f)
        moveTo(21f, 15f)
        horizontalLineTo(17.5f)
    }
}

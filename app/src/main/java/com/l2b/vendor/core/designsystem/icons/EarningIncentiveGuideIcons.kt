package com.l2b.vendor.core.designsystem.icons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors

/** Figma: 0.8px stroke, Neutral2 (#4B4B4B), 24×24 viewport, no fill. */
private const val GuideIconStroke = 0.8f

private fun guideIcon(
    name: String,
    color: Color,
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
        stroke = SolidColor(color),
        strokeLineWidth = GuideIconStroke,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathBuilder = block,
    )
}.build()

object EarningIncentiveGuideIcons {
    val Share: ImageVector = guideIcon("GuideShare", L2BColors.Neutral2) {
        moveTo(22f, 2f)
        lineTo(11f, 13f)
        moveTo(22f, 2f)
        lineTo(2f, 9f)
        lineTo(11f, 13f)
        moveTo(11f, 13f)
        lineTo(15f, 22f)
        lineTo(22f, 2f)
    }

    val Link: ImageVector = guideIcon("GuideLink", L2BColors.Neutral2) {
        moveTo(10.13f, 13.87f)
        lineTo(13.87f, 10.13f)
        moveTo(8.4f, 15.6f)
        curveTo(6.61f, 13.81f, 6.61f, 10.9f, 8.4f, 9.11f)
        lineTo(9.51f, 8f)
        moveTo(15.6f, 8.4f)
        curveTo(17.39f, 10.19f, 17.39f, 13.1f, 15.6f, 14.89f)
        lineTo(14.49f, 16f)
        moveTo(9.11f, 8.4f)
        lineTo(8f, 9.51f)
        moveTo(14.89f, 15.6f)
        lineTo(16f, 14.49f)
    }

    val Team: ImageVector = guideIcon("GuideTeam", L2BColors.Neutral2) {
        moveTo(12f, 12f)
        curveTo(13.66f, 12f, 15f, 10.66f, 15f, 9f)
        curveTo(15f, 7.34f, 13.66f, 6f, 12f, 6f)
        curveTo(10.34f, 6f, 9f, 7.34f, 9f, 9f)
        curveTo(9f, 10.66f, 10.34f, 12f, 12f, 12f)
        moveTo(12f, 14f)
        curveTo(8.67f, 14f, 3f, 15.79f, 3f, 19f)
        verticalLineTo(20f)
        horizontalLineTo(21f)
        verticalLineTo(19f)
        curveTo(21f, 15.79f, 15.33f, 14f, 12f, 14f)
        moveTo(18f, 8f)
        horizontalLineTo(16f)
        verticalLineTo(10f)
        horizontalLineTo(14f)
        verticalLineTo(12f)
        horizontalLineTo(16f)
        verticalLineTo(14f)
        horizontalLineTo(18f)
        verticalLineTo(12f)
        horizontalLineTo(20f)
        verticalLineTo(10f)
        horizontalLineTo(18f)
        verticalLineTo(8f)
    }
}

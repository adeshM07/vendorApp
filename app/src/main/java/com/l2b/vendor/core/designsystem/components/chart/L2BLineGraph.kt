package com.l2b.vendor.core.designsystem.components.chart

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors

@Composable
fun L2BLineGraph(
    points: List<Float>,
    modifier: Modifier = Modifier,
    lineColor: Color = L2BColors.Success1,
    fillColor: Color = L2BColors.Success3.copy(alpha = 0.45f),
    lineWidth: Dp = 2.dp,
    showFill: Boolean = true,
) {
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas

        val normalized = points.map { it.coerceIn(0f, 1f) }
        val stepX = size.width / (normalized.size - 1)
        val offsets = normalized.mapIndexed { index, value ->
            Offset(
                x = index * stepX,
                y = size.height - (value * size.height),
            )
        }

        val linePath = buildSmoothLinePath(offsets)
        if (showFill) {
            val fillPath = Path().apply {
                addPath(linePath)
                lineTo(offsets.last().x, size.height)
                lineTo(offsets.first().x, size.height)
                close()
            }
            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(
                    colors = listOf(fillColor, Color.Transparent),
                    startY = offsets.minOf { it.y },
                    endY = size.height,
                ),
            )
        }

        drawPath(
            path = linePath,
            color = lineColor,
            style = Stroke(width = lineWidth.toPx(), cap = StrokeCap.Round),
        )
    }
}

private fun buildSmoothLinePath(points: List<Offset>): Path {
    val path = Path()
    path.moveTo(points.first().x, points.first().y)

    for (index in 0 until points.lastIndex) {
        val current = points[index]
        val next = points[index + 1]
        val controlX = (current.x + next.x) / 2f
        path.cubicTo(
            controlX,
            current.y,
            controlX,
            next.y,
            next.x,
            next.y,
        )
    }

    return path
}

@Preview(showBackground = true)
@Composable
private fun L2BLineGraphPreview() {
    AppTheme {
        L2BLineGraph(
            points = listOf(0.35f, 0.42f, 0.38f, 0.55f, 0.48f, 0.62f, 0.58f, 0.72f),
            modifier = Modifier
                .width(96.dp)
                .height(40.dp),
        )
    }
}

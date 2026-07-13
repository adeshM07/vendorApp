package com.l2b.vendor.feature.materials.presentation.screen.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.feature.materials.presentation.state.MaterialsCurrentEarningBreakdown
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningBreakdownLine

private val breakdownPopupBackground = Color(0xFFFFF6E8)
private val breakdownPopupWidth = 168.dp

@Composable
fun MaterialsEarningBreakdownPopup(
    breakdown: MaterialsCurrentEarningBreakdown,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.width(breakdownPopupWidth),
        shape = RoundedCornerShape(12.dp),
        color = breakdownPopupBackground.copy(alpha = 0.96f),
        shadowElevation = 8.dp,
        tonalElevation = 0.dp,
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
            breakdown.lines.forEach { line ->
                MaterialsEarningBreakdownLineItem(line = line)
            }
            MaterialsEarningBreakdownDashedDivider(
                modifier = Modifier.padding(vertical = 8.dp),
            )
            MaterialsEarningBreakdownLineItem(
                line = MaterialsEarningBreakdownLine(
                    label = breakdown.netRevenueLabel,
                    amount = breakdown.netRevenueAmount,
                ),
            )
        }
    }
}

@Composable
private fun MaterialsEarningBreakdownLineItem(
    line: MaterialsEarningBreakdownLine,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
    ) {
        Text(
            text = line.label,
            fontFamily = ExoFontFamily,
            fontWeight = FontWeight.Normal,
            fontSize = 10.sp,
            lineHeight = 12.sp,
            color = L2BColors.Neutral3,
        )
        Text(
            text = line.amount,
            fontFamily = ExoFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            lineHeight = 16.sp,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(top = 2.dp),
        )
    }
}

@Composable
private fun MaterialsEarningBreakdownDashedDivider(
    modifier: Modifier = Modifier,
) {
    val dividerColor = L2BColors.Neutral5
    androidx.compose.foundation.layout.Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .drawBehind {
                drawLine(
                    color = dividerColor,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, 0f),
                    strokeWidth = 1.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)),
                )
            },
    )
}

package com.l2b.vendor.core.ui.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

data class BillLineItem(
    val label: String,
    val amount: String,
    val amountColor: Color? = null,
)

@Composable
fun BillSummaryBlock(
    items: List<BillLineItem>,
    totalLabel: String,
    totalAmount: String,
    modifier: Modifier = Modifier,
    boldTotal: Boolean = false,
) {
    val totalWeight = if (boldTotal) FontWeight.SemiBold else FontWeight.Medium
    Column(modifier = modifier.fillMaxWidth()) {
        items.forEach { item ->
            BillSummaryRow(
                label = item.label,
                amount = item.amount,
                amountColor = item.amountColor,
            )
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = L2BDimens.spacingMd))
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = totalLabel,
                style = L2BTheme.typography.subTitle.copy(
                    fontSize = 12.sp,
                    fontWeight = totalWeight,
                ),
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = totalAmount,
                style = L2BTheme.typography.subTitle.copy(
                    fontSize = 12.sp,
                    fontWeight = totalWeight,
                ),
                color = L2BColors.Neutral1,
            )
        }
    }
}

@Composable
private fun BillSummaryRow(
    label: String,
    amount: String,
    amountColor: Color? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = L2BDimens.spacingXs),
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = amount,
            style = L2BTheme.typography.subTitle,
            color = amountColor ?: MaterialTheme.colorScheme.onBackground,
        )
    }
}

package com.l2b.vendor.core.ui.details

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import androidx.compose.ui.text.font.FontWeight
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BBillSummaryCard(
    items: List<BillLineItem>,
    totalLabel: String,
    totalAmount: String,
    onDownloadInvoiceClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ReceiptLong,
                contentDescription = null,
                tint = L2BColors.Neutral2,
                modifier = Modifier.size(L2BDimens.iconSizeSmall),
            )
            Text(
                text = "Bill Summary",
                style = L2BTheme.typography.title.copy(
                    fontWeight = FontWeight.Medium,
                ),
                color = L2BColors.Neutral1,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = L2BDimens.spacingSm),
            )
            Text(
                text = "Download Invoice",
                style = L2BTheme.typography.subTitle,
                color = L2BSemantic.success,
                modifier = Modifier.clickable(onClick = onDownloadInvoiceClick),
            )
        }
        BillSummaryBlock(
            items = items,
            totalLabel = totalLabel,
            totalAmount = totalAmount,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
    }
}

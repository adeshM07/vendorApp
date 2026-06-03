package com.l2b.vendor.core.ui.request

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.components.card.L2BMachineSummaryCard
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BRequestActionCard(
    title: String,
    subtitle: String,
    message: String? = null,
    onAccept: () -> Unit,
    onDecline: () -> Unit,
    modifier: Modifier = Modifier,
    location: String? = null,
    thumbnail: @Composable () -> Unit = {},
) {
    Column(modifier = modifier.fillMaxWidth()) {
        L2BMachineSummaryCard(
            title = title,
            subtitle = subtitle,
            location = location,
            thumbnail = thumbnail,
        )
        if (message != null) {
            Text(
                text = message,
                style = L2BTheme.typography.subTitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
            )
        }
        L2BAcceptDeclineRow(
            onDecline = onDecline,
            onAccept = onAccept,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
    }
}

package com.l2b.vendor.core.ui.status

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BSuccessStatusCard(
    title: String,
    message: String,
    onOk: () -> Unit,
    modifier: Modifier = Modifier,
    okLabel: String = "OK",
) {
    L2BElevatedListCard(modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = L2BSemantic.success,
                modifier = Modifier.padding(bottom = L2BDimens.spacingMd),
            )
            Text(
                text = title,
                style = L2BTheme.typography.title,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Text(
                text = message,
                style = L2BTheme.typography.subTitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = L2BDimens.spacingXs),
            )
            L2BPrimaryButton(
                text = okLabel,
                onClick = onOk,
                modifier = Modifier.padding(top = L2BDimens.spacingLg),
                fillWidth = false,
            )
        }
    }
}

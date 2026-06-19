package com.l2b.vendor.core.designsystem.components.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.designsystem.theme.L2BSemantic

@Composable
fun L2BAcceptDeclineRow(
    onDecline: () -> Unit,
    onAccept: () -> Unit,
    modifier: Modifier = Modifier,
    declineLabel: String = "Decline",
    acceptLabel: String = "Accept",
    enabled: Boolean = true,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
    ) {
        Button(
            onClick = onDecline,
            enabled = enabled,
            modifier = Modifier
                .weight(1f)
                .height(L2BDimens.buttonHeightSmall),
            shape = L2BShapes.button,
            colors = ButtonDefaults.buttonColors(
                containerColor = L2BColors.Danger3,
                contentColor = L2BSemantic.danger,
            ),
        ) {
            Text(text = declineLabel, style = L2BTheme.typography.subTitle)
        }
        Button(
            onClick = onAccept,
            enabled = enabled,
            modifier = Modifier
                .weight(1f)
                .height(L2BDimens.buttonHeightSmall),
            shape = L2BShapes.button,
            colors = ButtonDefaults.buttonColors(
                containerColor = L2BColors.Success3,
                contentColor = L2BSemantic.success,
            ),
        ) {
            Text(text = acceptLabel, style = L2BTheme.typography.subTitle)
        }
    }
}

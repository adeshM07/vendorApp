package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun MaterialsSendDeliveryRequestDialog(
    onDismiss: () -> Unit,
    onSendRequest: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MaterialsSendDeliveryRequestDialogShell(
        onDismissRequest = onDismiss,
        modifier = modifier,
    ) {
        Text(
            text = "Send Delivery Request?",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
        Text(
            text = "Your material is ready for pickup. A delivery request will be sent " +
                "to nearby transport partners for the selected vehicle.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingXl),
        ) {
            L2BOutlinedButton(
                text = "Cancel",
                onClick = onDismiss,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 6.dp),
                contentColor = L2BColors.Neutral1,
                textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            )
            L2BPrimaryButton(
                text = "Send Request",
                onClick = onSendRequest,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 6.dp),
                fillWidth = false,
                containerColor = L2BColors.Primary2,
                contentColor = L2BColors.White,
            )
        }
    }
}

@Composable
private fun MaterialsSendDeliveryRequestDialogShell(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                ) {
                    content()
                }
            }
        }
    }
}

@Preview
@Composable
private fun MaterialsSendDeliveryRequestDialogPreview() {
    AppTheme {
        MaterialsSendDeliveryRequestDialog(
            onDismiss = {},
            onSendRequest = {},
        )
    }
}

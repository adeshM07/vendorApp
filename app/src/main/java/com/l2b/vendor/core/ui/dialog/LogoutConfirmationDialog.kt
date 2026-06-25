package com.l2b.vendor.core.ui.dialog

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

private object LogoutDialogLayout {
    val cardCorner = 16.dp
    val cardPaddingHorizontal = 24.dp
    val cardPaddingVertical = 24.dp
    val messageTopSpacing = 8.dp
    val buttonsTopSpacing = 24.dp
    val buttonGap = 12.dp
}

@Composable
fun LogoutConfirmationDialog(
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(LogoutDialogLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = LogoutDialogLayout.cardPaddingHorizontal,
                            vertical = LogoutDialogLayout.cardPaddingVertical,
                        ),
                ) {
                    Text(
                        text = "Log Out?",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                    )
                    Text(
                        text = "Are you sure you want to log out of your account? You'll need to sign in again to continue.",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = LogoutDialogLayout.messageTopSpacing),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = LogoutDialogLayout.buttonsTopSpacing),
                    ) {
                        L2BOutlinedButton(
                            text = "Cancel",
                            onClick = onDismiss,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = LogoutDialogLayout.buttonGap / 2),
                            contentColor = L2BColors.Neutral1,
                            textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        )
                        L2BPrimaryButton(
                            text = "Log out",
                            onClick = onConfirm,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = LogoutDialogLayout.buttonGap / 2),
                            fillWidth = false,
                            containerColor = L2BColors.Primary2,
                            contentColor = L2BColors.Neutral1,
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun LogoutConfirmationDialogPreview() {
    AppTheme {
        LogoutConfirmationDialog(
            onDismiss = {},
            onConfirm = {},
        )
    }
}

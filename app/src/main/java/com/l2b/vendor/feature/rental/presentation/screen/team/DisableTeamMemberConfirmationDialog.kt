package com.l2b.vendor.feature.rental.presentation.screen.team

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
fun DisableTeamMemberConfirmationDialog(
    onDismiss: () -> Unit,
    onDisableClick: () -> Unit,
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
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Disable Team Member?",
                        style = L2BTheme.typography.title.copy(
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                        ),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = "Are you sure you want to disable this team member? The member will not receive new booking requests until they are reactivated.",
                        style = L2BTheme.typography.subTitle.copy(textAlign = TextAlign.Center),
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 12.dp),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 24.dp),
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
                            text = "Disable",
                            onClick = onDisableClick,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 6.dp),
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
private fun DisableTeamMemberConfirmationDialogPreview() {
    AppTheme {
        DisableTeamMemberConfirmationDialog(
            onDismiss = {},
            onDisableClick = {},
        )
    }
}

package com.l2b.vendor.feature.helplegal.presentation.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

private object RaiseTicketSuccessDialogLayout {
    val cardCorner = 16.dp
    val cardPaddingHorizontal = 24.dp
    val cardPaddingVertical = 28.dp
    val iconSize = 48.dp
    val iconGlyphSize = 28.dp
    val titleTopSpacing = 16.dp
    val messageTopSpacing = 8.dp
    val buttonTopSpacing = 24.dp
}

@Composable
fun RaiseTicketSuccessDialog(
    onOkClick: () -> Unit,
) {
    Dialog(
        onDismissRequest = onOkClick,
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
                shape = RoundedCornerShape(RaiseTicketSuccessDialogLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = RaiseTicketSuccessDialogLayout.cardPaddingHorizontal,
                            vertical = RaiseTicketSuccessDialogLayout.cardPaddingVertical,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(RaiseTicketSuccessDialogLayout.iconSize)
                            .clip(CircleShape)
                            .background(L2BColors.Success1),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null,
                            tint = L2BColors.White,
                            modifier = Modifier.size(RaiseTicketSuccessDialogLayout.iconGlyphSize),
                        )
                    }
                    Text(
                        text = "Your ticket has been raised",
                        style = L2BTheme.typography.title.copy(
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                        ),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = RaiseTicketSuccessDialogLayout.titleTopSpacing),
                    )
                    Text(
                        text = "Our support team will review your issue and get back to you soon.",
                        style = L2BTheme.typography.subTitle.copy(textAlign = TextAlign.Center),
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = RaiseTicketSuccessDialogLayout.messageTopSpacing),
                    )
                    L2BPrimaryButton(
                        text = "Ok",
                        onClick = onOkClick,
                        fillWidth = false,
                        containerColor = L2BColors.Primary1,
                        contentColor = L2BColors.Neutral1,
                        modifier = Modifier
                            .fillMaxWidth(0.42f)
                            .padding(top = RaiseTicketSuccessDialogLayout.buttonTopSpacing),
                    )
                }
            }
        }
    }
}

@Preview
@Composable
private fun RaiseTicketSuccessDialogPreview() {
    AppTheme {
        RaiseTicketSuccessDialog(onOkClick = {})
    }
}

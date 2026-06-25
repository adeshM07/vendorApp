package com.l2b.vendor.feature.rental.presentation.screen.fleet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineActionConfirmationVariant

private object FleetActionDialogLayout {
    val cardCorner = 16.dp
    val cardPaddingHorizontal = 24.dp
    val cardPaddingVertical = 28.dp
    val iconSize = 48.dp
    val iconGlyphSize = 28.dp
    val titleTopSpacing = 16.dp
    val messageTopSpacing = 8.dp
    val buttonsTopSpacing = 24.dp
    val buttonGap = 12.dp
}

@Composable
fun FleetMachineActionConfirmationDialog(
    variant: FleetMachineActionConfirmationVariant,
    onDismiss: () -> Unit,
    onSecondaryAction: () -> Unit,
    onDeleteAction: () -> Unit,
) {
    val (title, message, secondaryLabel) = when (variant) {
        FleetMachineActionConfirmationVariant.ActiveDeleteOrDisable -> Triple(
            "Are you sure you want to delete/ pause registered machines?",
            "Deleting removes this machine from bookings permanently. For maintenance, use Disable instead.",
            "Disable",
        )
        FleetMachineActionConfirmationVariant.DisabledDeleteOrResume -> Triple(
            "Are you sure you want to delete/ resume registered machines?",
            "Deleting removes this machine from bookings permanently. Enable this machine to resume bookings.",
            "Resume",
        )
    }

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
                shape = RoundedCornerShape(FleetActionDialogLayout.cardCorner),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = FleetActionDialogLayout.cardPaddingHorizontal,
                            vertical = FleetActionDialogLayout.cardPaddingVertical,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(FleetActionDialogLayout.iconSize)
                            .clip(CircleShape)
                            .background(L2BColors.Success1),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Check,
                            contentDescription = null,
                            tint = L2BColors.White,
                            modifier = Modifier.size(FleetActionDialogLayout.iconGlyphSize),
                        )
                    }
                    Text(
                        text = title,
                        style = L2BTheme.typography.title.copy(
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                        ),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = FleetActionDialogLayout.titleTopSpacing),
                    )
                    Text(
                        text = message,
                        style = L2BTheme.typography.subTitle.copy(textAlign = TextAlign.Center),
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = FleetActionDialogLayout.messageTopSpacing),
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = FleetActionDialogLayout.buttonsTopSpacing),
                    ) {
                        L2BOutlinedButton(
                            text = secondaryLabel,
                            onClick = onSecondaryAction,
                            modifier = Modifier
                                .weight(1f)
                                .padding(end = FleetActionDialogLayout.buttonGap / 2),
                            contentColor = L2BColors.Neutral1,
                            textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        )
                        L2BPrimaryButton(
                            text = "Delete",
                            onClick = onDeleteAction,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = FleetActionDialogLayout.buttonGap / 2),
                            fillWidth = false,
                            containerColor = L2BColors.Primary1,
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
private fun FleetMachineActionConfirmationDialogPreview() {
    AppTheme {
        FleetMachineActionConfirmationDialog(
            variant = FleetMachineActionConfirmationVariant.ActiveDeleteOrDisable,
            onDismiss = {},
            onSecondaryAction = {},
            onDeleteAction = {},
        )
    }
}

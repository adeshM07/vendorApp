package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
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
import com.l2b.vendor.feature.materials.data.mock.MaterialsActiveOrderDetailMockData
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsThumbnailStrip
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDetailUiState

data class MaterialsReadyForPickupDialogState(
    val orderHeadline: String,
    val amountLabel: String,
    @DrawableRes val thumbnailRes: List<Int>,
    val overflowCount: Int,
) {
    companion object {
        fun from(uiState: MaterialsActiveOrderDetailUiState): MaterialsReadyForPickupDialogState =
            MaterialsReadyForPickupDialogState(
                orderHeadline = "${uiState.displayOrderId} · ${uiState.itemCount} items",
                amountLabel = uiState.amountLabel,
                thumbnailRes = uiState.thumbnailRes,
                overflowCount = uiState.overflowCount,
            )
    }
}

@Composable
fun MaterialsMarkOrderReadyDialog(
    state: MaterialsReadyForPickupDialogState,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MaterialsMarkOrderReadyDialogShell(
        onDismissRequest = onDismiss,
        modifier = modifier,
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(L2BColors.Success4)
                .align(Alignment.CenterHorizontally),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.EventAvailable,
                contentDescription = null,
                tint = L2BColors.Success1,
                modifier = Modifier.size(28.dp),
            )
        }

        Text(
            text = "Mark Order as Ready?",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )
        Text(
            text = "Confirm that this order is packed and ready for pickup. " +
                "Once confirmed, a logistics request will be sent to available delivery partners.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )

        MaterialsReadyForPickupOrderSummaryCard(
            state = state,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingLg),
        )

        MaterialsReadyForPickupDialogNotice(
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
                text = "Confirm",
                onClick = onConfirm,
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

@Composable
private fun MaterialsReadyForPickupOrderSummaryCard(
    state: MaterialsReadyForPickupDialogState,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)
    val dashColor = L2BColors.Neutral5

    Column(
        modifier = modifier
            .drawBehind {
                drawRoundRect(
                    color = dashColor,
                    style = Stroke(
                        width = L2BDimens.inputFieldBorder.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)),
                    ),
                    cornerRadius = CornerRadius(L2BDimens.spacingMd.toPx()),
                )
            }
            .padding(L2BDimens.spacingMd),
    ) {
        Text(
            text = state.orderHeadline,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        Text(
            text = state.amountLabel,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(top = 4.dp),
        )
        MaterialsThumbnailStrip(
            thumbnailRes = state.thumbnailRes,
            overflowCount = state.overflowCount,
            useCircularThumbnails = true,
            showCircularThumbnailBorder = false,
            showCircularThumbnailShadow = true,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun MaterialsReadyForPickupDialogNotice(
    modifier: Modifier = Modifier,
) {
    val noticeShape = RoundedCornerShape(L2BDimens.spacingSm)

    Row(
        modifier = modifier
            .clip(noticeShape)
            .background(L2BColors.Primary5)
            .padding(
                horizontal = L2BDimens.spacingMd,
                vertical = L2BDimens.spacingSm,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(CircleShape)
                .background(L2BColors.Primary2),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "i",
                style = L2BTheme.typography.subHeading.copy(fontWeight = FontWeight.Bold),
                color = L2BColors.White,
            )
        }
        Text(
            text = "The customer will be notified that the order is ready, " +
                "and we'll begin assigning a delivery partner.",
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(start = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun MaterialsMarkOrderReadyDialogShell(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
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
                    content = content,
                )
            }
        }
    }
}

@Preview
@Composable
private fun MaterialsMarkOrderReadyDialogPreview() {
    AppTheme {
        MaterialsMarkOrderReadyDialog(
            state = MaterialsReadyForPickupDialogState.from(
                MaterialsActiveOrderDetailMockData.detail("act-1"),
            ),
            onDismiss = {},
            onConfirm = {},
        )
    }
}

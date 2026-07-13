package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.outlined.LocalShipping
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.data.mock.MaterialsActiveOrderDetailMockData
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsThumbnailStrip
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDetailUiState

private object MaterialsDispatchDialogLayout {
    val dashedBorderWidth = 1.5.dp
    val dashedBorderColor = L2BColors.Neutral4
    val dashPattern = floatArrayOf(14f, 10f)
    val proofCaptureBackground = L2BColors.Neutral6
}

data class MaterialsMarkOrderDispatchedDialogState(
    val orderHeadline: String,
    val amountLabel: String,
    val pickupOtp: String,
    @DrawableRes val thumbnailRes: List<Int>,
    val overflowCount: Int,
    val hasDispatchProof: Boolean,
    @DrawableRes val dispatchProofPreviewRes: Int,
) {
    val canConfirm: Boolean
        get() = hasDispatchProof

    companion object {
        fun from(uiState: MaterialsActiveOrderDetailUiState): MaterialsMarkOrderDispatchedDialogState =
            MaterialsMarkOrderDispatchedDialogState(
                orderHeadline = "${uiState.displayOrderId} · ${uiState.itemCount} items",
                amountLabel = uiState.amountLabel,
                pickupOtp = uiState.pickupOtp,
                thumbnailRes = uiState.thumbnailRes,
                overflowCount = uiState.overflowCount,
                hasDispatchProof = uiState.hasDispatchProof,
                dispatchProofPreviewRes = R.drawable.ic_site_photo_1,
            )
    }
}

@Composable
fun MaterialsMarkOrderDispatchedDialog(
    state: MaterialsMarkOrderDispatchedDialogState,
    onDismiss: () -> Unit,
    onCaptureProofClick: () -> Unit,
    onConfirm: () -> Unit,
    modifier: Modifier = Modifier,
) {
    MaterialsMarkOrderDispatchedDialogShell(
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
                imageVector = Icons.Outlined.LocalShipping,
                contentDescription = null,
                tint = L2BColors.Success1,
                modifier = Modifier.size(28.dp),
            )
        }

        Text(
            text = "Mark Order as Dispatched?",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )
        Text(
            text = "Confirm that the order has been handed over to the delivery partner for delivery.",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
        )

        MaterialsDispatchOrderSummaryCard(
            state = state,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingLg),
        )

        Text(
            text = "Upload Dispatch Proof (Required)",
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingLg),
        )
        MaterialsDispatchProofCaptureField(
            hasProof = state.hasDispatchProof,
            proofPreviewRes = state.dispatchProofPreviewRes,
            onClick = onCaptureProofClick,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingSm),
        )

        MaterialsDispatchDialogNotice(
            hasDispatchProof = state.hasDispatchProof,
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
                enabled = state.canConfirm,
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 6.dp),
                fillWidth = false,
                containerColor = if (state.canConfirm) L2BColors.Primary2 else L2BColors.Neutral5,
                contentColor = if (state.canConfirm) L2BColors.Neutral1 else L2BColors.Neutral4,
            )
        }
    }
}

@Composable
private fun MaterialsDispatchOrderSummaryCard(
    state: MaterialsMarkOrderDispatchedDialogState,
    modifier: Modifier = Modifier,
) {
    val dashColor = MaterialsDispatchDialogLayout.dashedBorderColor

    Row(
        modifier = modifier
            .drawBehind {
                drawRoundRect(
                    color = dashColor,
                    style = Stroke(
                        width = MaterialsDispatchDialogLayout.dashedBorderWidth.toPx(),
                        pathEffect = PathEffect.dashPathEffect(MaterialsDispatchDialogLayout.dashPattern),
                    ),
                    cornerRadius = CornerRadius(L2BDimens.spacingMd.toPx()),
                )
            }
            .padding(L2BDimens.spacingMd),
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
        verticalAlignment = Alignment.Top,
    ) {
        Column(modifier = Modifier.weight(1f)) {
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
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(L2BDimens.spacingSm))
                .background(L2BColors.Primary5)
                .padding(horizontal = L2BDimens.spacingSm, vertical = L2BDimens.spacingSm),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Pickup OTP",
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral2,
            )
            Text(
                text = state.pickupOtp,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun MaterialsDispatchProofCaptureField(
    hasProof: Boolean,
    @DrawableRes proofPreviewRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dashColor = MaterialsDispatchDialogLayout.dashedBorderColor
    val fieldShape = RoundedCornerShape(L2BDimens.spacingMd)

    Box(
        modifier = modifier
            .height(132.dp)
            .clip(fieldShape)
            .background(MaterialsDispatchDialogLayout.proofCaptureBackground)
            .clickable(onClick = onClick)
            .drawBehind {
                drawRoundRect(
                    color = dashColor,
                    style = Stroke(
                        width = MaterialsDispatchDialogLayout.dashedBorderWidth.toPx(),
                        pathEffect = PathEffect.dashPathEffect(MaterialsDispatchDialogLayout.dashPattern),
                    ),
                    cornerRadius = CornerRadius(L2BDimens.spacingMd.toPx()),
                )
            },
        contentAlignment = Alignment.Center,
    ) {
        if (hasProof) {
            Image(
                painter = painterResource(proofPreviewRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = null,
                    tint = L2BColors.Neutral1,
                    modifier = Modifier.size(32.dp),
                )
                Text(
                    text = "Tap to capture the handover proof",
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(horizontal = L2BDimens.spacingMd)
                        .padding(top = L2BDimens.spacingSm),
                )
            }
        }
    }
}

@Composable
private fun MaterialsDispatchDialogNotice(
    hasDispatchProof: Boolean,
    modifier: Modifier = Modifier,
) {
    val noticeShape = RoundedCornerShape(L2BDimens.spacingSm)
    val message = if (hasDispatchProof) {
        "Once dispatched, the customer will be notified and live tracking will begin automatically."
    } else {
        "Once updated, the customer will be notified and can view the latest order status in their app."
    }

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
            text = message,
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral2,
            modifier = Modifier.padding(start = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun MaterialsMarkOrderDispatchedDialogShell(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val scrollState = rememberScrollState()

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
                        .verticalScroll(scrollState)
                        .padding(horizontal = 24.dp, vertical = 24.dp),
                    content = content,
                )
            }
        }
    }
}

@Preview
@Composable
private fun MaterialsMarkOrderDispatchedDialogEmptyPreview() {
    AppTheme {
        MaterialsMarkOrderDispatchedDialog(
            state = MaterialsMarkOrderDispatchedDialogState.from(
                MaterialsActiveOrderDetailMockData.detail("act-1"),
            ),
            onDismiss = {},
            onCaptureProofClick = {},
            onConfirm = {},
        )
    }
}

@Preview
@Composable
private fun MaterialsMarkOrderDispatchedDialogWithProofPreview() {
    AppTheme {
        MaterialsMarkOrderDispatchedDialog(
            state = MaterialsMarkOrderDispatchedDialogState.from(
                MaterialsActiveOrderDetailMockData.detail("act-1"),
            ).copy(hasDispatchProof = true),
            onDismiss = {},
            onCaptureProofClick = {},
            onConfirm = {},
        )
    }
}

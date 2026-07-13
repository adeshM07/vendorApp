package com.l2b.vendor.feature.rental.presentation.screen.materialdelivery

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.control.L2BRadio
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.components.input.L2BOtpField
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.state.RentalCashCollectionMode
import com.l2b.vendor.feature.rental.presentation.state.RentalCashNotCollectedReason
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryActiveOrderDetailUiState

private val deliveryPhotoPreviewHeight = 120.dp

@Composable
fun RentalMaterialDeliveryCompleteDeliveryDialog(
    uiState: RentalMaterialDeliveryActiveOrderDetailUiState,
    onDismiss: () -> Unit,
    onCustomerOtpDigitChange: (index: Int, value: String) -> Unit,
    onDeliveryPhotoClick: () -> Unit,
    onCashCollectionModeSelected: (RentalCashCollectionMode) -> Unit,
    onCashCollectedAmountChange: (String) -> Unit,
    onCashNotCollectedReasonSelected: (RentalCashNotCollectedReason) -> Unit,
    onCashNotCollectedOtherNoteChange: (String) -> Unit,
    onCompleteOrderClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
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
                shape = RoundedCornerShape(L2BDimens.spacingMd),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(
                            horizontal = L2BDimens.spacingLg,
                            vertical = L2BDimens.spacingLg,
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(L2BColors.Success4),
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
                        text = "Complete Delivery",
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingMd),
                    )
                    Text(
                        text = "Please verify the delivery before completing the trip.",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingSm),
                    )

                    CompleteDeliveryFieldLabel(
                        text = "Customer OTP",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingLg),
                    )
                    L2BOtpField(
                        digits = uiState.customerOtpDigits,
                        onDigitChange = onCustomerOtpDigitChange,
                        digitCount = RentalMaterialDeliveryActiveOrderDetailUiState.OTP_DIGIT_COUNT,
                        enabled = !uiState.isCompletingDelivery,
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    uiState.customerOtpError?.let { message ->
                        Text(
                            text = message,
                            style = L2BTheme.typography.subHeading,
                            color = L2BColors.Danger1,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = L2BDimens.spacingSm),
                        )
                    }

                    CompleteDeliveryFieldLabel(
                        text = "Delivery Photo (Required)",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingLg),
                    )
                    CompleteDeliveryPhotoField(
                        hasPhoto = uiState.hasDeliveryPhoto,
                        previewRes = R.drawable.ic_site_photo_1,
                        onClick = onDeliveryPhotoClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingSm),
                    )

                    CompleteDeliveryFieldLabel(
                        text = "Confirm Cash Collection",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingLg),
                    )
                    Text(
                        text = "Total: ${uiState.cashCollectionTotal}",
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                    )
                    CashCollectionModeRow(
                        label = "Cash Collected",
                        selected = uiState.cashCollectionMode == RentalCashCollectionMode.Collected,
                        onClick = { onCashCollectionModeSelected(RentalCashCollectionMode.Collected) },
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    if (uiState.cashCollectionMode == RentalCashCollectionMode.Collected) {
                        L2BOutlinedTextField(
                            value = uiState.cashCollectedAmount,
                            onValueChange = onCashCollectedAmountChange,
                            placeholder = uiState.cashCollectionTotal,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = L2BDimens.spacingSm),
                        )
                    }
                    CashCollectionModeRow(
                        label = "Cash Not Collected",
                        selected = uiState.cashCollectionMode == RentalCashCollectionMode.NotCollected,
                        onClick = { onCashCollectionModeSelected(RentalCashCollectionMode.NotCollected) },
                        modifier = Modifier.padding(top = L2BDimens.spacingSm),
                    )
                    if (uiState.cashCollectionMode == RentalCashCollectionMode.NotCollected) {
                        CashNotCollectedReasonDropdown(
                            selectedReason = uiState.cashNotCollectedReason,
                            onReasonSelected = onCashNotCollectedReasonSelected,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = L2BDimens.spacingSm),
                        )
                        if (uiState.cashNotCollectedReason == RentalCashNotCollectedReason.Other) {
                            L2BOutlinedTextField(
                                value = uiState.cashNotCollectedOtherNote,
                                onValueChange = onCashNotCollectedOtherNoteChange,
                                placeholder = "Add details",
                                singleLine = false,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = L2BDimens.spacingSm),
                            )
                        }
                    }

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
                            text = "Complete Order",
                            onClick = onCompleteOrderClick,
                            enabled = uiState.canConfirmCompleteDelivery,
                            loading = uiState.isCompletingDelivery,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 6.dp),
                            fillWidth = false,
                            containerColor = if (uiState.canConfirmCompleteDelivery) {
                                L2BColors.Primary2
                            } else {
                                L2BColors.Neutral5
                            },
                            contentColor = if (uiState.canConfirmCompleteDelivery) {
                                L2BColors.Neutral1
                            } else {
                                L2BColors.Neutral4
                            },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CompleteDeliveryFieldLabel(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
        color = L2BColors.Neutral1,
        modifier = modifier,
    )
}

@Composable
private fun CompleteDeliveryPhotoField(
    hasPhoto: Boolean,
    @DrawableRes previewRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dashedColor = L2BColors.Neutral4
    val dashPattern = floatArrayOf(14f, 10f)

    Box(
        modifier = modifier
            .height(deliveryPhotoPreviewHeight)
            .clip(RoundedCornerShape(L2BDimens.spacingSm))
            .drawBehind {
                drawRoundRect(
                    color = dashedColor,
                    style = Stroke(
                        width = 1.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(dashPattern),
                    ),
                    cornerRadius = CornerRadius(L2BDimens.spacingSm.toPx()),
                )
            }
            .background(L2BColors.Neutral7)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        if (hasPhoto) {
            Image(
                painter = painterResource(previewRes),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        } else {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                    modifier = Modifier.size(L2BDimens.iconSize),
                )
                Text(
                    text = "Upload photo",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

@Composable
private fun CashCollectionModeRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(L2BDimens.spacingSm))
            .border(
                width = L2BDimens.inputFieldBorder,
                color = if (selected) L2BColors.Primary2 else L2BColors.Neutral5,
                shape = RoundedCornerShape(L2BDimens.spacingSm),
            )
            .clickable(onClick = onClick)
            .padding(horizontal = L2BDimens.spacingSm, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        L2BRadio(selected = selected, onClick = onClick)
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = L2BDimens.spacingXs),
        )
    }
}

@Composable
private fun CashNotCollectedReasonDropdown(
    selectedReason: RentalCashNotCollectedReason?,
    onReasonSelected: (RentalCashNotCollectedReason) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "cashReasonChevron",
    )

    Box(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(L2BDimens.inputFieldHeight)
                .clip(L2BShapes.inputField)
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = if (expanded) L2BColors.Neutral4 else L2BColors.Neutral5,
                    shape = L2BShapes.inputField,
                )
                .background(L2BColors.White)
                .clickable { expanded = true }
                .padding(horizontal = L2BDimens.spacingSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = selectedReason?.label ?: "Select the reason",
                style = L2BTheme.typography.subTitle,
                color = if (selectedReason != null) L2BColors.Neutral1 else L2BColors.Neutral4,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = L2BColors.Neutral3,
                modifier = Modifier
                    .size(L2BDimens.iconSizeSmall)
                    .rotate(chevronRotation),
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .background(L2BColors.White),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
            shadowElevation = 6.dp,
            shape = RoundedCornerShape(L2BDimens.spacingSm),
            border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
        ) {
            RentalCashNotCollectedReason.entries.forEach { reason ->
                val isSelected = reason == selectedReason
                DropdownMenuItem(
                    text = {
                        Text(
                            text = reason.label,
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.Neutral1,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    },
                    onClick = {
                        onReasonSelected(reason)
                        expanded = false
                    },
                    colors = MenuDefaults.itemColors(textColor = L2BColors.Neutral1),
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isSelected) L2BColors.Neutral7 else L2BColors.White),
                )
            }
        }
    }
}

package com.l2b.vendor.feature.rental.presentation.screen.extension

import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.designsystem.theme.L2BSemantic
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.details.L2BPhotoThumbnailRow
import com.l2b.vendor.core.ui.details.L2BPickupDropRouteColumn
import com.l2b.vendor.core.ui.sheet.OdometerLogSamples
import com.l2b.vendor.core.ui.sheet.OdometerLogsBottomSheet
import com.l2b.vendor.feature.rental.data.mock.ExtensionRequestMockData
import com.l2b.vendor.feature.rental.presentation.state.ExtensionRequest

private val cardExpandSizeAnimation = tween<IntSize>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

private val cardExpandFadeAnimation = tween<Float>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

private object ExtensionDialogLayout {
    val dialogShape = RoundedCornerShape(20.dp)
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)
    val cardPadding = 12.dp
    val machineThumbSize = 72.dp
    val scrimColor = Color.Black.copy(alpha = 0.45f)
    val machineTitleStyle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
}

@Composable
fun RentalVendorExtensionRequestDialog(
    request: ExtensionRequest,
    onDecline: () -> Unit,
    onAccept: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var showOdometerLogs by rememberSaveable { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ExtensionDialogLayout.scrimColor),
        contentAlignment = Alignment.Center,
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = L2BDimens.screenPadding),
            shape = ExtensionDialogLayout.dialogShape,
            color = L2BColors.White,
            shadowElevation = 0.dp,
        ) {
            Column(
                modifier = Modifier.padding(L2BDimens.spacingLg),
            ) {
                Text(
                    text = "Request to extend time",
                    style = L2BTheme.typography.title.copy(fontSize = 18.sp),
                    color = L2BColors.Neutral1,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
                ExtensionRequestCard(
                    request = request,
                    onViewLogsClick = { showOdometerLogs = true },
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
                L2BAcceptDeclineRow(
                    onDecline = onDecline,
                    onAccept = onAccept,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
            }
        }
    }

    OdometerLogsBottomSheet(
        visible = showOdometerLogs,
        logGroups = OdometerLogSamples.defaultLogGroups(),
        onDismiss = { showOdometerLogs = false },
        onDownloadLogsClick = {},
    )
}

@Composable
private fun ExtensionRequestCard(
    request: ExtensionRequest,
    onViewLogsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by rememberSaveable(request.id) { mutableStateOf(false) }
    val hasExpandedDetails = request.purpose != null ||
        request.soilType != null ||
        request.sitePhotoResIds.isNotEmpty() ||
        request.odometerPhotoResIds.isNotEmpty()

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = ExtensionDialogLayout.cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.animateContentSize(animationSpec = cardExpandSizeAnimation),
        ) {
            Column(modifier = Modifier.padding(ExtensionDialogLayout.cardPadding)) {
                ExtensionMachineHeader(
                    title = request.machineTitle,
                    originalEndDateLabel = request.originalEndDateLabel,
                    extendTillLabel = request.extendTillLabel,
                    extendedAmountLabel = request.extendedAmountLabel,
                    machineImageRes = request.machineImageRes,
                )
                L2BPickupDropRouteColumn(
                    pickupAddress = request.pickupAddress,
                    dropAddress = request.dropAddress,
                    showSectionDividers = true,
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                )
                Text(
                    text = "Assigned : ${request.registrationNumber} | ${request.operatorName}",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingMd),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            if (hasExpandedDetails) {
                Text(
                    text = if (expanded) "View Less Details" else "View More Details",
                    style = L2BTheme.typography.subTitle.copy(
                        textDecoration = TextDecoration.Underline,
                    ),
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = ExtensionDialogLayout.cardPadding,
                            vertical = L2BDimens.spacingMd,
                        )
                        .clickable { expanded = !expanded },
                )
                AnimatedVisibility(
                    visible = expanded,
                    enter = expandVertically(animationSpec = cardExpandSizeAnimation) +
                        fadeIn(animationSpec = cardExpandFadeAnimation),
                    exit = shrinkVertically(animationSpec = cardExpandSizeAnimation) +
                        fadeOut(animationSpec = cardExpandFadeAnimation),
                ) {
                    Column(
                        modifier = Modifier.padding(
                            start = ExtensionDialogLayout.cardPadding,
                            end = ExtensionDialogLayout.cardPadding,
                            bottom = ExtensionDialogLayout.cardPadding,
                        ),
                    ) {
                        request.purpose?.let { purpose ->
                            L2BDetailRow(label = "What is the Purpose?", value = purpose)
                        }
                        request.soilType?.let { soil ->
                            L2BDetailRow(
                                label = "Type of Soil",
                                value = soil,
                                modifier = Modifier.padding(top = L2BDimens.spacingSm),
                            )
                        }
                        if (request.sitePhotoResIds.isNotEmpty()) {
                            L2BPhotoThumbnailRow(
                                label = "Site Photos",
                                photoResIds = request.sitePhotoResIds,
                                modifier = Modifier.padding(top = L2BDimens.spacingMd),
                            )
                        }
                        if (request.odometerPhotoResIds.isNotEmpty()) {
                            ExtensionOdometerPhotosSection(
                                photoResIds = request.odometerPhotoResIds,
                                onViewLogsClick = onViewLogsClick,
                                modifier = Modifier.padding(top = L2BDimens.spacingMd),
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExtensionMachineHeader(
    title: String,
    originalEndDateLabel: String,
    extendTillLabel: String,
    extendedAmountLabel: String,
    @DrawableRes machineImageRes: Int,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        ExtensionMachineThumb(
            imageRes = machineImageRes,
            modifier = Modifier.size(ExtensionDialogLayout.machineThumbSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = title,
                style = ExtensionDialogLayout.machineTitleStyle,
                color = L2BColors.Neutral2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "Initial End Date: $originalEndDateLabel",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 4.dp),
            )
            Text(
                text = "Extend till $extendTillLabel",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 2.dp),
            )
            Text(
                text = "Extended Amount · $extendedAmountLabel",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun ExtensionMachineThumb(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(CircleShape)
            .border(L2BDimens.inputFieldBorder, L2BColors.Neutral5, CircleShape)
            .background(L2BColors.White),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(imageRes),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            contentScale = ContentScale.Fit,
        )
    }
}

@Composable
private fun ExtensionOdometerPhotosSection(
    @DrawableRes photoResIds: List<Int>,
    onViewLogsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Odometer Photos",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
            )
            Text(
                text = "View Logs",
                style = L2BTheme.typography.subTitle.copy(
                    textDecoration = TextDecoration.Underline,
                ),
                color = L2BSemantic.success,
                modifier = Modifier
                    .padding(top = L2BDimens.spacingXs)
                    .clickable(onClick = onViewLogsClick),
            )
        }
        photoResIds.firstOrNull()?.let { resId ->
            Image(
                painter = painterResource(resId),
                contentDescription = null,
                modifier = Modifier
                    .size(L2BDimens.detailPhotoThumbnailSize)
                    .clip(RoundedCornerShape(L2BDimens.spacingSm)),
                contentScale = ContentScale.Crop,
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorExtensionRequestDialogPreview() {
    AppTheme {
        RentalVendorExtensionRequestDialog(
            request = ExtensionRequestMockData.pendingRequest(),
            onDecline = {},
            onAccept = {},
        )
    }
}

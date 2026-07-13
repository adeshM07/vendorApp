package com.l2b.vendor.feature.rental.presentation.screen.quickbooking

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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BBookingLocationRow
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.core.ui.details.L2BPhotoThumbnailRow
import com.l2b.vendor.core.ui.dialog.DeclineBookingDialogHost
import com.l2b.vendor.feature.rental.data.mock.QuickBookingMockData
import com.l2b.vendor.feature.rental.presentation.state.QuickBookingRequest
import kotlinx.coroutines.delay

/** Vendor must accept or decline within this window; the card is removed when it elapses. */
const val QUICK_BOOKING_ACCEPT_WINDOW_SECONDS = 30

private val cardExpandSizeAnimation = tween<IntSize>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

private val cardExpandFadeAnimation = tween<Float>(
    durationMillis = 300,
    easing = FastOutSlowInEasing,
)

private object QuickBookingLayout {
    val cardPadding = 12.dp
    val machineThumbSize = 56.dp
    val mapHeight = 140.dp
    val productCardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val timerCount = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.5.sp,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun QuickBookingScreen(
    requests: List<QuickBookingRequest>,
    onCloseClick: () -> Unit,
    onDeclineConfirmed: (requestId: String, reason: String) -> Unit = { _, _ -> },
    onAccept: (String) -> Unit,
    onExpired: (String) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    var decliningRequestId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            QuickBookingTopBar(onCloseClick = onCloseClick)
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
        ) {
            items(requests, key = { it.id }) { request ->
                QuickBookingRequestCard(
                    request = request,
                    onDecline = { decliningRequestId = request.id },
                    onAccept = { onAccept(request.id) },
                    onExpired = { onExpired(request.id) },
                )
            }
        }
    }

    DeclineBookingDialogHost(
        requestId = decliningRequestId,
        onDismiss = { decliningRequestId = null },
        onDeclineConfirmed = { requestId, reason ->
            onDeclineConfirmed(requestId, reason)
            decliningRequestId = null
        },
    )
}

@Composable
private fun QuickBookingTopBar(
    onCloseClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BIconButton(
            icon = Icons.Default.Close,
            onClick = onCloseClick,
            contentDescription = "Close",
        )
        Text(
            text = "Quick Booking",
            style = L2BTheme.typography.title.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f),
        )
        Box(modifier = Modifier.size(L2BDimens.topBarBackIconSize))
    }
}

@Composable
private fun QuickBookingRequestCard(
    request: QuickBookingRequest,
    onDecline: () -> Unit,
    onAccept: () -> Unit,
    onExpired: () -> Unit,
) {
    var expanded by rememberSaveable(request.id) {
        mutableStateOf(request.initiallyExpanded)
    }
    val hasExpandedDetails = request.purpose != null ||
        request.soilType != null ||
        request.sitePhotoResIds.isNotEmpty()
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
        border = androidx.compose.foundation.BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.animateContentSize(animationSpec = cardExpandSizeAnimation),
        ) {
            Column(modifier = Modifier.padding(QuickBookingLayout.cardPadding)) {
                QuickBookingCardHeader(request = request)
                QuickBookingMapPreview(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingSm),
                )
                QuickBookingLocationWithTimerRow(
                    address = request.bookingForAddress,
                    requestId = request.id,
                    onExpired = onExpired,
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                )
                L2BAcceptDeclineRow(
                    onDecline = onDecline,
                    onAccept = onAccept,
                    modifier = Modifier.padding(top = L2BDimens.spacingMd),
                )
            }
            if (hasExpandedDetails) {
                Text(
                    text = if (expanded) "View Less Details" else "View More Details",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = QuickBookingLayout.cardPadding,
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
                            start = QuickBookingLayout.cardPadding,
                            end = QuickBookingLayout.cardPadding,
                            bottom = QuickBookingLayout.cardPadding,
                        ),
                    ) {
                        HorizontalDivider(
                            modifier = Modifier.padding(bottom = L2BDimens.spacingSm),
                            thickness = L2BDimens.inputFieldBorder,
                            color = L2BColors.Neutral5,
                        )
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
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickBookingLocationWithTimerRow(
    address: String,
    requestId: String,
    onExpired: () -> Unit,
    modifier: Modifier = Modifier,
    totalSeconds: Int = QUICK_BOOKING_ACCEPT_WINDOW_SECONDS,
) {
    var remainingSeconds by remember(requestId) { mutableIntStateOf(totalSeconds) }
    var hasExpired by remember(requestId) { mutableStateOf(false) }

    LaunchedEffect(requestId, totalSeconds) {
        remainingSeconds = totalSeconds
        hasExpired = false
        while (remainingSeconds > 0) {
            delay(1_000L)
            remainingSeconds -= 1
        }
        if (!hasExpired) {
            hasExpired = true
            onExpired()
        }
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        L2BBookingLocationRow(
            address = address,
            modifier = Modifier.weight(1f),
        )
        QuickBookingAcceptTimer(
            remainingSeconds = remainingSeconds,
            modifier = Modifier.padding(start = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun QuickBookingAcceptTimer(
    remainingSeconds: Int,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingSm),
        color = L2BColors.White,
        border = BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5),
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Timer",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
            )
            Text(
                text = formatQuickBookingTimer(remainingSeconds),
                style = QuickBookingLayout.timerCount,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

private fun formatQuickBookingTimer(remainingSeconds: Int): String {
    val minutes = remainingSeconds / 60
    val seconds = remainingSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}

@Composable
private fun QuickBookingCardHeader(request: QuickBookingRequest) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        QuickBookingMachineThumb(
            imageRes = request.machineImageRes,
            modifier = Modifier.size(QuickBookingLayout.machineThumbSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Text(
                text = request.title,
                style = QuickBookingLayout.productCardTitle,
                color = L2BColors.Neutral2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Row(
                modifier = Modifier.padding(top = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Outlined.Bolt,
                    contentDescription = null,
                    tint = L2BColors.Primary1,
                    modifier = Modifier.size(L2BDimens.iconSizeSmall),
                )
                Text(
                    text = "Quick Booking",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Primary1,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
            Text(
                text = request.amountLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(top = 4.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun QuickBookingMachineThumb(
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
private fun QuickBookingMapPreview(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .height(QuickBookingLayout.mapHeight)
            .clip(RoundedCornerShape(L2BDimens.spacingSm)),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_booking_map_preview),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
        Surface(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(L2BDimens.spacingSm),
            shape = RoundedCornerShape(L2BDimens.spacingSm),
            color = L2BColors.White,
            shadowElevation = 2.dp,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = L2BDimens.spacingSm, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Default.NearMe,
                    contentDescription = null,
                    tint = L2BColors.Neutral1,
                    modifier = Modifier.size(L2BDimens.iconSizeSmall),
                )
                Text(
                    text = "Get Direction",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(start = 4.dp),
                )
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun QuickBookingScreenPreview() {
    AppTheme {
        QuickBookingScreen(
            requests = QuickBookingMockData.pendingRequests(),
            onCloseClick = {},
            onDeclineConfirmed = { _, _ -> },
            onAccept = {},
        )
    }
}

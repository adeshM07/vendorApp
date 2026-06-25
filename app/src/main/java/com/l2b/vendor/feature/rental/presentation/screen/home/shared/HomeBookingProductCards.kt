package com.l2b.vendor.feature.rental.presentation.screen.home.shared

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens

object HomeBookingCardLayout {
    val cardPadding = 12.dp
    val machineThumbSize = 40.dp
    val sectionGap = 8.dp
    val headerContentGap = 12.dp
    val locationIconSize = 20.dp
    val routeDotSize = 10.dp
    val routeLineWidth = 2.dp
}

object HomeBookingCardTypography {
    val cardTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val cardSubtitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val cardAction = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val location = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
    val bookingForLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
}

@Composable
fun BookingProductCardShell(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = modifier.border(
            width = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
            shape = cardShape,
        ),
        shape = cardShape,
        color = L2BColors.White,
        shadowElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier.padding(HomeBookingCardLayout.cardPadding),
            content = content,
        )
    }
}

@Composable
fun BookingProductCardDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = HomeBookingCardLayout.sectionGap),
        thickness = L2BDimens.inputFieldBorder,
        color = L2BColors.Neutral5,
    )
}

@Composable
fun BookingMachineThumb(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
    imagePadding: Dp = 4.dp,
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
                .padding(imagePadding),
            contentScale = ContentScale.Fit,
        )
    }
}

@Composable
fun BookingProductCardHeader(
    title: String,
    @DrawableRes machineImageRes: Int,
    modifier: Modifier = Modifier,
    machineThumbSize: Dp = HomeBookingCardLayout.machineThumbSize,
    machineThumbImagePadding: Dp = 4.dp,
    trailing: @Composable () -> Unit = {},
    belowTitle: @Composable () -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        BookingMachineThumb(
            imageRes = machineImageRes,
            imagePadding = machineThumbImagePadding,
            modifier = Modifier.size(machineThumbSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = HomeBookingCardLayout.headerContentGap),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = title,
                    style = HomeBookingCardTypography.cardTitle,
                    color = L2BColors.Neutral1,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                trailing()
            }
            belowTitle()
        }
    }
}

@Composable
fun BookingQuickBookingLabel(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.padding(top = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.Bolt,
            contentDescription = null,
            tint = L2BColors.Primary1,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = "Quick Booking",
            style = HomeBookingCardTypography.cardAction,
            color = L2BColors.Primary1,
            modifier = Modifier.padding(start = 4.dp),
        )
    }
}

@Composable
fun BookingSingleSiteLocationRow(
    bookingForLabel: String,
    location: String,
    modifier: Modifier = Modifier,
    locationMaxLines: Int = 2,
    trailing: @Composable () -> Unit = {},
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            imageVector = Icons.Outlined.LocationOn,
            contentDescription = null,
            tint = L2BColors.Neutral3,
            modifier = Modifier.size(HomeBookingCardLayout.locationIconSize),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 4.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = bookingForLabel,
                    style = HomeBookingCardTypography.bookingForLabel,
                    color = L2BColors.Neutral3,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false),
                )
                trailing()
            }
            Text(
                text = location,
                style = HomeBookingCardTypography.location,
                color = L2BColors.Neutral3,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 2.dp),
                maxLines = locationMaxLines,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun BookingRouteAddresses(
    pickup: String,
    drop: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 4.dp),
        ) {
            BookingRouteDot(color = L2BColors.Danger1)
            BookingDottedRouteLine(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 2.dp),
            )
            BookingRouteDot(color = L2BColors.Success1)
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = HomeBookingCardLayout.headerContentGap),
        ) {
            Text(
                text = pickup,
                style = HomeBookingCardTypography.location,
                color = L2BColors.Neutral3,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(HomeBookingCardLayout.sectionGap))
            Text(
                text = drop,
                style = HomeBookingCardTypography.location,
                color = L2BColors.Neutral3,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun BookingRouteDot(color: Color) {
    Box(
        modifier = Modifier
            .size(HomeBookingCardLayout.routeDotSize)
            .clip(CircleShape)
            .background(L2BColors.White)
            .border(1.5.dp, color, CircleShape),
    )
}

@Composable
private fun BookingDottedRouteLine(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier.width(HomeBookingCardLayout.routeLineWidth),
    ) {
        drawLine(
            color = L2BColors.Neutral4,
            start = Offset(size.width / 2f, 0f),
            end = Offset(size.width / 2f, size.height),
            strokeWidth = 1.dp.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(3.dp.toPx(), 3.dp.toPx()),
                0f,
            ),
        )
    }
}

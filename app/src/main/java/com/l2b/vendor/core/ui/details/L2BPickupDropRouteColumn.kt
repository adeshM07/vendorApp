package com.l2b.vendor.core.ui.details

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

private val routeDotSize = 10.dp

/** Pickup (red) and drop-off (green) route rows with optional labels. */
@Composable
fun L2BPickupDropRouteColumn(
    pickupAddress: String,
    dropAddress: String,
    modifier: Modifier = Modifier,
    showLabels: Boolean = false,
    showSectionDividers: Boolean = false,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        if (showSectionDividers) {
            L2BRouteSectionDivider()
        }
        L2BRouteAddressRow(
            label = if (showLabels) "Pick - up from" else null,
            address = pickupAddress,
            dotColor = L2BColors.Danger1,
            showConnectorBelow = true,
            modifier = if (showSectionDividers) {
                Modifier.padding(vertical = L2BDimens.spacingSm)
            } else {
                Modifier
            },
        )
        if (showSectionDividers) {
            L2BRouteSectionDivider(
                modifier = Modifier.padding(start = routeDotSize + L2BDimens.spacingMd),
            )
        }
        L2BRouteAddressRow(
            label = if (showLabels) "Deliver to" else null,
            address = dropAddress,
            dotColor = L2BColors.Success1,
            showConnectorBelow = false,
            modifier = if (showSectionDividers) {
                Modifier.padding(vertical = L2BDimens.spacingSm)
            } else {
                Modifier.padding(top = L2BDimens.spacingSm)
            },
        )
        if (showSectionDividers) {
            L2BRouteSectionDivider()
        }
    }
}

@Composable
private fun L2BRouteSectionDivider(modifier: Modifier = Modifier) {
    HorizontalDivider(
        modifier = modifier.fillMaxWidth(),
        thickness = L2BDimens.inputFieldBorder,
        color = L2BColors.Neutral5,
    )
}

@Composable
private fun L2BRouteAddressRow(
    address: String,
    dotColor: Color,
    showConnectorBelow: Boolean,
    modifier: Modifier = Modifier,
    label: String? = null,
) {
    Row(
        modifier = modifier.height(IntrinsicSize.Min),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 4.dp),
        ) {
            L2BRouteDot(color = dotColor)
            if (showConnectorBelow) {
                L2BRouteDottedLine(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 2.dp),
                )
            }
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            if (label != null) {
                Text(
                    text = label,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral1,
                )
            }
            Text(
                text = address,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = if (label != null) Modifier.padding(top = 2.dp) else Modifier,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun L2BRouteDot(color: Color) {
    Box(
        modifier = Modifier
            .size(routeDotSize)
            .clip(CircleShape)
            .background(L2BColors.White)
            .border(1.5.dp, color, CircleShape),
    )
}

@Composable
private fun L2BRouteDottedLine(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.width(2.dp)) {
        val pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 4f), 0f)
        drawLine(
            color = Color(0xFFBDBDBD),
            start = Offset(size.width / 2, 0f),
            end = Offset(size.width / 2, size.height),
            strokeWidth = 2f,
            cap = StrokeCap.Round,
            pathEffect = pathEffect,
        )
    }
}

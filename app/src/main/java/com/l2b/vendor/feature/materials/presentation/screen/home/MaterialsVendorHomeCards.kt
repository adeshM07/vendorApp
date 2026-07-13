package com.l2b.vendor.feature.materials.presentation.screen.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.outlined.ReceiptLong
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BAcceptDeclineRow
import com.l2b.vendor.core.designsystem.icons.L2BInfoIcon
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.core.ui.details.BillSummaryBlock
import com.l2b.vendor.core.ui.details.L2BBookingLocationRow
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeKpiCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeOrderPlaced
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeUpcomingOrder
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderCardDisplayMode
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItemSubEntry
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.BookingProductCardDivider
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.HomeBookingCardLayout
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.HomeBookingCardTypography
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.SharedHomeTypography

private object MaterialsThumbnailLayout {
    val squareThumbSize = 32.dp
    val circularThumbnailShadowElevation = 1.dp
}

@Composable
fun MaterialsKpiGrid(
    cards: List<MaterialsHomeKpiCard>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        cards.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                row.forEach { card ->
                    MaterialsKpiCard(
                        card = card,
                        modifier = Modifier
                            .weight(1f)
                            .height(78.dp),
                    )
                }
                if (row.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MaterialsKpiCard(
    card: MaterialsHomeKpiCard,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(L2BDimens.spacingMd),
        color = L2BColors.White,
        shadowElevation = 2.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = card.label,
                    style = SharedHomeTypography.kpiLabel,
                    color = L2BColors.Neutral1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                L2BInfoIcon(modifier = Modifier.padding(start = 4.dp))
            }
            Column {
                Text(
                    text = card.value,
                    style = SharedHomeTypography.kpiValue,
                    color = L2BColors.Neutral1,
                )
                card.trendLabel?.let { trend ->
                    Text(
                        text = trend,
                        style = SharedHomeTypography.kpiTrend,
                        color = if (card.trendPositive == true) {
                            L2BColors.Success1
                        } else {
                            L2BColors.Danger1
                        },
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
        }
    }
}

@Composable
fun MaterialsUpcomingOrderCard(
    order: MaterialsHomeUpcomingOrder,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(MaterialsHomeShellConfig.upcomingOrderCardCorner)

    Surface(
        modifier = modifier
            .width(MaterialsHomeShellConfig.upcomingOrderCardWidth)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = cardShape,
            ),
        shape = cardShape,
        color = L2BColors.Neutral8,
        shadowElevation = 0.dp,
    ) {
        Column(
            modifier = Modifier.padding(MaterialsHomeShellConfig.upcomingOrderCardPadding),
            verticalArrangement = Arrangement.spacedBy(MaterialsHomeShellConfig.upcomingOrderCardContentGap),
        ) {
            Text(
                text = order.statusLabel,
                style = HomeBookingCardTypography.cardTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = order.pickupScheduledLabel,
                style = HomeBookingCardTypography.cardSubtitle,
                color = L2BColors.Neutral3,
            )
            HorizontalDivider(
                thickness = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
            )
            MaterialsThumbnailStrip(
                thumbnailRes = order.thumbnailRes,
                overflowCount = order.overflowCount,
                useCircularThumbnails = true,
                showCircularThumbnailBorder = false,
                showCircularThumbnailShadow = true,
            )
        }
    }
}

@Composable
fun MaterialsOrderPlacedCard(
    order: MaterialsHomeOrderPlaced,
    expanded: Boolean,
    onToggleDetails: () -> Unit,
    onDecline: () -> Unit,
    onAccept: () -> Unit,
    modifier: Modifier = Modifier,
    displayMode: MaterialsOrderCardDisplayMode = MaterialsOrderCardDisplayMode.Home,
) {
    val isTakeover = displayMode == MaterialsOrderCardDisplayMode.QuickBookingTakeover
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .border(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
                shape = cardShape,
            ),
        shape = cardShape,
        color = if (isTakeover) L2BColors.White else L2BColors.Neutral8,
        shadowElevation = 0.dp,
    ) {
        Column(modifier = Modifier.padding(HomeBookingCardLayout.cardPadding)) {
        if (isTakeover) {
            Text(
                text = order.statusLabel,
                style = HomeBookingCardTypography.cardTitle,
                color = L2BColors.Neutral1,
            )
            if (order.isFastDelivery) {
                MaterialsFastDeliveryLabel(
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = order.statusLabel,
                    style = HomeBookingCardTypography.cardTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "Amount : ${order.amount}",
                    style = HomeBookingCardTypography.cardSubtitle.copy(fontWeight = FontWeight.Medium),
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.End,
                )
            }
            Text(
                text = order.pickupScheduledLabel,
                style = HomeBookingCardTypography.cardSubtitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
        MaterialsThumbnailStrip(
            thumbnailRes = order.thumbnailRes,
            overflowCount = order.overflowCount,
            useCircularThumbnails = true,
            showCircularThumbnailBorder = false,
            showCircularThumbnailShadow = true,
            modifier = Modifier.padding(top = HomeBookingCardLayout.sectionGap),
        )
        BookingProductCardDivider()
        L2BBookingLocationRow(
            address = order.deliveryAddress,
            modifier = Modifier.padding(top = HomeBookingCardLayout.sectionGap),
        )
        L2BAcceptDeclineRow(
            onDecline = onDecline,
            onAccept = onAccept,
            modifier = Modifier.padding(top = HomeBookingCardLayout.sectionGap),
        )
        Text(
            text = if (expanded) "View Less Details" else "View More Details",
            style = HomeBookingCardTypography.cardAction.copy(
                fontWeight = FontWeight.Normal,
                textDecoration = TextDecoration.Underline,
            ),
            color = L2BColors.Neutral2,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = HomeBookingCardLayout.sectionGap)
                .clickable(onClick = onToggleDetails),
        )
        if (expanded) {
            HorizontalDivider(
                color = L2BColors.Neutral6,
                modifier = Modifier.padding(vertical = HomeBookingCardLayout.sectionGap),
            )
            order.lineItems.forEach { item ->
                MaterialsOrderLineItemRow(
                    item = item,
                    showPricing = isTakeover,
                )
            }
            if (isTakeover && order.billSummary.isNotEmpty()) {
                HorizontalDivider(
                    color = L2BColors.Neutral6,
                    modifier = Modifier.padding(top = 6.dp, bottom = HomeBookingCardLayout.sectionGap),
                )
                MaterialsOrderBillSummarySection(
                    items = order.billSummary,
                    totalAmount = order.totalBill,
                )
            } else if (!isTakeover && order.billSummary.isNotEmpty()) {
                MaterialsOrderBillSummarySection(
                    items = order.billSummary,
                    totalAmount = order.totalBill,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
        }
    }
}

@Composable
private fun MaterialsFastDeliveryLabel(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.Outlined.Bolt,
            contentDescription = null,
            tint = L2BColors.Primary1,
            modifier = Modifier.size(14.dp),
        )
        Text(
            text = "Fast Delivery",
            style = HomeBookingCardTypography.cardAction,
            color = L2BColors.Primary1,
            modifier = Modifier.padding(start = 4.dp),
        )
    }
}

@Composable
private fun MaterialsOrderLineItemRow(
    item: MaterialsOrderLineItem,
    showPricing: Boolean,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 10.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = item.name,
                style = HomeBookingCardTypography.cardSubtitle.copy(
                    fontWeight = if (showPricing) FontWeight.SemiBold else FontWeight.Normal,
                ),
                color = L2BColors.Neutral1,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 12.dp),
            )
            when {
                showPricing && item.priceLabel != null -> {
                    Text(
                        text = item.priceLabel,
                        style = HomeBookingCardTypography.cardSubtitle.copy(fontWeight = FontWeight.Medium),
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.End,
                    )
                }
                !showPricing -> {
                    Text(
                        text = item.quantityLabel,
                        style = HomeBookingCardTypography.location,
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.End,
                    )
                }
            }
        }
        if (showPricing && item.subEntries.isNotEmpty()) {
            item.subEntries.forEach { subEntry ->
                MaterialsOrderLineItemSubRow(subEntry = subEntry)
            }
        } else if (showPricing) {
            item.brandLabel?.let { brand ->
                MaterialsOrderLineItemSubRow(
                    subEntry = MaterialsOrderLineItemSubEntry(
                        brandLabel = brand,
                        quantityLabel = item.quantityLabel,
                        priceLabel = item.priceLabel.orEmpty(),
                    ),
                    showSubPrice = false,
                )
            } ?: run {
                if (item.quantityLabel.isNotBlank()) {
                    Text(
                        text = item.quantityLabel,
                        style = HomeBookingCardTypography.location,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun MaterialsOrderLineItemSubRow(
    subEntry: MaterialsOrderLineItemSubEntry,
    modifier: Modifier = Modifier,
    showSubPrice: Boolean = true,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = "${subEntry.brandLabel} ${subEntry.quantityLabel}",
            style = HomeBookingCardTypography.location,
            color = L2BColors.Neutral3,
            modifier = Modifier
                .weight(1f)
                .padding(end = 12.dp),
        )
        if (showSubPrice && subEntry.priceLabel.isNotBlank()) {
            Text(
                text = subEntry.priceLabel,
                style = HomeBookingCardTypography.location,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.End,
            )
        }
    }
}

@Composable
internal fun MaterialsOrderBillSummarySection(
    items: List<BillLineItem>,
    totalAmount: String,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ReceiptLong,
                contentDescription = null,
                tint = L2BColors.Neutral2,
                modifier = Modifier.size(L2BDimens.iconSizeSmall),
            )
            Text(
                text = "Bill Summary",
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.Medium),
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(start = L2BDimens.spacingSm),
            )
        }
        BillSummaryBlock(
            items = items,
            totalLabel = "Total Bill",
            totalAmount = totalAmount,
            boldTotal = true,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
    }
}

@Composable
fun MaterialsThumbnailStrip(
    @DrawableRes thumbnailRes: List<Int>,
    overflowCount: Int,
    modifier: Modifier = Modifier,
    useCircularThumbnails: Boolean = false,
    showCircularThumbnailBorder: Boolean = true,
    showCircularThumbnailShadow: Boolean = false,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(
            if (useCircularThumbnails) {
                MaterialsHomeShellConfig.upcomingOrderThumbnailOverlap
            } else {
                6.dp
            },
        ),
    ) {
        thumbnailRes.take(if (useCircularThumbnails) 5 else 3).forEach { res ->
            if (useCircularThumbnails) {
                MaterialsCircularThumbnail(
                    imageRes = res,
                    showBorder = showCircularThumbnailBorder,
                    showShadow = showCircularThumbnailShadow,
                )
            } else {
                Image(
                    painter = painterResource(res),
                    contentDescription = null,
                    modifier = Modifier
                        .size(MaterialsThumbnailLayout.squareThumbSize)
                        .clip(RoundedCornerShape(6.dp))
                        .background(L2BColors.Neutral7),
                    contentScale = ContentScale.Crop,
                )
            }
        }
        if (overflowCount > 0) {
            if (useCircularThumbnails) {
                MaterialsCircularThumbnailOverflow(
                    label = "+$overflowCount items",
                    showBorder = showCircularThumbnailBorder,
                    showShadow = showCircularThumbnailShadow,
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(MaterialsThumbnailLayout.squareThumbSize)
                        .clip(RoundedCornerShape(6.dp))
                        .background(L2BColors.Neutral6),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "+$overflowCount items",
                        style = HomeBookingCardTypography.location,
                        color = L2BColors.Neutral2,
                        maxLines = 1,
                    )
                }
            }
        }
    }
}

@Composable
private fun MaterialsCircularThumbnailSurface(
    modifier: Modifier = Modifier,
    showBorder: Boolean,
    showShadow: Boolean,
    content: @Composable () -> Unit,
) {
    Surface(
        modifier = modifier.size(MaterialsHomeShellConfig.upcomingOrderThumbnailSize),
        shape = CircleShape,
        color = L2BColors.Neutral8,
        shadowElevation = if (showShadow) {
            MaterialsThumbnailLayout.circularThumbnailShadowElevation
        } else {
            0.dp
        },
        border = if (showBorder) {
            BorderStroke(L2BDimens.inputFieldBorder, L2BColors.Neutral5)
        } else {
            null
        },
        content = content,
    )
}

@Composable
private fun MaterialsCircularThumbnailOverflow(
    label: String,
    modifier: Modifier = Modifier,
    showBorder: Boolean = true,
    showShadow: Boolean = false,
) {
    MaterialsCircularThumbnailSurface(
        modifier = modifier,
        showBorder = showBorder,
        showShadow = showShadow,
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = label,
                style = HomeBookingCardTypography.location,
                color = L2BColors.Neutral2,
                maxLines = 2,
                modifier = Modifier.padding(horizontal = 4.dp),
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun MaterialsCircularThumbnail(
    @DrawableRes imageRes: Int,
    modifier: Modifier = Modifier,
    showBorder: Boolean = true,
    showShadow: Boolean = false,
) {
    MaterialsCircularThumbnailSurface(
        modifier = modifier,
        showBorder = showBorder,
        showShadow = showShadow,
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(MaterialsHomeShellConfig.upcomingOrderThumbnailImagePadding)
                    .clip(CircleShape),
                contentScale = ContentScale.Fit,
            )
        }
    }
}

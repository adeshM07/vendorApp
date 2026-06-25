package com.l2b.vendor.feature.rental.presentation.screen.home.shared

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.NotificationsNone
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.icons.L2BInfoIcon
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.feature.rental.presentation.screen.home.HomeShellConfig
import com.l2b.vendor.feature.rental.presentation.state.RentalHomeKpiCard
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter

internal object SharedHomeLayout {
    val screenPadding = 16.dp
    val headerBottomRadius = 12.dp
    val headerGradientEnd = Color(0xFFFFE5B8)
    val headerBottomShape = RoundedCornerShape(
        bottomStart = headerBottomRadius,
        bottomEnd = headerBottomRadius,
    )
    val kpiHeaderOverlap = 56.dp
    val avatarSize = 40.dp
    val kpiGridGap = 12.dp
    val kpiCardHeight = 78.dp
    val kpiCardPadding = 8.dp
    val periodMenuWidth = 120.dp
    val periodMenuGap = 4.dp
    val periodMenuCorner = 12.dp
}

internal object SharedHomeTypography {
    val greeting = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val periodFilter = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val earningLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
    )
    val earningAmount = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 28.sp,
    )
    val kpiLabel = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp,
        lineHeight = 14.sp,
    )
    val kpiValue = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 20.sp,
    )
    val kpiTrend = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 12.sp,
    )
}

internal fun Modifier.overlapPrevious(overlap: Dp): Modifier = layout { measurable, constraints ->
    val placeable = measurable.measure(constraints)
    val overlapPx = overlap.roundToPx()
    layout(placeable.width, (placeable.height - overlapPx).coerceAtLeast(0)) {
        placeable.placeRelative(0, -overlapPx)
    }
}

@Composable
internal fun HomeDashboardHeader(
    config: HomeShellConfig,
    greeting: String,
    periodFilter: RentalHomePeriodFilter,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    notificationCount: Int,
    currentEarning: String,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val statusBarTop = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(config.headerHeight + statusBarTop),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(SharedHomeLayout.headerBottomShape)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(L2BColors.Primary1, SharedHomeLayout.headerGradientEnd),
                    ),
                    shape = SharedHomeLayout.headerBottomShape,
                ),
        )
        Column(
            modifier = Modifier
                .matchParentSize()
                .statusBarsPadding()
                .padding(SharedHomeLayout.screenPadding),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    modifier = Modifier
                        .size(SharedHomeLayout.avatarSize)
                        .clip(CircleShape)
                        .border(1.dp, L2BColors.White.copy(alpha = 0.5f), CircleShape)
                        .clickable(onClick = onProfileClick),
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_vendor_profile_photo),
                        contentDescription = "Profile",
                        modifier = Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop,
                    )
                }
                Text(
                    text = greeting,
                    style = SharedHomeTypography.greeting,
                    color = L2BColors.White,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = SharedHomeLayout.kpiGridGap),
                )
                PeriodFilterChip(
                    selectedFilter = periodFilter,
                    onOptionSelected = onPeriodFilterSelected,
                )
                if (config.showHeaderNotificationBell) {
                    Spacer(modifier = Modifier.width(SharedHomeLayout.kpiGridGap))
                    NotificationBell(
                        count = notificationCount,
                        onClick = onNotificationClick,
                    )
                }
            }
            if (config.showEarningHero) {
                Text(
                    text = "Current Earning",
                    style = SharedHomeTypography.earningLabel,
                    color = L2BColors.White.copy(alpha = 0.9f),
                    modifier = Modifier.padding(top = 12.dp),
                )
                Text(
                    text = currentEarning,
                    style = SharedHomeTypography.earningAmount,
                    color = L2BColors.White,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PeriodFilterChip(
    selectedFilter: RentalHomePeriodFilter,
    onOptionSelected: (RentalHomePeriodFilter) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(durationMillis = 120, easing = FastOutSlowInEasing),
        label = "periodFilterChevron",
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it },
        modifier = Modifier.zIndex(1f),
    ) {
        Row(
            modifier = Modifier
                .menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true)
                .clip(RoundedCornerShape(20.dp))
                .background(L2BColors.Primary4)
                .padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = selectedFilter.label,
                style = SharedHomeTypography.periodFilter,
                color = L2BColors.Neutral1,
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Select period",
                tint = L2BColors.Neutral1,
                modifier = Modifier
                    .size(16.dp)
                    .rotate(chevronRotation),
            )
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .width(SharedHomeLayout.periodMenuWidth)
                .offset(y = SharedHomeLayout.periodMenuGap),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
            shadowElevation = 4.dp,
            shape = RoundedCornerShape(SharedHomeLayout.periodMenuCorner),
        ) {
            RentalHomePeriodFilter.entries.forEach { option ->
                val isSelected = option == selectedFilter
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option.label,
                            style = SharedHomeTypography.periodFilter,
                            color = L2BColors.Neutral1,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    },
                    colors = MenuDefaults.itemColors(
                        textColor = L2BColors.Neutral1,
                        leadingIconColor = L2BColors.Neutral1,
                        trailingIconColor = L2BColors.Neutral1,
                    ),
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                    modifier = Modifier.background(
                        if (isSelected) L2BColors.Neutral7 else Color.Transparent,
                    ),
                )
            }
        }
    }
}

@Composable
private fun NotificationBell(
    count: Int,
    onClick: () -> Unit,
) {
    BadgedBox(
        modifier = Modifier.clickable(onClick = onClick),
        badge = {
            if (count > 0) {
                Badge(containerColor = L2BColors.Danger1) {
                    Text(
                        text = count.toString(),
                        color = L2BColors.White,
                        fontSize = 10.sp,
                    )
                }
            }
        },
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(L2BColors.White.copy(alpha = 0.9f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Default.NotificationsNone,
                contentDescription = "Notifications",
                tint = L2BColors.Neutral1,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
internal fun HomeKpiGrid(
    cards: List<RentalHomeKpiCard>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(SharedHomeLayout.kpiGridGap),
    ) {
        cards.chunked(2).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(SharedHomeLayout.kpiGridGap),
            ) {
                row.forEach { card ->
                    HomeKpiCard(
                        card = card,
                        modifier = Modifier
                            .weight(1f)
                            .height(SharedHomeLayout.kpiCardHeight),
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
private fun HomeKpiCard(
    card: RentalHomeKpiCard,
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
                .padding(SharedHomeLayout.kpiCardPadding),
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

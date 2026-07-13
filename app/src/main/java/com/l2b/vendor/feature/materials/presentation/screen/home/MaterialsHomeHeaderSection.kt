package com.l2b.vendor.feature.materials.presentation.screen.home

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
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.chart.L2BLineGraph
import com.l2b.vendor.core.designsystem.icons.L2BInfoIcon
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.feature.materials.presentation.state.MaterialsCurrentEarningBreakdown
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.SharedHomeLayout
import com.l2b.vendor.feature.rental.presentation.screen.home.shared.SharedHomeTypography
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter

private object MaterialsHeaderLayout {
    val screenPadding = 16.dp
    val headerGradientEnd = Color(0xFFFFE5B8)
    val headerBottomShape = RoundedCornerShape(
        bottomStart = SharedHomeLayout.headerBottomRadius,
        bottomEnd = SharedHomeLayout.headerBottomRadius,
    )
    val avatarSize = 40.dp
    val headerRowGap = 12.dp
    val earningCardCorner = 12.dp
    val earningCardPadding = 12.dp
    /** Toolbar vertical inset; bottom inset is folded into [profileToolbarTopPadding] so the 10dp hero gap is exact. */
    val profileToolbarTopPadding = 32.dp
    val sparklineWidth = 96.dp
    val sparklineHeight = 40.dp
    val periodMenuWidth = 120.dp
    val periodMenuGap = 4.dp
    val periodMenuCorner = 12.dp
}

private object MaterialsHeaderTypography {
    val earningMeta = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 12.sp,
    )
}

@Composable
fun MaterialsHomeHeroPanel(
    greeting: String,
    periodFilter: RentalHomePeriodFilter,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    notificationCount: Int,
    currentEarning: String,
    earningTrendPoints: List<Float>,
    slaLabel: String,
    periodChangeLabel: String,
    periodChangePositive: Boolean,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
    earningBreakdown: MaterialsCurrentEarningBreakdown? = null,
    horizontalPadding: Dp = MaterialsHeaderLayout.screenPadding,
    sectionGap: Dp = MaterialsHomeShellConfig.dashboardSectionGap,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialsHeaderLayout.headerBottomShape)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(L2BColors.Primary1, MaterialsHeaderLayout.headerGradientEnd),
                ),
                shape = MaterialsHeaderLayout.headerBottomShape,
            ),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            MaterialsHomeProfileToolbar(
                greeting = greeting,
                periodFilter = periodFilter,
                onPeriodFilterSelected = onPeriodFilterSelected,
                notificationCount = notificationCount,
                onNotificationClick = onNotificationClick,
                onProfileClick = onProfileClick,
            )
            Spacer(modifier = Modifier.height(sectionGap))
            MaterialsEarningHeroCard(
                currentEarning = currentEarning,
                trendPoints = earningTrendPoints,
                slaLabel = slaLabel,
                periodChangeLabel = periodChangeLabel,
                periodChangePositive = periodChangePositive,
                earningBreakdown = earningBreakdown,
                modifier = Modifier.padding(horizontal = horizontalPadding),
            )
            Spacer(modifier = Modifier.height(sectionGap))
            Spacer(modifier = Modifier.height(MaterialsHomeShellConfig.kpiHeaderOverlap))
        }
    }
}

@Composable
private fun MaterialsHomeProfileToolbar(
    greeting: String,
    periodFilter: RentalHomePeriodFilter,
    onPeriodFilterSelected: (RentalHomePeriodFilter) -> Unit,
    notificationCount: Int,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(
                start = MaterialsHeaderLayout.screenPadding,
                end = MaterialsHeaderLayout.screenPadding,
                top = MaterialsHeaderLayout.profileToolbarTopPadding,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(MaterialsHeaderLayout.avatarSize)
                .clip(CircleShape)
                .border(1.dp, L2BColors.White.copy(alpha = 0.5f), CircleShape)
                .clickable(onClick = onProfileClick),
        ) {
            Image(
                painter = painterResource(R.drawable.ic_vendor_profile_photo),
                contentDescription = "Profile",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
            )
        }
        Text(
            text = greeting,
            style = SharedHomeTypography.greeting,
            color = L2BColors.White,
            modifier = Modifier
                .weight(1f)
                .padding(start = MaterialsHeaderLayout.headerRowGap),
        )
        MaterialsPeriodFilterChip(
            selectedFilter = periodFilter,
            onOptionSelected = onPeriodFilterSelected,
        )
        Spacer(modifier = Modifier.width(MaterialsHeaderLayout.headerRowGap))
        MaterialsNotificationBell(
            count = notificationCount,
            onClick = onNotificationClick,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaterialsEarningHeroCard(
    currentEarning: String,
    trendPoints: List<Float>,
    slaLabel: String,
    periodChangeLabel: String,
    periodChangePositive: Boolean,
    modifier: Modifier = Modifier,
    earningBreakdown: MaterialsCurrentEarningBreakdown? = null,
) {
    var showBreakdown by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(MaterialsHeaderLayout.earningCardCorner),
        color = L2BColors.White,
        shadowElevation = 4.dp,
    ) {
        Column(modifier = Modifier.padding(MaterialsHeaderLayout.earningCardPadding)) {
            Box(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Current Earning",
                            style = SharedHomeTypography.earningLabel,
                            color = L2BColors.Neutral3,
                        )
                        Text(
                            text = currentEarning,
                            style = SharedHomeTypography.earningAmount,
                            color = L2BColors.Neutral1,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }
                    if (trendPoints.isNotEmpty()) {
                        L2BLineGraph(
                            points = trendPoints,
                            modifier = Modifier
                                .width(MaterialsHeaderLayout.sparklineWidth)
                                .height(MaterialsHeaderLayout.sparklineHeight)
                                .padding(end = if (earningBreakdown != null) 20.dp else 0.dp),
                        )
                    }
                }
                if (earningBreakdown != null) {
                    Box(modifier = Modifier.align(Alignment.TopEnd)) {
                        L2BInfoIcon(
                            contentDescription = "View earning breakdown",
                            modifier = Modifier.clickable { showBreakdown = !showBreakdown },
                        )
                        DropdownMenu(
                            expanded = showBreakdown,
                            onDismissRequest = { showBreakdown = false },
                            offset = DpOffset(x = (-148).dp, y = 4.dp),
                            containerColor = Color.Transparent,
                            tonalElevation = 0.dp,
                            shadowElevation = 0.dp,
                        ) {
                            MaterialsEarningBreakdownPopup(breakdown = earningBreakdown)
                        }
                    }
                }
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = slaLabel,
                    style = MaterialsHeaderTypography.earningMeta,
                    color = L2BColors.Neutral3,
                )
                Text(
                    text = periodChangeLabel,
                    style = MaterialsHeaderTypography.earningMeta,
                    color = if (periodChangePositive) L2BColors.Success1 else L2BColors.Danger1,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MaterialsPeriodFilterChip(
    selectedFilter: RentalHomePeriodFilter,
    onOptionSelected: (RentalHomePeriodFilter) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(durationMillis = 120, easing = FastOutSlowInEasing),
        label = "materialsPeriodChevron",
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
                .width(MaterialsHeaderLayout.periodMenuWidth)
                .offset(y = MaterialsHeaderLayout.periodMenuGap),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
            shadowElevation = 4.dp,
            shape = RoundedCornerShape(MaterialsHeaderLayout.periodMenuCorner),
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
                    colors = MenuDefaults.itemColors(textColor = L2BColors.Neutral1),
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
private fun MaterialsNotificationBell(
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

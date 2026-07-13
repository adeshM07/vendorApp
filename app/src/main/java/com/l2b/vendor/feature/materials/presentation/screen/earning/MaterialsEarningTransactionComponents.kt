package com.l2b.vendor.feature.materials.presentation.screen.earning

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.input.L2BSearchField
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransaction
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionFilter
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionType

private object MaterialsEarningTransactionLayout {
    val filterButtonSize = 44.dp
    val filterButtonRadius = 8.dp
    val filterChipsTopGap = 12.dp
    val filterChipsSlideOffset = 36.dp
    val filterChipsSlideDurationMs = 280
    val transactionIconSize = 36.dp
}

@Composable
fun MaterialsEarningSearchFilterSection(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    selectedFilter: MaterialsEarningTransactionFilter,
    onFilterSelected: (MaterialsEarningTransactionFilter) -> Unit,
    filterChipsVisible: Boolean,
    onFilterToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val slideOffsetPx = with(LocalDensity.current) {
        MaterialsEarningTransactionLayout.filterChipsSlideOffset.roundToPx()
    }
    val slideMotionSpec = tween<IntOffset>(
        durationMillis = MaterialsEarningTransactionLayout.filterChipsSlideDurationMs,
        easing = FastOutSlowInEasing,
    )
    val fadeMotionSpec = tween<Float>(
        durationMillis = MaterialsEarningTransactionLayout.filterChipsSlideDurationMs,
        easing = FastOutSlowInEasing,
    )

    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            L2BSearchField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = "Search material",
                modifier = Modifier.weight(1f),
            )
            Box(
                modifier = Modifier
                    .size(MaterialsEarningTransactionLayout.filterButtonSize)
                    .clip(RoundedCornerShape(MaterialsEarningTransactionLayout.filterButtonRadius))
                    .background(
                        if (filterChipsVisible) L2BColors.Primary5 else L2BColors.White,
                    )
                    .border(
                        width = L2BDimens.inputFieldBorder,
                        color = L2BColors.Neutral5,
                        shape = RoundedCornerShape(MaterialsEarningTransactionLayout.filterButtonRadius),
                    )
                    .clickable(onClick = onFilterToggle),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Outlined.FilterList,
                    contentDescription = "Filter",
                    tint = L2BColors.Neutral1,
                )
            }
        }
        AnimatedVisibility(
            visible = filterChipsVisible,
            enter = slideInHorizontally(
                animationSpec = slideMotionSpec,
                initialOffsetX = { slideOffsetPx },
            ) + fadeIn(animationSpec = fadeMotionSpec),
            exit = slideOutHorizontally(
                animationSpec = slideMotionSpec,
                targetOffsetX = { slideOffsetPx },
            ) + fadeOut(animationSpec = fadeMotionSpec),
        ) {
            MaterialsEarningTransactionFilterChips(
                selectedFilter = selectedFilter,
                onFilterSelected = onFilterSelected,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = MaterialsEarningTransactionLayout.filterChipsTopGap),
            )
        }
    }
}

@Composable
fun MaterialsEarningTransactionFilterChips(
    selectedFilter: MaterialsEarningTransactionFilter,
    onFilterSelected: (MaterialsEarningTransactionFilter) -> Unit,
    modifier: Modifier = Modifier,
) {
    val chipShape = RoundedCornerShape(L2BDimens.pillTabHeight / 2)
    val scrollState = rememberScrollState()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
    ) {
        MaterialsEarningTransactionFilter.entries.forEach { filter ->
            val selected = filter == selectedFilter
            FilterChip(
                selected = selected,
                onClick = { onFilterSelected(filter) },
                modifier = Modifier.height(L2BDimens.pillTabHeight),
                shape = chipShape,
                label = {
                    Text(
                        text = filter.label,
                        style = if (selected) {
                            L2BTheme.typography.switcher
                        } else {
                            L2BTheme.typography.subTitle
                        },
                        color = if (selected) L2BColors.Neutral1 else L2BColors.Neutral1,
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = L2BColors.White,
                    labelColor = L2BColors.Neutral3,
                    selectedContainerColor = L2BColors.Primary5,
                    selectedLabelColor = L2BColors.Neutral1,
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = selected,
                    borderColor = L2BColors.Neutral5,
                    selectedBorderColor = Color.Transparent,
                    disabledBorderColor = L2BColors.Neutral5,
                    borderWidth = L2BDimens.inputFieldBorder,
                    selectedBorderWidth = L2BDimens.inputFieldBorder,
                ),
            )
        }
    }
}

@Composable
fun MaterialsEarningTransactionRow(
    transaction: MaterialsEarningTransaction,
    modifier: Modifier = Modifier,
) {
    val isCredit = transaction.type == MaterialsEarningTransactionType.Earning

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(MaterialsEarningTransactionLayout.transactionIconSize)
                .clip(CircleShape)
                .background(
                    if (isCredit) L2BColors.Success4 else L2BColors.Primary5,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = if (isCredit) Icons.Filled.Add else Icons.Outlined.Remove,
                contentDescription = null,
                tint = if (isCredit) L2BColors.Success1 else L2BColors.Primary1,
                modifier = Modifier.size(20.dp),
            )
        }
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = L2BDimens.spacingMd),
        ) {
            Text(
                text = transaction.title,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
            )
            Text(
                text = transaction.subtitle,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = transaction.amount,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
                textAlign = TextAlign.End,
            )
            Text(
                text = transaction.timestamp,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                textAlign = TextAlign.End,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

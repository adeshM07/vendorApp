package com.l2b.vendor.core.designsystem.components.chip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/**
 * Single-select segmented control built on M3 [FilterChip].
 * Used for lifecycle tabs (Upcoming / Active / Completed) and similar filters.
 */
@Composable
fun L2BSegmentedChips(
    labels: List<String>,
    selectedIndex: Int,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier,
    equalWidth: Boolean = true,
) {
    val chipShape = RoundedCornerShape(L2BDimens.pillTabHeight / 2)

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
    ) {
        labels.forEachIndexed { index, label ->
            val selected = index == selectedIndex
            FilterChip(
                selected = selected,
                onClick = { onSelected(index) },
                modifier = Modifier
                    .then(if (equalWidth) Modifier.weight(1f) else Modifier)
                    .height(L2BDimens.pillTabHeight),
                shape = chipShape,
                label = {
                    Text(
                        text = label,
                        style = if (selected) {
                            L2BTheme.typography.switcher
                        } else {
                            L2BTheme.typography.subTitle
                        },
                        color = if (selected) L2BColors.Neutral1 else L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = if (equalWidth) Modifier.fillMaxWidth() else Modifier,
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

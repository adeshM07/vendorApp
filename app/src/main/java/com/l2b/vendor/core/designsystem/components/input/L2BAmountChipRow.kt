package com.l2b.vendor.core.designsystem.components.input

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun L2BAmountChipRow(
    amounts: List<String>,
    selectedAmount: String?,
    onAmountSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
        verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
    ) {
        amounts.forEach { amount ->
            val selected = amount == selectedAmount
            FilterChip(
                selected = selected,
                onClick = { onAmountSelected(amount) },
                label = { Text(text = amount, style = L2BTheme.typography.subTitle) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        }
    }
}

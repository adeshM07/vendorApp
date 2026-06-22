package com.l2b.vendor.core.ui.sheet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors

@Composable
fun DateRangeBottomSheet(
    visible: Boolean,
    onDismiss: () -> Unit,
    onApply: () -> Unit,
    modifier: Modifier = Modifier,
    startDate: String = "",
    endDate: String = "",
    onStartDateChange: (String) -> Unit = {},
    onEndDateChange: (String) -> Unit = {},
    title: String = "Select date range",
) {
    L2BModalBottomSheet(
        visible = visible,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = true,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(L2BDimens.screenPadding)
                .padding(bottom = L2BDimens.spacingXl),
        ) {
            Text(
                text = title,
                style = L2BTheme.typography.title,
                color = L2BColors.Neutral1,
            )
            OutlinedTextField(
                value = startDate,
                onValueChange = onStartDateChange,
                label = { Text("Start date") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingLg),
                singleLine = true,
            )
            OutlinedTextField(
                value = endDate,
                onValueChange = onEndDateChange,
                label = { Text("End date") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingMd),
                singleLine = true,
            )
            L2BPrimaryButton(
                text = "Apply",
                onClick = onApply,
                modifier = Modifier.padding(top = L2BDimens.spacingLg),
            )
        }
    }
}

package com.l2b.vendor.core.ui.sheet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@OptIn(ExperimentalMaterial3Api::class)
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
    if (!visible) return
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        modifier = modifier,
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
                color = MaterialTheme.colorScheme.onBackground,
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

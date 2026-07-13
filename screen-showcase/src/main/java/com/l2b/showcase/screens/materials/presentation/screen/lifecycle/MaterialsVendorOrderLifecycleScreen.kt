package com.l2b.showcase.screens.materials.presentation.screen.lifecycle

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.screens.materials.data.mock.MaterialsOrderLifecycleMockData
import com.l2b.showcase.screens.materials.presentation.state.MaterialsOrderLifecycleTab
import com.l2b.showcase.screens.materials.presentation.state.MaterialsOrderLifecycleForm
import com.l2b.showcase.screens.materials.presentation.state.MaterialsOrderOtpMode
import com.l2b.showcase.screens.materials.presentation.state.MaterialsOrderOtpSheetState

/** FR-MAT-012 — Materials Vendor Order Lifecycle (Upcoming / Active / Completed). */
@Composable
fun MaterialsVendorOrderLifecycleScreen(
    onBackClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onCompletedOrderClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    showBackButton: Boolean = true
) {
    MaterialsVendorOrderLifecycleContent(
        uiState = MaterialsOrderLifecycleMockData.uiState(),
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onTabSelected = { _ -> },
        onCompletedOrderClick = onCompletedOrderClick,
        onEnterOtpClick = { _ -> },
        onDismissOtpSheet = {},
        onOtpChange = { _ -> },
        onSubmitOtp = {},
    )
}


@Composable
private fun MaterialsVendorOrderLifecycleContent(
    uiState: MaterialsOrderLifecycleForm,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onTabSelected: (MaterialsOrderLifecycleTab) -> Unit,
    onCompletedOrderClick: (String) -> Unit,
    onEnterOtpClick: (String) -> Unit,
    onDismissOtpSheet: () -> Unit,
    onOtpChange: (String) -> Unit,
    onSubmitOtp: () -> Unit,
    modifier: Modifier = Modifier,
    showBackButton: Boolean = true,
) {
    MaterialsOrderLifecycleScaffold(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onTabSelected = onTabSelected,
        onCompletedOrderClick = onCompletedOrderClick,
        onEnterOtpClick = onEnterOtpClick,
        onGetDirectionClick = { /* TODO: maps intent */ },
        modifier = modifier,
        showBackButton = showBackButton,
    )
    MaterialsOrderOtpBottomSheet(
        sheetState = uiState.otpSheet,
        onDismiss = onDismissOtpSheet,
        onOtpChange = onOtpChange,
        onContinue = onSubmitOtp,
    )
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorOrderLifecyclePreview() {
    AppTheme {
        MaterialsVendorOrderLifecycleContent(
            uiState = MaterialsOrderLifecycleMockData.uiState(),
            onBackClick = {},
            onHelpClick = {},
            onTabSelected = {},
            onCompletedOrderClick = {},
            onEnterOtpClick = {},
            onDismissOtpSheet = {},
            onOtpChange = {},
            onSubmitOtp = {},
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorOrderLifecycleActivePreview() {
    AppTheme {
        MaterialsVendorOrderLifecycleContent(
            uiState = MaterialsOrderLifecycleMockData.uiState().copy(
                selectedTab = MaterialsOrderLifecycleTab.Active,
            ),
            onBackClick = {},
            onHelpClick = {},
            onTabSelected = {},
            onCompletedOrderClick = {},
            onEnterOtpClick = {},
            onDismissOtpSheet = {},
            onOtpChange = {},
            onSubmitOtp = {},
        )
    }
}

@Preview
@Composable
private fun MaterialsVendorOrderLifecycleOtpSheetPreview() {
    AppTheme {
        MaterialsOrderOtpBottomSheet(
            sheetState = MaterialsOrderOtpSheetState(
                orderId = "act-1",
                mode = MaterialsOrderOtpMode.Completion,
            ),
            onDismiss = {},
            onOtpChange = {},
            onContinue = {},
        )
    }
}

package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.feature.materials.data.mock.MaterialsOrderLifecycleMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleTab
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderOtpMode
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderOtpSheetState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsOrderLifecycleViewModel

/** FR-MAT-012 — Materials Vendor Order Lifecycle (Upcoming / Active / Completed). */
@Composable
fun MaterialsVendorOrderLifecycleScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onCompletedOrderClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsOrderLifecycleViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorOrderLifecycleContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onTabSelected = viewModel::onTabSelected,
        onCompletedOrderClick = onCompletedOrderClick,
        onEnterOtpClick = viewModel::onEnterOtpClick,
        onDismissOtpSheet = viewModel::onDismissOtpSheet,
        onOtpChange = viewModel::onOtpChange,
        onSubmitOtp = viewModel::onSubmitOtp,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorOrderLifecycleContent(
    uiState: MaterialsOrderLifecycleUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onTabSelected: (MaterialsOrderLifecycleTab) -> Unit,
    onCompletedOrderClick: (String) -> Unit,
    onEnterOtpClick: (String) -> Unit,
    onDismissOtpSheet: () -> Unit,
    onOtpChange: (String) -> Unit,
    onSubmitOtp: () -> Unit,
    modifier: Modifier = Modifier,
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

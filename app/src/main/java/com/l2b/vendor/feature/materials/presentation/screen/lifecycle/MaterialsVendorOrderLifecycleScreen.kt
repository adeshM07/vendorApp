package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
    onActiveOrderClick: (String) -> Unit = {},
    modifier: Modifier = Modifier,
    showBackButton: Boolean = true,
    viewModel: MaterialsOrderLifecycleViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorOrderLifecycleContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onTabSelected = viewModel::onTabSelected,
        onCompletedOrderClick = onCompletedOrderClick,
        onActiveOrderClick = onActiveOrderClick,
        onEnterOtpClick = viewModel::onEnterOtpClick,
        onDismissOtpSheet = viewModel::onDismissOtpSheet,
        onOtpChange = viewModel::onOtpChange,
        onSubmitOtp = viewModel::onSubmitOtp,
        onDeliveryConfirmed = viewModel::onDeliveryConfirmed,
        modifier = modifier,
        showBackButton = showBackButton,
    )
}

@Composable
private fun MaterialsVendorOrderLifecycleContent(
    uiState: MaterialsOrderLifecycleUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onTabSelected: (MaterialsOrderLifecycleTab) -> Unit,
    onCompletedOrderClick: (String) -> Unit,
    onActiveOrderClick: (String) -> Unit = {},
    onEnterOtpClick: (String) -> Unit,
    onDismissOtpSheet: () -> Unit,
    onOtpChange: (String) -> Unit,
    onSubmitOtp: () -> Unit,
    onDeliveryConfirmed: (String, String, String) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier,
    showBackButton: Boolean = true,
) {
    var deliveryVerificationOrderId by remember { mutableStateOf<String?>(null) }

    MaterialsOrderLifecycleScaffold(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onTabSelected = onTabSelected,
        onCompletedOrderClick = onCompletedOrderClick,
        onActiveOrderClick = onActiveOrderClick,
        onEnterOtpClick = { orderId ->
            val order = uiState.orders.find { it.id == orderId }
            if (order?.lifecycleTab != MaterialsOrderLifecycleTab.Active) {
                onEnterOtpClick(orderId)
            }
        },
        onGetDirectionClick = { /* TODO: maps intent */ },
        modifier = modifier,
        showBackButton = showBackButton,
    )
    if (uiState.otpSheet?.mode == MaterialsOrderOtpMode.Start) {
        MaterialsOrderOtpBottomSheet(
            sheetState = uiState.otpSheet,
            onDismiss = onDismissOtpSheet,
            onOtpChange = onOtpChange,
            onContinue = onSubmitOtp,
        )
    }
    MaterialsOrderDeliveryVerificationHost(
        orderId = deliveryVerificationOrderId,
        onDismiss = { deliveryVerificationOrderId = null },
        onDeliveryConfirmed = { orderId, otp, photoUri ->
            onDeliveryConfirmed(orderId, otp, photoUri)
            deliveryVerificationOrderId = null
        },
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

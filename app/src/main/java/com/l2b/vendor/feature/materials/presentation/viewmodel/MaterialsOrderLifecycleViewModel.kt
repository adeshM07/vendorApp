package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsOrderLifecycleMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleTab
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderOtpMode
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderOtpSheetState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MaterialsOrderLifecycleViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val expandedOrderId: String? = savedStateHandle.get<String>("orderId")

    private val _uiState = MutableStateFlow(
        MaterialsOrderLifecycleMockData.uiState(expandedOrderId = expandedOrderId),
    )
    val uiState: StateFlow<MaterialsOrderLifecycleUiState> = _uiState.asStateFlow()

    fun onTabSelected(tab: MaterialsOrderLifecycleTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun onEnterOtpClick(orderId: String) {
        val order = _uiState.value.orders.find { it.id == orderId } ?: return
        when (order.lifecycleTab) {
            MaterialsOrderLifecycleTab.Upcoming -> {
                _uiState.update {
                    it.copy(
                        otpSheet = MaterialsOrderOtpSheetState(
                            orderId = orderId,
                            mode = MaterialsOrderOtpMode.Start,
                        ),
                    )
                }
            }
            MaterialsOrderLifecycleTab.Active -> Unit
            MaterialsOrderLifecycleTab.Completed -> Unit
        }
    }

    fun onDismissOtpSheet() {
        _uiState.update { it.copy(otpSheet = null) }
    }

    fun onOtpChange(value: String) {
        val digitsOnly = value.filter { it.isDigit() }.take(OTP_MAX_LENGTH)
        _uiState.update { state ->
            state.copy(
                otpSheet = state.otpSheet?.copy(
                    otp = digitsOnly,
                    errorMessage = null,
                ),
            )
        }
    }

    fun onSubmitOtp() {
        val sheet = _uiState.value.otpSheet ?: return
        if (!sheet.canContinue) return
        if (sheet.mode != MaterialsOrderOtpMode.Start) return

        if (sheet.otp.length < OTP_MIN_LENGTH) {
            _uiState.update { state ->
                state.copy(
                    otpSheet = sheet.copy(
                        errorMessage = "Please enter a valid OTP.",
                    ),
                )
            }
            return
        }

        moveOrderToTab(sheet.orderId, MaterialsOrderLifecycleTab.Active)
        _uiState.update { it.copy(otpSheet = null) }
    }

    fun onDeliveryConfirmed(
        orderId: String,
        @Suppress("UNUSED_PARAMETER") otp: String,
        @Suppress("UNUSED_PARAMETER") deliveryPhotoUri: String,
    ) {
        moveOrderToTab(orderId, MaterialsOrderLifecycleTab.Completed)
    }

    private fun moveOrderToTab(orderId: String, targetTab: MaterialsOrderLifecycleTab) {
        _uiState.update { state ->
            state.copy(
                selectedTab = targetTab,
                orders = state.orders.map { order ->
                    if (order.id != orderId) {
                        order
                    } else {
                        order.copy(
                            lifecycleTab = targetTab,
                            showEnterOtp = targetTab != MaterialsOrderLifecycleTab.Completed,
                        )
                    }
                },
            )
        }
    }

    private companion object {
        const val OTP_MIN_LENGTH = 4
        const val OTP_MAX_LENGTH = 6
    }
}

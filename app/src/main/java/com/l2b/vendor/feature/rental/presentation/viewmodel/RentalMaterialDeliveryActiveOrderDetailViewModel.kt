package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession
import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.vendor.feature.rental.data.mock.RentalMaterialDeliveryActiveOrderDetailMockData
import com.l2b.vendor.feature.rental.presentation.state.RentalCashCollectionMode
import com.l2b.vendor.feature.rental.presentation.state.RentalCashNotCollectedReason
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryActiveOrderDetailUiState
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryFooterAction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalMaterialDeliveryActiveOrderDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    rentalVendorOnboardingSession: RentalVendorOnboardingSession,
    operatorOnboardingSession: OperatorOnboardingSession,
) : ViewModel() {

    private val orderId: String = savedStateHandle.get<String>("orderId").orEmpty()

    private val _uiState = MutableStateFlow(
        buildInitialState(
            rentalVendorOnboardingSession = rentalVendorOnboardingSession,
            operatorOnboardingSession = operatorOnboardingSession,
        ),
    )
    val uiState: StateFlow<RentalMaterialDeliveryActiveOrderDetailUiState> = _uiState.asStateFlow()

    private fun buildInitialState(
        rentalVendorOnboardingSession: RentalVendorOnboardingSession,
        operatorOnboardingSession: OperatorOnboardingSession,
    ): RentalMaterialDeliveryActiveOrderDetailUiState {
        val isIndividualVendor = rentalVendorOnboardingSession.isIndividualVendor()
        val isOperatorDeliveryFlow =
            operatorOnboardingSession.affiliationMode == OperatorAffiliationMode.UnderVendor
        return RentalMaterialDeliveryActiveOrderDetailMockData.detail(orderId).copy(
            isIndividualVendor = isIndividualVendor,
            isOperatorDeliveryFlow = isOperatorDeliveryFlow,
        )
    }

    fun onFooterActionClick() {
        when (_uiState.value.footerAction) {
            RentalMaterialDeliveryFooterAction.PickupOrder ->
                _uiState.update { it.copy(showPickupOtpDialog = true, pickupOtpError = null) }
            RentalMaterialDeliveryFooterAction.CompleteOrder ->
                _uiState.update {
                    it.copy(
                        showCompleteDeliveryDialog = true,
                        customerOtpError = null,
                        cashCollectedAmount = it.cashCollectedAmount.ifBlank { it.cashCollectionTotal },
                    )
                }
            null -> Unit
        }
    }

    fun onDismissPickupOtpDialog() {
        _uiState.update {
            it.copy(
                showPickupOtpDialog = false,
                pickupOtpDigits = List(RentalMaterialDeliveryActiveOrderDetailUiState.OTP_DIGIT_COUNT) { "" },
                pickupOtpError = null,
                isVerifyingPickupOtp = false,
            )
        }
    }

    fun onPickupOtpDigitChange(index: Int, value: String) {
        _uiState.update { state ->
            val digits = state.pickupOtpDigits.toMutableList()
            digits[index] = value.filter(Char::isDigit).take(1)
            state.copy(pickupOtpDigits = digits, pickupOtpError = null)
        }
    }

    fun onConfirmPickupOtp() {
        val state = _uiState.value
        if (!state.isPickupOtpComplete) return

        val otp = state.pickupOtpDigits.joinToString("")
        if (otp == INVALID_PICKUP_OTP_DEMO) {
            _uiState.update { it.copy(pickupOtpError = "Invalid OTP. Please try again.") }
            return
        }

        // TODO: verify pickup OTP via API.
        _uiState.update {
            it.copy(
                showPickupOtpDialog = false,
                isPickupConfirmed = true,
                currentDeliveryStep = MaterialsActiveOrderDeliveryStep.Dispatched,
                pickupOtpDigits = List(RentalMaterialDeliveryActiveOrderDetailUiState.OTP_DIGIT_COUNT) { "" },
                pickupOtpError = null,
                isVerifyingPickupOtp = false,
            )
        }
    }

    fun onDismissCompleteDeliveryDialog() {
        _uiState.update {
            it.copy(
                showCompleteDeliveryDialog = false,
                customerOtpDigits = List(RentalMaterialDeliveryActiveOrderDetailUiState.OTP_DIGIT_COUNT) { "" },
                customerOtpError = null,
                hasDeliveryPhoto = false,
                cashCollectionMode = null,
                cashCollectedAmount = "",
                cashNotCollectedReason = null,
                cashNotCollectedOtherNote = "",
                isCompletingDelivery = false,
            )
        }
    }

    fun onCustomerOtpDigitChange(index: Int, value: String) {
        _uiState.update { state ->
            val digits = state.customerOtpDigits.toMutableList()
            digits[index] = value.filter(Char::isDigit).take(1)
            state.copy(customerOtpDigits = digits, customerOtpError = null)
        }
    }

    fun onDeliveryPhotoClick() {
        _uiState.update { it.copy(hasDeliveryPhoto = true) }
    }

    fun onCashCollectionModeSelected(mode: RentalCashCollectionMode) {
        _uiState.update { state ->
            state.copy(
                cashCollectionMode = mode,
                cashCollectedAmount = if (mode == RentalCashCollectionMode.Collected) {
                    state.cashCollectedAmount.ifBlank { state.cashCollectionTotal }
                } else {
                    ""
                },
                cashNotCollectedReason = if (mode == RentalCashCollectionMode.NotCollected) {
                    state.cashNotCollectedReason
                } else {
                    null
                },
                cashNotCollectedOtherNote = if (mode == RentalCashCollectionMode.NotCollected) {
                    state.cashNotCollectedOtherNote
                } else {
                    ""
                },
            )
        }
    }

    fun onCashCollectedAmountChange(value: String) {
        _uiState.update { it.copy(cashCollectedAmount = value) }
    }

    fun onCashNotCollectedReasonSelected(reason: RentalCashNotCollectedReason) {
        _uiState.update {
            it.copy(
                cashNotCollectedReason = reason,
                cashNotCollectedOtherNote = if (reason == RentalCashNotCollectedReason.Other) {
                    it.cashNotCollectedOtherNote
                } else {
                    ""
                },
            )
        }
    }

    fun onCashNotCollectedOtherNoteChange(value: String) {
        _uiState.update { it.copy(cashNotCollectedOtherNote = value) }
    }

    fun onConfirmCompleteDelivery(onCompleted: () -> Unit = {}) {
        val state = _uiState.value
        if (!state.canConfirmCompleteDelivery) return

        val otp = state.customerOtpDigits.joinToString("")
        if (otp == INVALID_CUSTOMER_OTP_DEMO) {
            _uiState.update { it.copy(customerOtpError = "Invalid OTP. Please try again.") }
            return
        }

        // TODO: persist delivery completion via API.
        _uiState.update {
            it.copy(
                showCompleteDeliveryDialog = false,
                currentDeliveryStep = MaterialsActiveOrderDeliveryStep.Delivered,
                isCompletingDelivery = false,
            )
        }
        onCompleted()
    }

    companion object {
        private const val INVALID_PICKUP_OTP_DEMO = "0000"
        private const val INVALID_CUSTOMER_OTP_DEMO = "0000"
    }
}

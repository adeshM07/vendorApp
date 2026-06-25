package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.onboarding.presentation.state.OtpVerificationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OtpVerificationViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val vendorSessionRepository: VendorSessionRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        OtpVerificationUiState(
            mobileNumber = savedStateHandle.get<String>("mobileNumber").orEmpty(),
        ),
    )
    val uiState: StateFlow<OtpVerificationUiState> = _uiState.asStateFlow()

    private var resendJob: Job? = null

    init {
        startResendCountdown()
    }

    fun onDigitChange(index: Int, value: String) {
        _uiState.update { state ->
            val digits = state.otpDigits.toMutableList()
            digits[index] = value
            state.copy(otpDigits = digits)
        }
    }

    fun onResendClick() {
        if (_uiState.value.resendSecondsRemaining > 0) return
        _uiState.update {
            it.copy(
                otpDigits = List(OtpVerificationUiState.OTP_DIGIT_COUNT) { "" },
                resendSecondsRemaining = OtpVerificationUiState.RESEND_COUNTDOWN_SECONDS,
            )
        }
        startResendCountdown()
        // TODO: trigger resend OTP API
    }

    fun onContinue(onSuccess: () -> Unit) {
        if (!_uiState.value.canContinue) return
        viewModelScope.launch {
            // TODO: verify OTP API — for now any valid OTP persists a local dev session.
            vendorSessionRepository.saveLogin(_uiState.value.mobileNumber)
            onSuccess()
        }
    }

    private fun startResendCountdown() {
        resendJob?.cancel()
        resendJob = viewModelScope.launch {
            while (_uiState.value.resendSecondsRemaining > 0) {
                delay(1_000)
                _uiState.update {
                    it.copy(resendSecondsRemaining = (it.resendSecondsRemaining - 1).coerceAtLeast(0))
                }
            }
        }
    }

    override fun onCleared() {
        resendJob?.cancel()
        super.onCleared()
    }
}

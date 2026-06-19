package com.l2b.vendor.feature.onboarding.presentation.viewmodel



import androidx.lifecycle.ViewModel

import com.l2b.vendor.feature.onboarding.presentation.state.SignUpUiState

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow

import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.flow.asStateFlow

import kotlinx.coroutines.flow.update

import javax.inject.Inject



@HiltViewModel

class SignUpViewModel @Inject constructor() : ViewModel() {



    private val _uiState = MutableStateFlow(SignUpUiState())

    val uiState: StateFlow<SignUpUiState> = _uiState.asStateFlow()



    fun onMobileNumberChange(value: String) {

        val digitsOnly = value.filter(Char::isDigit)

            .take(SignUpUiState.MOBILE_NUMBER_LENGTH)

        _uiState.update { it.copy(mobileNumber = digitsOnly) }

    }



    fun onTermsAcceptedChange(accepted: Boolean) {

        _uiState.update { it.copy(termsAccepted = accepted) }

    }



    fun onGetOtp(onSuccess: (String) -> Unit) {

        if (!_uiState.value.canGetOtp) return

        onSuccess(_uiState.value.mobileNumber)

    }

}



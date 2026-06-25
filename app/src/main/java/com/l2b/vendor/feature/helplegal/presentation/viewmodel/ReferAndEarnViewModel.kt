package com.l2b.vendor.feature.helplegal.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.helplegal.data.mock.ReferAndEarnMockData
import com.l2b.vendor.feature.helplegal.presentation.state.ReferAndEarnUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReferAndEarnViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        ReferAndEarnUiState(
            headline = ReferAndEarnMockData.HEADLINE,
            referralCode = ReferAndEarnMockData.REFERRAL_CODE,
            steps = ReferAndEarnMockData.steps(),
        ),
    )
    val uiState: StateFlow<ReferAndEarnUiState> = _uiState.asStateFlow()

    fun onReferralCodeCopied() {
        _uiState.update { it.copy(copiedMessage = "Referral code copied") }
        viewModelScope.launch {
            delay(2_000)
            _uiState.update { it.copy(copiedMessage = null) }
        }
    }

    val shareMessage: String = ReferAndEarnMockData.SHARE_MESSAGE
}

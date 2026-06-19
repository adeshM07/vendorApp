package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.feature.onboarding.domain.model.WalkthroughPage
import com.l2b.vendor.feature.onboarding.presentation.state.OnboardingWalkthroughUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OnboardingWalkthroughViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        OnboardingWalkthroughUiState(
            pages = defaultPages(),
        ),
    )
    val uiState: StateFlow<OnboardingWalkthroughUiState> = _uiState.asStateFlow()

    fun onNext(onComplete: () -> Unit) {
        val state = _uiState.value
        if (state.isLastPage) {
            onComplete()
        } else {
            _uiState.update { it.copy(currentPageIndex = it.currentPageIndex + 1) }
        }
    }

    fun onSkip(onComplete: () -> Unit) {
        onComplete()
    }

    private fun defaultPages(): List<WalkthroughPage> = listOf(
        WalkthroughPage(
            illustrationRes = R.drawable.ic_onboarding_walkthrough_illustration,
            title = "Grow Your Machine & Material Business With Us",
            subtitle = "List your machines easily, get verified bookings, and receive fast secure payouts.",
        ),
        WalkthroughPage(
            illustrationRes = R.drawable.ic_onboarding_walkthrough_illustration_page2,
            title = "Manage Everything In One Place",
            subtitle = "Track orders, inventory, deliveries, and customers from a single dashboard.",
            illustrationWidthDp = 319f,
            illustrationHeightDp = 319f * 824f / 1304f,
        ),
    )
}

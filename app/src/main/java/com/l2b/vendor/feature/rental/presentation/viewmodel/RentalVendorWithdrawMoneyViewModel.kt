package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorWithdrawMoneyUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorWithdrawMoneyViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockWithdrawMoneyState())
    val uiState: StateFlow<RentalVendorWithdrawMoneyUiState> = _uiState.asStateFlow()

    fun onAmountChanged(rawValue: String) {
        val digitsOnly = rawValue.filter(Char::isDigit)
        _uiState.update {
            it.copy(
                amount = digitsOnly,
                selectedQuickAmount = null,
            )
        }
    }

    fun onQuickAmountSelected(chipLabel: String) {
        val numericAmount = chipLabel.filter(Char::isDigit)
        _uiState.update {
            it.copy(
                amount = numericAmount,
                selectedQuickAmount = chipLabel,
            )
        }
    }

    fun onWithdrawMoneyClick() {
        if (!_uiState.value.isSubmitEnabled) return
        // Payout processing will be wired when backend is available.
    }

    private fun mockWithdrawMoneyState() = RentalVendorWithdrawMoneyUiState(
        walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
        availableBalance = 600_000L,
        quickAmountOptions = listOf("₹500", "₹1000", "₹2000", "₹5000"),
        noteItems = listOf(
            "Share your team invite code.",
            "Share your team invite code. invite",
            "Share your team invite code.",
            "Share your team invite code.",
        ),
    )
}

package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorAddMoneyUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorAddMoneyViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockAddMoneyState())
    val uiState: StateFlow<RentalVendorAddMoneyUiState> = _uiState.asStateFlow()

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

    fun onAddMoneyClick() {
        if (!_uiState.value.isSubmitEnabled) return
        // Payment processing will be wired when backend is available.
    }

    private fun mockAddMoneyState() = RentalVendorAddMoneyUiState(
        walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
        quickAmountOptions = listOf("₹500", "₹1000", "₹2000", "₹5000"),
        noteItems = listOf(
            "Share your team invite code.",
            "Share your team invite code. invite",
            "Share your team invite code.",
            "Share your team invite code.",
        ),
    )
}

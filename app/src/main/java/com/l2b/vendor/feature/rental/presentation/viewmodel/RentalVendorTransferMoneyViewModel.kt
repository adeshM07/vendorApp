package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorTransferMoneyUiState
import com.l2b.vendor.feature.rental.presentation.state.TransferTeamMember
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorTransferMoneyViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockTransferMoneyState())
    val uiState: StateFlow<RentalVendorTransferMoneyUiState> = _uiState.asStateFlow()

    fun onTeamMemberSelected(memberId: String) {
        _uiState.update { it.copy(selectedTeamMemberId = memberId) }
    }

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

    fun onTransferMoneyClick() {
        if (!_uiState.value.isSubmitEnabled) return
        // Transfer processing will be wired when backend is available.
    }

    private fun mockTransferMoneyState() = RentalVendorTransferMoneyUiState(
        walletUsageNote = "L2B wallet can be used for all your orders and operators salaries.",
        availableBalance = 600_000L,
        teamMembers = listOf(
            TransferTeamMember(id = "tm-1", displayName = "Samadhan"),
            TransferTeamMember(id = "tm-2", displayName = "Adesh klk"),
            TransferTeamMember(id = "tm-3", displayName = "Shruti Sheel"),
            TransferTeamMember(id = "tm-4", displayName = "Adesh klkiikliik"),
            TransferTeamMember(id = "tm-5", displayName = "Shruti Sheel"),
        ),
        quickAmountOptions = listOf("₹500", "₹1000", "₹2000", "₹5000"),
        noteItems = listOf(
            "Share your team invite code.",
            "Share your team invite code. invite",
            "Share your team invite code.",
            "Share your team invite code.",
        ),
    )
}

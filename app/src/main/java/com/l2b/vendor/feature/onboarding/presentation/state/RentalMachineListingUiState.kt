package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.RentalMachineEntry

enum class RentalMachineDropdownField {
    MachineryName,
    MachineryCapacity,
    MachineryVariant,
}

data class RentalMachineListingUiState(
    val machines: List<RentalMachineEntry> = emptyList(),
    val expandedMachineIndex: Int? = null,
    val expandedField: RentalMachineDropdownField? = null,
    /** FR-VENDOR-004 — Individual rental vendor self-operator declaration. */
    val showSelfOperatorDialog: Boolean = false,
    val showSuccessDialog: Boolean = false,
) {
    val canContinue: Boolean
        get() = machines.isNotEmpty() && machines.all { it.isComplete }
}

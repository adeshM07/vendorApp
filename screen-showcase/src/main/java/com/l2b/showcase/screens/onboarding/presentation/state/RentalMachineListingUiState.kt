package com.l2b.showcase.screens.onboarding.presentation.state

import com.l2b.showcase.screens.onboarding.domain.model.RentalMachineEntry

enum class RentalMachineDropdownField {
    MachineryName,
    MachineryCapacity,
    MachineryVariant,
}

data class RentalMachineListingForm(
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

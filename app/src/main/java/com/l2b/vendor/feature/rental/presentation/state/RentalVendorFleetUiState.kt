package com.l2b.vendor.feature.rental.presentation.state

enum class FleetMachineStatus {
    Active,
    Disabled,
}

enum class FleetAssignmentAction {
    Select,
    Change,
}

enum class FleetMachineActionConfirmationVariant {
    ActiveDeleteOrDisable,
    DisabledDeleteOrResume,
}

data class FleetMachineActionConfirmationState(
    val machineId: String,
    val variant: FleetMachineActionConfirmationVariant,
)

data class FleetDetailRow(
    val label: String,
    val value: String? = null,
    val action: FleetAssignmentAction? = null,
)

data class FleetMachineCard(
    val id: String,
    val machineType: String,
    val registrationId: String,
    val status: FleetMachineStatus = FleetMachineStatus.Active,
    val detailRows: List<FleetDetailRow> = emptyList(),
)

data class RentalVendorFleetUiState(
    val title: String = "Your Fleet",
    val machines: List<FleetMachineCard> = emptyList(),
    val operatorSelectionSheet: FleetOperatorSelectionSheetState? = null,
    val revealedActionMachineId: String? = null,
    val machineActionConfirmation: FleetMachineActionConfirmationState? = null,
)

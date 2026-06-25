package com.l2b.vendor.feature.rental.presentation.state

enum class AssignMachineSheetSource {
    QuickBooking,
    UpcomingBooking,
}

data class AssignableDriver(
    val id: String,
    val displayName: String,
    val isDefault: Boolean = false,
)

data class AssignableFleetMachine(
    val id: String,
    val displayName: String,
    val drivers: List<AssignableDriver>,
) {
    val defaultDriverId: String?
        get() = drivers.firstOrNull { it.isDefault }?.id ?: drivers.firstOrNull()?.id
}

data class AssignMachineSheetUiState(
    val source: AssignMachineSheetSource,
    val requestId: String,
    val machines: List<AssignableFleetMachine>,
    val selectedMachineId: String? = null,
    val selectedDriverByMachineId: Map<String, String> = emptyMap(),
) {
    val isConfirmEnabled: Boolean
        get() {
            val machineId = selectedMachineId ?: return false
            return selectedDriverByMachineId[machineId] != null
        }

    companion object {
        fun initialSelections(machines: List<AssignableFleetMachine>): Map<String, String> =
            machines.mapNotNull { machine ->
                machine.defaultDriverId?.let { driverId -> machine.id to driverId }
            }.toMap()
    }
}

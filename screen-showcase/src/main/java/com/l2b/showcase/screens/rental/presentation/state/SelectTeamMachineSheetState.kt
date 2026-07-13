package com.l2b.showcase.screens.rental.presentation.state

data class SelectTeamMachineSheetState(
    val memberId: String,
    val machines: List<FleetMachineCard>,
    val selectedMachineIdsInOrder: List<String> = emptyList(),
) {
    fun selectionOrder(machineId: String): Int? {
        val index = selectedMachineIdsInOrder.indexOf(machineId)
        return if (index >= 0) index + 1 else null
    }

    val isSelectEnabled: Boolean
        get() = selectedMachineIdsInOrder.isNotEmpty()
}

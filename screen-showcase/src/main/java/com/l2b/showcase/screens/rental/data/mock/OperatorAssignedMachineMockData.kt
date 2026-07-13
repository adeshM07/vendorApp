package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.domain.model.OperatorAssignedMachine
import com.l2b.showcase.screens.rental.domain.model.TeamMachinePriority

object OperatorAssignedMachineMockData {

    fun assignedMachines(): List<OperatorAssignedMachine> = listOf(
        OperatorAssignedMachine(
            id = "am-1",
            contactId = "9898998900",
            machineType = "Excavator",
            priority = TeamMachinePriority.Primary,
            capacity = "10 Tones",
            dlNumber = "0420110145678",
        ),
        OperatorAssignedMachine(
            id = "am-2",
            contactId = "9898998900",
            machineType = "Excavator",
            priority = TeamMachinePriority.Secondary,
            capacity = "20 Tones",
            dlNumber = "0420110145678",
        ),
        OperatorAssignedMachine(
            id = "am-3",
            contactId = "9898998900",
            machineType = "Excavator",
            priority = TeamMachinePriority.Tertiary,
            capacity = "40 Tones",
            dlNumber = "0420110145678",
        ),
    )
}

package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.presentation.state.FleetAssignmentAction
import com.l2b.showcase.screens.rental.presentation.state.FleetDetailRow
import com.l2b.showcase.screens.rental.presentation.state.FleetMachineCard
import com.l2b.showcase.screens.rental.presentation.state.FleetMachineStatus

object FleetMockData {
    fun companyFleetMachines(): List<FleetMachineCard> = listOf(
        FleetMachineCard(
            id = "fleet-excavator-1",
            machineType = "Excavators",
            registrationId = "KA03AP4555",
            status = FleetMachineStatus.Active,
            detailRows = listOf(
                FleetDetailRow(label = "Capacity", value = "10 Tones"),
                FleetDetailRow(
                    label = "Primary Operator",
                    value = "Samadhan",
                    action = FleetAssignmentAction.Change,
                ),
                FleetDetailRow(
                    label = "Secondary Operator",
                    value = "Adesh mendekar",
                    action = FleetAssignmentAction.Change,
                ),
                FleetDetailRow(
                    label = "Tertiary Operator",
                    value = "Shruti",
                    action = FleetAssignmentAction.Change,
                ),
                FleetDetailRow(label = "Attachments", value = "Bucket / Breaker"),
                FleetDetailRow(label = "Invoice number", value = "54626325235"),
            ),
        ),
        FleetMachineCard(
            id = "fleet-truck-1",
            machineType = "Truck",
            registrationId = "KA03KN7547",
            status = FleetMachineStatus.Active,
            detailRows = listOf(
                FleetDetailRow(label = "Body length", value = "6 ft"),
                FleetDetailRow(
                    label = "Driver",
                    value = "Adesh klk",
                    action = FleetAssignmentAction.Change,
                ),
                FleetDetailRow(label = "Insurance", value = "Active till 12 Dec 2025"),
            ),
        ),
        FleetMachineCard(
            id = "fleet-tipper-1",
            machineType = "Tipper",
            registrationId = "KA03CB9090",
            status = FleetMachineStatus.Active,
            detailRows = listOf(
                FleetDetailRow(label = "Wheel type", value = "6 Wheel"),
                FleetDetailRow(
                    label = "Driver",
                    action = FleetAssignmentAction.Select,
                ),
                FleetDetailRow(label = "Insurance", value = "Active till 12 Dec 2025"),
            ),
        ),
        FleetMachineCard(
            id = "fleet-excavator-disabled",
            machineType = "Excavators (Disabled)",
            registrationId = "KA03XY1234",
            status = FleetMachineStatus.Disabled,
            detailRows = listOf(
                FleetDetailRow(label = "Capacity", value = "20 Tones"),
                FleetDetailRow(label = "Primary Operator", value = "Shruti Sheel"),
                FleetDetailRow(label = "Secondary Operator", value = "Adesh klkiikliik"),
                FleetDetailRow(label = "Attachments", value = "Bucket"),
                FleetDetailRow(label = "License number", value = "54626325236"),
            ),
        ),
    )
}

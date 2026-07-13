package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.presentation.state.FleetDetailRow
import com.l2b.showcase.screens.rental.presentation.state.FleetMachineCard

object SelectTeamMachineMockData {

    fun fleetMachines(): List<FleetMachineCard> = listOf(
        FleetMachineCard(
            id = "fleet-excavator-1",
            machineType = "Excavators",
            registrationId = "KA03AP4555",
            detailRows = listOf(
                FleetDetailRow(label = "Capacity", value = "10 Tones"),
                FleetDetailRow(label = "Operator", value = "Adesh Reddy"),
                FleetDetailRow(label = "Attachments", value = "Bucket / Breaker"),
                FleetDetailRow(label = "Invoice number", value = "54626325235"),
            ),
        ),
        FleetMachineCard(
            id = "fleet-tipper-1",
            machineType = "Tipper",
            registrationId = "KA03KN7547",
            detailRows = listOf(
                FleetDetailRow(label = "Wheel Type", value = "6 Wheel"),
                FleetDetailRow(label = "Insurance", value = "Active till 12 Dec 2025"),
            ),
        ),
        FleetMachineCard(
            id = "fleet-truck-1",
            machineType = "Truck",
            registrationId = "KA03CB9090",
            detailRows = listOf(
                FleetDetailRow(label = "Body Length", value = "6 ft"),
                FleetDetailRow(label = "Insurance", value = "Active till 12 Dec 2025"),
            ),
        ),
        FleetMachineCard(
            id = "fleet-tipper-2",
            machineType = "Tipper",
            registrationId = "KA03KN7548",
            detailRows = listOf(
                FleetDetailRow(label = "Wheel Type", value = "6 Wheel"),
                FleetDetailRow(label = "Insurance", value = "Active till 12 Dec 2025"),
            ),
        ),
    )
}

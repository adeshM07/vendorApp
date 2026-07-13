package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.presentation.state.AssignableDriver
import com.l2b.showcase.screens.rental.presentation.state.AssignableFleetMachine
import com.l2b.showcase.screens.rental.presentation.state.QuickBookingRequest

object AssignMachineMockData {

    private val excavatorDrivers = listOf(
        AssignableDriver("op-samadhan", "Samadhan (default)", isDefault = true),
        AssignableDriver("op-adesh", "Adesh klk"),
        AssignableDriver("op-shruti", "Shruti Sheel"),
        AssignableDriver("op-adesh-alt", "Adesh klkiikliik"),
        AssignableDriver("op-shruti-alt", "Shruti Sheel"),
    )

    private val tipperDrivers = listOf(
        AssignableDriver("op-samadhan", "Samadhan (default)", isDefault = true),
        AssignableDriver("op-adesh", "Adesh klk"),
        AssignableDriver("op-shruti", "Shruti Sheel"),
    )

    private val excavatorMachines = listOf(
        AssignableFleetMachine(
            id = "fleet-lt-pc200",
            displayName = "L&T - PC 200",
            drivers = excavatorDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-volvo-ec350d-1",
            displayName = "Volvo - EC 350 D",
            drivers = excavatorDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-volvo-ec350d-2",
            displayName = "Volvo - EC 350 D",
            drivers = excavatorDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-jcb-220x",
            displayName = "JCB - 220X",
            drivers = excavatorDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-cat-320",
            displayName = "CAT - 320 GC",
            drivers = excavatorDrivers,
        ),
    )

    private val tipperMachines = listOf(
        AssignableFleetMachine(
            id = "fleet-tata-tipper",
            displayName = "Tata - Signa 2823",
            drivers = tipperDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-ashok-tipper",
            displayName = "Ashok Leyland - 2820",
            drivers = tipperDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-bharat-tipper",
            displayName = "BharatBenz - 2823R",
            drivers = tipperDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-eicher-tipper",
            displayName = "Eicher - Pro 6028",
            drivers = tipperDrivers,
        ),
        AssignableFleetMachine(
            id = "fleet-mahindra-tipper",
            displayName = "Mahindra - Blazo X",
            drivers = tipperDrivers,
        ),
    )

    fun machinesForRequest(request: QuickBookingRequest): List<AssignableFleetMachine> =
        machinesForMachineTitle(request.title)

    fun machinesForMachineTitle(title: String): List<AssignableFleetMachine> {
        return if (title.contains("Tipper", ignoreCase = true)) {
            tipperMachines
        } else {
            excavatorMachines
        }
    }
}

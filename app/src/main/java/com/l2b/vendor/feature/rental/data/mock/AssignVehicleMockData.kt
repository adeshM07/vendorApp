package com.l2b.vendor.feature.rental.data.mock

import com.l2b.vendor.feature.rental.presentation.state.AssignableDeliveryVehicle
import com.l2b.vendor.feature.rental.presentation.state.AssignableDriver
import com.l2b.vendor.feature.rental.presentation.state.RentalDeliveryRequest

object AssignVehicleMockData {

    private val drivers = listOf(
        AssignableDriver("drv-adesh", "Adesh (Primary)", isDefault = true),
        AssignableDriver("drv-samadhan", "Samadhan k"),
        AssignableDriver("drv-shruti", "Shruti Sheel"),
        AssignableDriver("drv-adesh-alt", "Adesh klkiikliik"),
        AssignableDriver("drv-shruti-alt", "Shruti Sheel"),
    )

    private val selfOperatorDriver = listOf(
        AssignableDriver("drv-self", "Adesh (Primary)", isDefault = true),
    )

    fun vehiclesForRequest(
        request: RentalDeliveryRequest,
        isRentalCompany: Boolean = true,
    ): List<AssignableDeliveryVehicle> =
        if (isRentalCompany) {
            companyFleetVehicles()
        } else {
            individualFleetVehicles()
        }

    private fun companyFleetVehicles(): List<AssignableDeliveryVehicle> =
        listOf(
            AssignableDeliveryVehicle(id = "veh-1", plateNumber = "TS09 CD 7845", drivers = drivers),
            AssignableDeliveryVehicle(id = "veh-2", plateNumber = "TS09 AB 4587", drivers = drivers),
            AssignableDeliveryVehicle(id = "veh-3", plateNumber = "KA03 MN 2145", drivers = drivers),
            AssignableDeliveryVehicle(id = "veh-4", plateNumber = "TS09 EF 9012", drivers = drivers),
            AssignableDeliveryVehicle(id = "veh-5", plateNumber = "AP09 GH 3344", drivers = drivers),
        )

    private fun individualFleetVehicles(): List<AssignableDeliveryVehicle> =
        listOf(
            AssignableDeliveryVehicle(id = "veh-1", plateNumber = "TS09 CD 7845", drivers = selfOperatorDriver),
            AssignableDeliveryVehicle(id = "veh-2", plateNumber = "TS09 AB 4587", drivers = selfOperatorDriver),
        )

    fun vehicleSummaryFor(request: RentalDeliveryRequest): String {
        val capacity = when {
            request.selectedVehicleLabel.contains("14", ignoreCase = true) -> "2.5 Ton Capacity"
            request.selectedVehicleLabel.contains("Ace", ignoreCase = true) -> "750 Kg Capacity"
            else -> "4.5 Ton Capacity"
        }
        return "Selected Vehicle · ${request.selectedVehicleLabel} · $capacity"
    }
}

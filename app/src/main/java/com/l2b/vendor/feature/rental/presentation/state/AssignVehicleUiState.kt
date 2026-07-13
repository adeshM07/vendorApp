package com.l2b.vendor.feature.rental.presentation.state

data class AssignableDeliveryVehicle(
    val id: String,
    val plateNumber: String,
    val drivers: List<AssignableDriver>,
) {
    val defaultDriverId: String?
        get() = drivers.firstOrNull { it.isDefault }?.id ?: drivers.firstOrNull()?.id
}

data class AssignVehicleSheetUiState(
    val requestId: String,
    val selectedVehicleSummary: String,
    val vehicles: List<AssignableDeliveryVehicle>,
    val selectedVehicleId: String? = null,
    val selectedDriverByVehicleId: Map<String, String> = emptyMap(),
) {
    val isConfirmEnabled: Boolean
        get() {
            val vehicleId = selectedVehicleId ?: return false
            return selectedDriverByVehicleId[vehicleId] != null
        }

    companion object {
        fun initialSelections(vehicles: List<AssignableDeliveryVehicle>): Map<String, String> =
            vehicles.mapNotNull { vehicle ->
                vehicle.defaultDriverId?.let { driverId -> vehicle.id to driverId }
            }.toMap()
    }
}

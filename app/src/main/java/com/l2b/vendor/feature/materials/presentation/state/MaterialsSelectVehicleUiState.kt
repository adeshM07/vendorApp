package com.l2b.vendor.feature.materials.presentation.state

import androidx.annotation.DrawableRes

data class MaterialsDeliveryVehicleOption(
    val id: String,
    val name: String,
    val capacityLabel: String,
    val etaLabel: String,
    val price: String,
    @DrawableRes val imageRes: Int,
    val lengthDimensionLabel: String? = null,
    val heightDimensionLabel: String? = null,
) {
    val specLabel: String
        get() = "$capacityLabel · $etaLabel"
}

data class MaterialsSelectVehicleUiState(
    val orderId: String = "",
    val vehicles: List<MaterialsDeliveryVehicleOption> = emptyList(),
    val selectedVehicleId: String? = null,
    val showSendDeliveryRequestDialog: Boolean = false,
) {
    val canConfirm: Boolean
        get() = selectedVehicleId != null
}

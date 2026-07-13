package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.feature.materials.presentation.state.MaterialsDeliveryVehicleOption
import com.l2b.vendor.feature.materials.presentation.state.MaterialsSelectVehicleUiState

object MaterialsSelectVehicleMockData {

    private val vehicles = listOf(
        MaterialsDeliveryVehicleOption(
            id = "3-wheeler",
            name = "3-Wheeler",
            capacityLabel = "750 Kg",
            etaLabel = "25 Mins",
            price = "₹450",
            imageRes = R.drawable.ic_material_vehicle_3_wheeler,
        ),
        MaterialsDeliveryVehicleOption(
            id = "tata-ace",
            name = "Tata Ace",
            capacityLabel = "750 Kg",
            etaLabel = "25 Mins",
            price = "₹850",
            imageRes = R.drawable.ic_material_vehicle_tata_ace,
        ),
        MaterialsDeliveryVehicleOption(
            id = "8ft-truck",
            name = "8 Ft Truck",
            capacityLabel = "1.2 Tons (1,200 Kg)",
            etaLabel = "25 Mins",
            price = "₹1000",
            imageRes = R.drawable.ic_material_vehicle_8ft_truck,
            lengthDimensionLabel = "10 FT",
            heightDimensionLabel = "6",
        ),
        MaterialsDeliveryVehicleOption(
            id = "9ft-truck",
            name = "9 Ft Truck",
            capacityLabel = "1.7 Tons (1,700 Kg)",
            etaLabel = "25 Mins",
            price = "₹1500",
            imageRes = R.drawable.ic_material_vehicle_9ft_truck,
            lengthDimensionLabel = "12 FT",
            heightDimensionLabel = "6",
        ),
        MaterialsDeliveryVehicleOption(
            id = "14ft-truck",
            name = "14 Ft Truck",
            capacityLabel = "2.5 Tons (2,500 Kg)",
            etaLabel = "25 Mins",
            price = "₹2000",
            imageRes = R.drawable.ic_material_vehicle_14ft_truck,
            lengthDimensionLabel = "19 FT",
            heightDimensionLabel = "7",
        ),
        MaterialsDeliveryVehicleOption(
            id = "17ft-truck",
            name = "17 Ft Truck",
            capacityLabel = "4.5 Tons (4,500 Kg)",
            etaLabel = "25 Mins",
            price = "₹2500",
            imageRes = R.drawable.ic_material_vehicle_17ft_truck,
            lengthDimensionLabel = "22 FT",
            heightDimensionLabel = "8",
        ),
    )

    fun uiState(orderId: String): MaterialsSelectVehicleUiState = MaterialsSelectVehicleUiState(
        orderId = orderId,
        vehicles = vehicles,
    )
}

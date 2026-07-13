package com.l2b.vendor.feature.rental.data.mock

import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryActiveOrderDetailUiState

object RentalMaterialDeliveryActiveOrderDetailMockData {

    private const val pickupAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    private const val dropAddress =
        "9th Cross Road MG, Secunderabad 500094, TS IND"

    fun detail(orderId: String): RentalMaterialDeliveryActiveOrderDetailUiState =
        when (orderId) {
            "md-op-act-1", "md-op-act-2", "md-op-act-3" -> baseDetail(
                orderId = orderId,
                orderLabel = "#ORD-987654 · 05 items",
                vehiclePlate = "KA24A3344",
                driverName = "Suresh.K.N",
            )

            "md-act-2" -> baseDetail(
                orderId = orderId,
                orderLabel = "#ORD-987654 · 05 items",
                vehiclePlate = "TS09 CD 7845",
                driverName = "Adesh (Primary)",
            )

            "md-act-3" -> baseDetail(
                orderId = orderId,
                orderLabel = "#ORD-676586 · 06 items",
                vehiclePlate = "KA03 MN 2145",
                driverName = "Shruti Sheel",
            )

            else -> baseDetail(
                orderId = orderId.ifBlank { "md-act-1" },
                orderLabel = "#ORD-12345 · 10 items",
                vehiclePlate = "KA24A3344",
                driverName = "Suresh.K.N",
            )
        }

    private fun baseDetail(
        orderId: String,
        orderLabel: String,
        vehiclePlate: String,
        driverName: String,
    ): RentalMaterialDeliveryActiveOrderDetailUiState =
        RentalMaterialDeliveryActiveOrderDetailUiState(
            orderId = orderId,
            orderLabel = orderLabel,
            customerDateLabel = "ABC Constructions · 12 Aug 2026 · 10:30 AM",
            vehiclePlateNumber = vehiclePlate,
            driverName = driverName,
            pickupAddress = pickupAddress,
            dropAddress = dropAddress,
            distanceLabel = "20 KM",
            selectedVehicleLabel = "14 Ft Truck",
            estimatedEarnings = "₹20,000",
            estimatedDuration = "1 hr 20 min",
            currentDeliveryStep = MaterialsActiveOrderDeliveryStep.Ready,
        )
}

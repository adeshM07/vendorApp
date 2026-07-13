package com.l2b.vendor.feature.rental.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryCompletedOrderDetailUiState

object RentalMaterialDeliveryCompletedOrderDetailMockData {

    private const val pickupAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    private const val dropAddress =
        "9th Cross Road MG, Secunderabad 500094, TS IND"

    private val dispatchDeliveryPhotos = listOf(
        R.drawable.ic_site_photo_1,
        R.drawable.ic_site_photo_2,
    )

    fun detail(orderId: String): RentalMaterialDeliveryCompletedOrderDetailUiState =
        when (orderId) {
            "md-comp-2", "md-comp-3", "md-comp-4" -> baseDetail(
                orderId = orderId,
                orderLabel = "#ORD-877543 · 11 items",
                vehiclePlate = "KA24A3344",
                driverName = "Suresh.K.N",
                amountPendingLabel = null,
            )

            else -> baseDetail(
                orderId = orderId.ifBlank { "md-comp-1" },
                orderLabel = "#ORD-12345 · 10 items",
                vehiclePlate = "KA24A3344",
                driverName = "Suresh.K.N",
                amountPendingLabel = "Amount pending",
            )
        }

    private fun baseDetail(
        orderId: String,
        orderLabel: String,
        vehiclePlate: String,
        driverName: String,
        amountPendingLabel: String?,
    ): RentalMaterialDeliveryCompletedOrderDetailUiState =
        RentalMaterialDeliveryCompletedOrderDetailUiState(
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
            amountPendingLabel = amountPendingLabel,
            dispatchDeliveryPhotoResIds = dispatchDeliveryPhotos,
        )
}

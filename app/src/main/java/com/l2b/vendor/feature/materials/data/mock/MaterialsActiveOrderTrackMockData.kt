package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderTrackUiState

object MaterialsActiveOrderTrackMockData {

    private const val deliveryAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    fun track(orderId: String): MaterialsActiveOrderTrackUiState {
        val activeDetail = MaterialsActiveOrderDetailMockData.detail(orderId)
        return MaterialsActiveOrderTrackUiState(
            orderId = activeDetail.orderId,
            displayOrderId = activeDetail.displayOrderId,
            orderSubtitle = "12 Aug 2026 · ${activeDetail.itemCount} Items",
            etaLabel = "25 mins away",
            deliveryPartnerName = "Rahul sharma",
            assignmentMessage = "Rahul Sharma has been assigned.",
            vehicleType = "12 Wheeler",
            vehicleRegistration = "KA 03 MN 2145",
            deliveryAddress = activeDetail.deliveryAddress.ifBlank { deliveryAddress },
            promoTitle = "Buy 500+ Bags 10% Discount",
            promoBullets = listOf(
                "Guaranteed fresh batch",
                "Doorstep delivery",
            ),
        )
    }
}

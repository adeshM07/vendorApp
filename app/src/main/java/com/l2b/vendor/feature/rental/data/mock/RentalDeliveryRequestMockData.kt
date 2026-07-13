package com.l2b.vendor.feature.rental.data.mock

import com.l2b.vendor.feature.rental.presentation.state.RentalDeliveryRequest

object RentalDeliveryRequestMockData {

    private const val pickupAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND"

    private const val dropAddress =
        "9th Cross Road MG, Secunderabad 500094, TS IND"

    fun pendingRequests(): List<RentalDeliveryRequest> = listOf(
        RentalDeliveryRequest(
            id = "dr-1",
            title = "Steel Rods · 8.5 Tons · 10 Items",
            dateTimeLabel = "12 Aug 2026 · 10:30 AM",
            pickupAddress = pickupAddress,
            dropAddress = dropAddress,
            distanceLabel = "20 KM",
            selectedVehicleLabel = "14 Ft Truck",
            estimatedEarnings = "₹20,000",
            estimatedDuration = "1 hr 20 min",
        ),
        RentalDeliveryRequest(
            id = "dr-2",
            title = "Cement Bags · 500 Bags · 8 Items",
            dateTimeLabel = "14 Aug 2026 · 2:00 PM",
            pickupAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
            dropAddress = "Whitefield Main Road Bengaluru 560066 KA IND",
            distanceLabel = "32 KM",
            selectedVehicleLabel = "Tata Ace",
            estimatedEarnings = "₹12,500",
            estimatedDuration = "2 hr 10 min",
        ),
    )
}

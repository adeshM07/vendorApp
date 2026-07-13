package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.feature.materials.presentation.state.MaterialsPenaltyHistoryItem

object MaterialsPenaltyHistoryMockData {

    fun items(): List<MaterialsPenaltyHistoryItem> = listOf(
        MaterialsPenaltyHistoryItem(
            id = "pen-1",
            title = "Order Cancellation",
            amount = "₹1000",
            date = "20 Jun 2026",
            orderId = "#ORD123131421",
            reason = "Payment & Billing Issues",
        ),
        MaterialsPenaltyHistoryItem(
            id = "pen-2",
            title = "Late Delivery",
            amount = "₹500",
            date = "14-11-2025",
            orderId = "#ORD123131421",
            reason = "Late Delivery",
        ),
        MaterialsPenaltyHistoryItem(
            id = "pen-3",
            title = "Order Cancellation",
            amount = "₹1000",
            date = "20 Jun 2026",
            orderId = "#ORD123131421",
            reason = "Payment & Billing Issues",
        ),
        MaterialsPenaltyHistoryItem(
            id = "pen-4",
            title = "Late Delivery",
            amount = "₹500",
            date = "14-11-2025",
            orderId = "#ORD123131421",
            reason = "Late Delivery",
        ),
    )
}

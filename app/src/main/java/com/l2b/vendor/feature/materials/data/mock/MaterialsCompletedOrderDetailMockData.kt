package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsCompletedOrderDetailUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItemSubEntry
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderTicketConcern

object MaterialsCompletedOrderDetailMockData {

    private val deliveryAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    private val lineItems = listOf(
        MaterialsOrderLineItem(
            name = "GVD PVC & FR Insulated 3 Core Flexible Copper Wires &...",
            quantityLabel = "",
            subEntries = listOf(
                MaterialsOrderLineItemSubEntry(
                    brandLabel = "Ambuja Cement",
                    quantityLabel = "Units :- 100 bags",
                    priceLabel = "",
                ),
                MaterialsOrderLineItemSubEntry(
                    brandLabel = "Birla Cement",
                    quantityLabel = "Units :- 100 bags",
                    priceLabel = "",
                ),
            ),
        ),
    )

    private val billItems = listOf(
        BillLineItem("Total bill", "₹9,200"),
        BillLineItem("Booking paid amount", "₹7,200"),
        BillLineItem("Extend time amount", "₹2,000"),
        BillLineItem("CGST Tax", "₹0"),
        BillLineItem("SGST Tax", "₹0"),
    )

    private const val reviewText =
        "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor " +
            "incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud " +
            "exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat."

    fun detail(orderId: String): MaterialsCompletedOrderDetailUiState = when (orderId) {
        "cmp-2" -> MaterialsCompletedOrderDetailUiState(
            orderId = "#PMNMPB121213",
            lineItems = lineItems,
            deliveryAddress = deliveryAddress,
            billItems = billItems,
            totalAmount = "₹20,000",
            rating = 3.5f,
            reviewText = reviewText,
            deliveryProofImageRes = R.drawable.ic_site_photo_1,
            ticketConcern = MaterialsOrderTicketConcern(
                category = "Payments & Billing issue",
                issueDescription = "Issue : $reviewText",
            ),
        )
        else -> MaterialsCompletedOrderDetailUiState(
            orderId = "#PMNMPB121212",
            lineItems = lineItems,
            deliveryAddress = deliveryAddress,
            billItems = billItems,
            totalAmount = "₹20,000",
            rating = 3.5f,
            reviewText = reviewText,
            deliveryProofImageRes = R.drawable.ic_site_photo_1,
        )
    }
}

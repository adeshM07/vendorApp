package com.l2b.showcase.screens.materials.presentation.state

import com.l2b.showcase.ui.details.BillLineItem

data class MaterialsOrderTicketConcern(
    val category: String,
    val issueDescription: String,
)

data class MaterialsCompletedOrderDetailForm(
    val orderId: String = "",
    val lineItems: List<MaterialsOrderLineItem> = emptyList(),
    val deliveryAddress: String = "",
    val billItems: List<BillLineItem> = emptyList(),
    val totalAmount: String = "",
    val rating: Float = 0f,
    val reviewText: String = "",
    val ticketConcern: MaterialsOrderTicketConcern? = null,
)

package com.l2b.vendor.feature.materials.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.vendor.core.ui.details.BillLineItem

data class MaterialsOrderTicketConcern(
    val category: String,
    val issueDescription: String,
)

data class MaterialsCompletedOrderDetailUiState(
    val orderId: String = "",
    val lineItems: List<MaterialsOrderLineItem> = emptyList(),
    val deliveryAddress: String = "",
    val billItems: List<BillLineItem> = emptyList(),
    val totalAmount: String = "",
    val rating: Float = 0f,
    val reviewText: String = "",
    @DrawableRes val deliveryProofImageRes: Int? = null,
    val ticketConcern: MaterialsOrderTicketConcern? = null,
)

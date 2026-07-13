package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeOrderPlaced
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItemSubEntry

object MaterialsQuickOrderMockData {

    private val materialProductThumbnails = listOf(
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
        R.drawable.ic_material_rebar,
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
    )

    fun pendingOrders(): List<MaterialsHomeOrderPlaced> {
        val primaryOrder = MaterialsHomeOrderPlaced(
            id = "mq-1",
            statusLabel = "Order Placed · 10 items",
            amount = "₹ 7,200",
            pickupScheduledLabel = "Picked up scheduled : 10 Jan 2026",
            thumbnailRes = materialProductThumbnails,
            overflowCount = 7,
            deliveryAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND",
            isFastDelivery = true,
            lineItems = listOf(
                MaterialsOrderLineItem(
                    name = "GVD PVC & FR Insulated 3 Core Flexible Copper Wires",
                    quantityLabel = "",
                    priceLabel = "₹ 3,000",
                    subEntries = listOf(
                        MaterialsOrderLineItemSubEntry(
                            brandLabel = "Ambuja Cement",
                            quantityLabel = "Units :- 100 bags",
                            priceLabel = "₹ 1,200",
                        ),
                        MaterialsOrderLineItemSubEntry(
                            brandLabel = "Birla Cement",
                            quantityLabel = "Units :- 100 bags",
                            priceLabel = "₹ 1,800",
                        ),
                    ),
                ),
                MaterialsOrderLineItem(
                    name = "Ambuja Cement",
                    quantityLabel = "Units :- 100 bags",
                    priceLabel = "₹ 3,000",
                ),
                MaterialsOrderLineItem(
                    name = "Birla Cement",
                    quantityLabel = "Units :- 100 bags",
                    priceLabel = "₹ 3,000",
                ),
            ),
            billSummary = listOf(
                BillLineItem("Materials Item Total", "₹ 6,600"),
                BillLineItem("Delivery Fee", "₹ 100"),
                BillLineItem("Applied Offer", "₹ 500", amountColor = L2BColors.Success1),
            ),
            totalBill = "₹ 7,200",
        )
        return listOf(
            primaryOrder,
            primaryOrder.copy(
                id = "mq-2",
                statusLabel = "Order Placed · 5 items",
                overflowCount = 3,
                thumbnailRes = listOf(
                    R.drawable.ic_material_cement,
                    R.drawable.ic_material_wire_coil,
                    R.drawable.ic_material_rebar,
                ),
                deliveryAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
            ),
        )
    }
}

package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleTab
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLifecycleUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem

object MaterialsOrderLifecycleMockData {

    private val materialProductThumbnails = listOf(
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
        R.drawable.ic_material_rebar,
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
    )

    private val deliveryAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    private val lineItems = listOf(
        MaterialsOrderLineItem(
            name = "GVD PVC & FR Insulated 3 Core Flexible Copper Wires",
            quantityLabel = "Units :- 100 bags",
        ),
        MaterialsOrderLineItem(
            name = "Ambuja Cement",
            quantityLabel = "Units :- 100 bags",
        ),
        MaterialsOrderLineItem(
            name = "Birla Cement",
            quantityLabel = "Units :- 100 bags",
        ),
    )

    private val billSummary = listOf(
        BillLineItem("Materials Item Total", "₹ 6,600"),
        BillLineItem("Delivery Fee", "₹ 100"),
        BillLineItem("Applied Offer", "- ₹ 500", amountColor = L2BColors.Success1),
    )

    private const val totalBill = "₹ 7,200"

    fun uiState(expandedOrderId: String? = null): MaterialsOrderLifecycleUiState =
        MaterialsOrderLifecycleUiState(
            orders = listOf(
                MaterialsOrderLifecycleItem(
                    id = "up-1",
                    statusLabel = "Confirmed · 10 items",
                    pickupScheduledLabel = "Picked up scheduled : 10 Jan 2026",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = materialProductThumbnails,
                    overflowCount = 7,
                    lineItems = lineItems,
                    billSummary = billSummary,
                    totalBill = totalBill,
                    lifecycleTab = MaterialsOrderLifecycleTab.Upcoming,
                    initiallyExpanded = expandedOrderId == "up-1",
                    showEnterOtp = true,
                ),
                MaterialsOrderLifecycleItem(
                    id = "up-2",
                    statusLabel = "Confirmed · 6 items",
                    pickupScheduledLabel = "Picked up scheduled : 12 Jan 2026",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = listOf(
                        R.drawable.ic_material_cement,
                        R.drawable.ic_material_rebar,
                        R.drawable.ic_material_wire_coil,
                    ),
                    overflowCount = 4,
                    lineItems = lineItems.take(2),
                    billSummary = billSummary,
                    totalBill = totalBill,
                    lifecycleTab = MaterialsOrderLifecycleTab.Upcoming,
                    showEnterOtp = true,
                ),
                MaterialsOrderLifecycleItem(
                    id = "act-1",
                    statusLabel = "#ORD-12345 · 11 items",
                    pickupScheduledLabel = "",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = materialProductThumbnails,
                    overflowCount = 7,
                    lifecycleTab = MaterialsOrderLifecycleTab.Active,
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    showLiveTrackOrder = true,
                ),
                MaterialsOrderLifecycleItem(
                    id = "act-2",
                    statusLabel = "#ORD-12346 · 11 items",
                    pickupScheduledLabel = "",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = materialProductThumbnails,
                    overflowCount = 7,
                    lifecycleTab = MaterialsOrderLifecycleTab.Active,
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    showLiveTrackOrder = true,
                ),
                MaterialsOrderLifecycleItem(
                    id = "act-3",
                    statusLabel = "#ORD-12347 · 11 items",
                    pickupScheduledLabel = "",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = materialProductThumbnails,
                    overflowCount = 7,
                    lifecycleTab = MaterialsOrderLifecycleTab.Active,
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                ),
                MaterialsOrderLifecycleItem(
                    id = "act-4",
                    statusLabel = "#ORD-12348 · 11 items",
                    pickupScheduledLabel = "",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = materialProductThumbnails,
                    overflowCount = 7,
                    lifecycleTab = MaterialsOrderLifecycleTab.Active,
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                ),
                MaterialsOrderLifecycleItem(
                    id = "cmp-1",
                    statusLabel = "Completed · 10 items",
                    pickupScheduledLabel = "Picked up scheduled : 8 Jan 2026",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = materialProductThumbnails,
                    overflowCount = 7,
                    lifecycleTab = MaterialsOrderLifecycleTab.Completed,
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                ),
                MaterialsOrderLifecycleItem(
                    id = "cmp-2",
                    statusLabel = "Completed · 5 items",
                    pickupScheduledLabel = "Picked up scheduled : 5 Jan 2026",
                    deliveryAddress = deliveryAddress,
                    thumbnailRes = listOf(
                        R.drawable.ic_material_cement,
                        R.drawable.ic_material_rebar,
                    ),
                    overflowCount = 3,
                    lifecycleTab = MaterialsOrderLifecycleTab.Completed,
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    disputeOpen = true,
                ),
            ),
        )
}

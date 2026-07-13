package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsCurrentEarningBreakdown
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningBreakdownLine
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeKpiCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeOrderPlaced
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeUpcomingOrder
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorHomeUiState
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter

object MaterialsHomeMockData {

    private val materialProductThumbnails = listOf(
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
        R.drawable.ic_material_rebar,
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
    )

    fun homeUiState(
        vendorName: String = "Ramesh Reddy",
        companyId: String = "10298",
        hasCatalog: Boolean = true,
    ): MaterialsVendorHomeUiState = MaterialsVendorHomeUiState(
        greeting = "Good Morning!",
        vendorName = vendorName,
        companyId = companyId,
        periodFilter = RentalHomePeriodFilter.Monthly,
        notificationCount = 6,
        currentEarning = "₹ 6,00,000",
        earningTrendPoints = listOf(0.35f, 0.42f, 0.38f, 0.55f, 0.48f, 0.62f, 0.58f, 0.72f),
        slaLabel = "SLA : 19% on time",
        periodChangeLabel = "-20.89 % • from 20 Feb",
        periodChangePositive = false,
        earningBreakdown = MaterialsCurrentEarningBreakdown(
            lines = listOf(
                MaterialsEarningBreakdownLine("Gross Revenue", "₹ 6,50,000"),
                MaterialsEarningBreakdownLine("Platform Fee", "₹ 20,000"),
                MaterialsEarningBreakdownLine("Tax Deduction", "₹ 25,000"),
                MaterialsEarningBreakdownLine("Penalties", "₹ 5,000"),
            ),
            netRevenueAmount = "₹ 6,00,000",
        ),
        kpiCards = kpiCards(),
        upcomingOrders = if (hasCatalog) upcomingOrders() else emptyList(),
        orderPlacedQueue = if (hasCatalog) orderPlacedQueue() else emptyList(),
        hasCatalog = hasCatalog,
    )

    private fun kpiCards(): List<MaterialsHomeKpiCard> = listOf(
        MaterialsHomeKpiCard(
            label = "Upcoming Orders",
            value = "10",
            trendLabel = "-8% Last Months",
            trendPositive = false,
        ),
        MaterialsHomeKpiCard(
            label = "Earning Orders",
            value = "₹ 1,00,000",
            trendLabel = "-8% Last Months",
            trendPositive = false,
        ),
        MaterialsHomeKpiCard(
            label = "Completed Orders",
            value = "12",
            trendLabel = "+14% Last Months",
            trendPositive = true,
        ),
        MaterialsHomeKpiCard(
            label = "Disputes Orders",
            value = "123",
            trendLabel = "+14% Last Months",
            trendPositive = true,
        ),
    )

    private fun upcomingOrders(): List<MaterialsHomeUpcomingOrder> = listOf(
        MaterialsHomeUpcomingOrder(
            id = "up-1",
            statusLabel = "Confirmed · 10 items",
            pickupScheduledLabel = "Picked up scheduled : 10 Jan 2026",
            thumbnailRes = materialProductThumbnails,
            overflowCount = 7,
        ),
        MaterialsHomeUpcomingOrder(
            id = "up-2",
            statusLabel = "Confirmed · 6 items",
            pickupScheduledLabel = "Picked up scheduled : 12 Jan 2026",
            thumbnailRes = listOf(
                R.drawable.ic_material_cement,
                R.drawable.ic_material_rebar,
                R.drawable.ic_material_wire_coil,
            ),
            overflowCount = 4,
        ),
    )

    private fun orderPlacedQueue(): List<MaterialsHomeOrderPlaced> {
        val primaryOrder = MaterialsHomeOrderPlaced(
            id = "op-1",
            statusLabel = "Order Placed · 10 items",
            amount = "₹ 7,200",
            pickupScheduledLabel = "Picked up scheduled : 10 Jan 2026",
            thumbnailRes = materialProductThumbnails,
            overflowCount = 7,
            deliveryAddress = "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094 TS IND",
            lineItems = listOf(
                MaterialsOrderLineItem(
                    name = "GVD PVC & FR Insulated 3 Core Flexible Copper Wires",
                    quantityLabel = "Units > 100 bags",
                ),
                MaterialsOrderLineItem(
                    name = "Ambuja Cement",
                    quantityLabel = "Units > 100 bags",
                ),
                MaterialsOrderLineItem(
                    name = "Birla Cement",
                    quantityLabel = "Units > 100 bags",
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
            primaryOrder.copy(id = "op-2"),
            MaterialsHomeOrderPlaced(
                id = "op-3",
                statusLabel = "Order Placed · 5 items",
                amount = "₹ 4,500",
                pickupScheduledLabel = "Picked up scheduled : 11 Jan 2026",
                thumbnailRes = listOf(
                    R.drawable.ic_material_cement,
                    R.drawable.ic_material_wire_coil,
                    R.drawable.ic_material_rebar,
                ),
                overflowCount = 3,
                deliveryAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                lineItems = listOf(
                    MaterialsOrderLineItem(
                        name = "Red Clay Brick",
                        quantityLabel = "Units > 500 nos",
                    ),
                ),
                billSummary = listOf(
                    BillLineItem("Materials Item Total", "₹ 4,200"),
                    BillLineItem("Delivery Fee", "₹ 300"),
                ),
                totalBill = "₹ 4,500",
            ),
        )
    }
}

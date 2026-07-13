package com.l2b.vendor.feature.materials.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter

enum class MaterialsOrderCardDisplayMode {
    Home,
    QuickBookingTakeover,
}

data class MaterialsVendorHomeUiState(
    val greeting: String = "Good Morning!",
    val vendorName: String = "",
    val companyId: String = "",
    val periodFilter: RentalHomePeriodFilter = RentalHomePeriodFilter.Monthly,
    val notificationCount: Int = 0,
    val currentEarning: String = "₹ 0",
    val earningTrendPoints: List<Float> = emptyList(),
    val slaLabel: String = "SLA : 0% on time",
    val periodChangeLabel: String = "",
    val periodChangePositive: Boolean = false,
    val earningBreakdown: MaterialsCurrentEarningBreakdown? = null,
    val kpiCards: List<MaterialsHomeKpiCard> = emptyList(),
    val upcomingOrders: List<MaterialsHomeUpcomingOrder> = emptyList(),
    val orderPlacedQueue: List<MaterialsHomeOrderPlaced> = emptyList(),
    val expandedOrderIds: Set<String> = emptySet(),
    val selectedBottomNavIndex: Int = 1,
    val hasCatalog: Boolean = false,
)

data class MaterialsHomeKpiCard(
    val label: String,
    val value: String,
    val trendLabel: String? = null,
    val trendPositive: Boolean? = null,
)

data class MaterialsEarningBreakdownLine(
    val label: String,
    val amount: String,
)

data class MaterialsCurrentEarningBreakdown(
    val lines: List<MaterialsEarningBreakdownLine>,
    val netRevenueAmount: String,
    val netRevenueLabel: String = "Net Revenue",
)

data class MaterialsHomeUpcomingOrder(
    val id: String,
    val statusLabel: String,
    val pickupScheduledLabel: String,
    @DrawableRes val thumbnailRes: List<Int>,
    val overflowCount: Int = 0,
)

data class MaterialsHomeOrderPlaced(
    val id: String,
    val statusLabel: String,
    val amount: String,
    val pickupScheduledLabel: String,
    @DrawableRes val thumbnailRes: List<Int>,
    val overflowCount: Int = 0,
    val deliveryAddress: String,
    val lineItems: List<MaterialsOrderLineItem> = emptyList(),
    val billSummary: List<BillLineItem> = emptyList(),
    val totalBill: String = "",
    val isFastDelivery: Boolean = false,
)

data class MaterialsOrderLineItemSubEntry(
    val brandLabel: String,
    val quantityLabel: String,
    val priceLabel: String,
)

data class MaterialsOrderLineItem(
    val name: String,
    val quantityLabel: String,
    val brandLabel: String? = null,
    val priceLabel: String? = null,
    val subEntries: List<MaterialsOrderLineItemSubEntry> = emptyList(),
)

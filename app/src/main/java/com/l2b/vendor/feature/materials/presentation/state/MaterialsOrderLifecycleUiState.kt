package com.l2b.vendor.feature.materials.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.vendor.core.ui.details.BillLineItem

enum class MaterialsOrderLifecycleTab {
    Upcoming,
    Active,
    Completed,
}

fun MaterialsOrderLifecycleTab.screenTitle(): String = when (this) {
    MaterialsOrderLifecycleTab.Upcoming -> "Upcoming Order"
    MaterialsOrderLifecycleTab.Active -> "Active Order"
    MaterialsOrderLifecycleTab.Completed -> "Completed Order"
}

data class MaterialsOrderLifecycleItem(
    val id: String,
    val statusLabel: String,
    val pickupScheduledLabel: String,
    val deliveryAddress: String,
    @DrawableRes val thumbnailRes: List<Int>,
    val overflowCount: Int = 0,
    val lineItems: List<MaterialsOrderLineItem> = emptyList(),
    val billSummary: List<BillLineItem> = emptyList(),
    val totalBill: String = "",
    val lifecycleTab: MaterialsOrderLifecycleTab,
    val initiallyExpanded: Boolean = false,
    val showEnterOtp: Boolean = false,
    val secondaryLabel: String? = null,
    val amountLabel: String? = null,
    val disputeOpen: Boolean = false,
    val showLiveTrackOrder: Boolean = false,
)

data class MaterialsOrderLifecycleUiState(
    val selectedTab: MaterialsOrderLifecycleTab = MaterialsOrderLifecycleTab.Upcoming,
    val orders: List<MaterialsOrderLifecycleItem> = emptyList(),
    val otpSheet: MaterialsOrderOtpSheetState? = null,
) {
    val filteredOrders: List<MaterialsOrderLifecycleItem>
        get() = orders.filter { it.lifecycleTab == selectedTab }
}

enum class MaterialsOrderOtpMode {
    Start,
    Completion,
}

fun MaterialsOrderOtpMode.sheetTitle(): String = when (this) {
    MaterialsOrderOtpMode.Start -> "Enter start OTP"
    MaterialsOrderOtpMode.Completion -> "Enter order completion OTP"
}

data class MaterialsOrderOtpSheetState(
    val orderId: String,
    val mode: MaterialsOrderOtpMode,
    val otp: String = "",
    val errorMessage: String? = null,
) {
    val canContinue: Boolean get() = otp.isNotBlank()
}

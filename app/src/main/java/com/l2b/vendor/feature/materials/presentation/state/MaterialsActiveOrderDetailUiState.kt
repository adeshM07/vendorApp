package com.l2b.vendor.feature.materials.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.vendor.core.ui.details.BillLineItem

enum class MaterialsActiveOrderDeliveryStep {
    Confirmed,
    Ready,
    Dispatched,
    InTransit,
    Delivered,
}

data class MaterialsActiveOrderDetailUiState(
    val orderId: String = "",
    val displayOrderId: String = "",
    val customerName: String = "",
    val itemCount: Int = 0,
    val amountLabel: String = "",
    @DrawableRes val thumbnailRes: List<Int> = emptyList(),
    val overflowCount: Int = 0,
    val deliveryAddress: String = "",
    val lineItems: List<MaterialsOrderLineItem> = emptyList(),
    val billSummary: List<BillLineItem> = emptyList(),
    val totalBill: String = "",
    val currentDeliveryStep: MaterialsActiveOrderDeliveryStep = MaterialsActiveOrderDeliveryStep.Confirmed,
    val deliveryStatusMessage: String = "",
    /** Epoch millis when the vendor accepted the order; drives the 5-minute cancel window. */
    val cancellationWindowStartedAtEpochMs: Long = 0L,
    val isCancelled: Boolean = false,
    val showReadyForPickupDialog: Boolean = false,
    /** User confirmed Mark Order as Ready and navigated to vehicle selection. */
    val isReadyForPickup: Boolean = false,
    /** Delivery request sent — Ready step active, Track enabled, Dispatch footer shown. */
    val isDeliveryRequestSent: Boolean = false,
    val showMarkDispatchedDialog: Boolean = false,
    val hasDispatchProof: Boolean = false,
    val pickupOtp: String = "",
    val isOrderDispatched: Boolean = false,
) {
    val isTrackEnabled: Boolean
        get() = isDeliveryRequestSent
    val headerTitle: String
        get() = displayOrderId.ifBlank { orderId }

    val customerSummary: String
        get() = "$customerName · $itemCount items"
}

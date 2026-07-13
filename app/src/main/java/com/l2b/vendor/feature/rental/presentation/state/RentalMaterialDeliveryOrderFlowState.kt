package com.l2b.vendor.feature.rental.presentation.state

enum class RentalCashCollectionMode {
    Collected,
    NotCollected,
}

enum class RentalCashNotCollectedReason(val label: String) {
    CustomerRefusedPayment("Customer refused payment"),
    CustomerUnavailable("Customer unavailable"),
    PartialPaymentReceived("Partial payment received"),
    Other("Other"),
}

enum class RentalMaterialDeliveryFooterAction {
    PickupOrder,
    CompleteOrder,
}

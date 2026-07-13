package com.l2b.vendor.feature.materials.presentation.state

data class MaterialsActiveOrderTrackUiState(
    val orderId: String = "",
    val displayOrderId: String = "",
    val orderSubtitle: String = "",
    val etaLabel: String = "",
    val deliveryPartnerName: String = "",
    val assignmentMessage: String = "",
    val vehicleType: String = "",
    val vehicleRegistration: String = "",
    val deliveryAddress: String = "",
    val promoTitle: String = "",
    val promoBullets: List<String> = emptyList(),
) {
    val headerTitle: String
        get() = "Order ${displayOrderId.ifBlank { orderId }}"

    val vehicleDriverLine: String
        get() = "$vehicleRegistration | $deliveryPartnerName"
}

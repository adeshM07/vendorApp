package com.l2b.vendor.feature.rental.presentation.state

enum class VendorNotificationIcon {
    Alert,
    Locked,
}

enum class VendorNotificationAction {
    ViewDetails,
    Chevron,
}

enum class VendorNotificationBackground {
    Default,
    WarningPink,
    WarningYellow,
}

data class VendorNotificationItem(
    val id: String,
    val title: String,
    val message: String,
    val timeAgo: String,
    val icon: VendorNotificationIcon,
    val background: VendorNotificationBackground = VendorNotificationBackground.Default,
    val action: VendorNotificationAction = VendorNotificationAction.Chevron,
)

data class VendorNotificationSection(
    val id: String,
    val title: String,
    val items: List<VendorNotificationItem>,
)

data class RentalVendorNotificationUiState(
    val sections: List<VendorNotificationSection> = emptyList(),
)

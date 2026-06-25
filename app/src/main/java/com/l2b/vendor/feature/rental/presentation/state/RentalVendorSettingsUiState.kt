package com.l2b.vendor.feature.rental.presentation.state

enum class SettingsPermissionId {
    Notification,
    GpsLocation,
    CameraAccess,
    ContactsAccess,
    GalleryMedia,
    Calendar,
    BackgroundDataUsage,
    Microphone,
}

data class SettingsPermissionToggle(
    val id: SettingsPermissionId,
    val label: String,
    val enabled: Boolean,
)

data class RentalVendorSettingsUiState(
    val permissions: List<SettingsPermissionToggle> = emptyList(),
)

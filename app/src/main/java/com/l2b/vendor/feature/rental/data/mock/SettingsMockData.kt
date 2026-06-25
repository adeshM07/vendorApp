package com.l2b.vendor.feature.rental.data.mock

import com.l2b.vendor.feature.rental.presentation.state.RentalVendorSettingsUiState
import com.l2b.vendor.feature.rental.presentation.state.SettingsPermissionId
import com.l2b.vendor.feature.rental.presentation.state.SettingsPermissionToggle

object SettingsMockData {
    fun settingsState(): RentalVendorSettingsUiState = RentalVendorSettingsUiState(
        permissions = listOf(
            SettingsPermissionToggle(SettingsPermissionId.Notification, "Notification", enabled = true),
            SettingsPermissionToggle(SettingsPermissionId.GpsLocation, "GPS Location", enabled = false),
            SettingsPermissionToggle(SettingsPermissionId.CameraAccess, "Camera Access", enabled = true),
            SettingsPermissionToggle(SettingsPermissionId.ContactsAccess, "Contacts Access", enabled = false),
            SettingsPermissionToggle(SettingsPermissionId.GalleryMedia, "Gallery / Media", enabled = false),
            SettingsPermissionToggle(SettingsPermissionId.Calendar, "Calendar", enabled = false),
            SettingsPermissionToggle(SettingsPermissionId.BackgroundDataUsage, "Background data usage", enabled = true),
            SettingsPermissionToggle(SettingsPermissionId.Microphone, "Microphone", enabled = false),
        ),
    )
}

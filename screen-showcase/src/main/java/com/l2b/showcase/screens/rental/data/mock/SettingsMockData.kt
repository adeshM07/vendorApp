package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.presentation.state.RentalVendorSettingsForm
import com.l2b.showcase.screens.rental.presentation.state.SettingsPermissionId
import com.l2b.showcase.screens.rental.presentation.state.SettingsPermissionToggle

object SettingsMockData {
    fun settingsState(): RentalVendorSettingsForm = RentalVendorSettingsForm(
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

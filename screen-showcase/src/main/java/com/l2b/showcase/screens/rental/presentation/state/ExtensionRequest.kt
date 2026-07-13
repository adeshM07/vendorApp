package com.l2b.showcase.screens.rental.presentation.state

import androidx.annotation.DrawableRes

/** Customer-initiated rental extension awaiting vendor Accept/Decline (FR-VENDOR-019). */
data class ExtensionRequest(
    val id: String,
    val bookingId: String,
    val machineTitle: String,
    val originalEndDateLabel: String,
    val extendTillLabel: String,
    val extendedAmountLabel: String,
    val registrationNumber: String,
    val operatorName: String,
    val pickupAddress: String,
    val dropAddress: String,
    @DrawableRes val machineImageRes: Int,
    val purpose: String? = null,
    val soilType: String? = null,
    @DrawableRes val sitePhotoResIds: List<Int> = emptyList(),
    @DrawableRes val odometerPhotoResIds: List<Int> = emptyList(),
)

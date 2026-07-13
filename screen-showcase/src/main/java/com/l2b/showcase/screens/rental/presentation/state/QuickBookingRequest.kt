package com.l2b.showcase.screens.rental.presentation.state

import androidx.annotation.DrawableRes

data class QuickBookingRequest(
    val id: String,
    val title: String,
    val amountLabel: String,
    val bookingForAddress: String,
    @DrawableRes val machineImageRes: Int,
    val purpose: String? = null,
    val soilType: String? = null,
    @DrawableRes val sitePhotoResIds: List<Int> = emptyList(),
    val initiallyExpanded: Boolean = false,
)

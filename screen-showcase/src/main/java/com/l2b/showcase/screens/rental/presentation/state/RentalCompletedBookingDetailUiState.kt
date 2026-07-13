package com.l2b.showcase.screens.rental.presentation.state

import androidx.annotation.DrawableRes
import com.l2b.showcase.ui.details.BillLineItem
import com.l2b.showcase.ui.sheet.OdometerLogDateGroup

data class RentalCompletedBookingDetailForm(
    val orderId: String = "",
    val machineTitle: String = "",
    val assignmentLine: String = "",
    val startedOn: String = "",
    val endedOn: String = "",
    val purpose: String = "",
    val soilType: String = "",
    @DrawableRes val sitePhotoResIds: List<Int> = emptyList(),
    val bookingForAddress: String = "",
    @DrawableRes val odometerPhotoResIds: List<Int> = emptyList(),
    val odometerLogGroups: List<OdometerLogDateGroup> = emptyList(),
    val billItems: List<BillLineItem> = emptyList(),
    val totalAmount: String = "",
    val rating: Float = 0f,
    val reviewText: String = "",
)

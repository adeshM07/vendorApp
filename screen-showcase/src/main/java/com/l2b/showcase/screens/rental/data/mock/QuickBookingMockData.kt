package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.R
import com.l2b.showcase.screens.rental.presentation.state.QuickBookingRequest

object QuickBookingMockData {
    private const val address =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    fun pendingRequests(): List<QuickBookingRequest> = listOf(
        QuickBookingRequest(
            id = "qb-1",
            title = "Excavators · 10 Tonnes · 14-16 ft",
            amountLabel = "Amount · Online Mode ₹20,000",
            bookingForAddress = address,
            machineImageRes = R.drawable.ic_fleet_machine_excavator,
            purpose = "Dozing",
            soilType = "Dry Soil",
            sitePhotoResIds = listOf(
                R.drawable.ic_site_photo_1,
                R.drawable.ic_site_photo_2,
                R.drawable.ic_site_photo_1,
                R.drawable.ic_site_photo_2,
            ),
            initiallyExpanded = true,
        ),
        QuickBookingRequest(
            id = "qb-2",
            title = "Tipper · 6 wheel",
            amountLabel = "Amount · Online Mode ₹20,000",
            bookingForAddress = address,
            machineImageRes = R.drawable.ic_fleet_machine_loader,
        ),
    )
}

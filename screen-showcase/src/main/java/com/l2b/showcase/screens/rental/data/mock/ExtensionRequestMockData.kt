package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.R
import com.l2b.showcase.screens.rental.presentation.state.ExtensionRequest

object ExtensionRequestMockData {
    private const val pickupAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
    private const val dropAddress =
        "9th Cross Road MG, Secunderabad 500094, TS IND"

    /** Dev seed matching FR-VENDOR-019 design. */
    fun pendingRequest(): ExtensionRequest = ExtensionRequest(
        id = "ext-1",
        bookingId = "PMNMPB121212",
        machineTitle = "Tipper · 6 wheel",
        originalEndDateLabel = "13 Jan 2025",
        extendTillLabel = "20 Jan (16:00)",
        extendedAmountLabel = "₹20,000",
        registrationNumber = "KA 1022987928",
        operatorName = "Samadhan",
        pickupAddress = pickupAddress,
        dropAddress = dropAddress,
        machineImageRes = R.drawable.ic_fleet_machine_loader,
        purpose = "Dozing",
        soilType = "Dry Soil",
        sitePhotoResIds = listOf(
            R.drawable.ic_site_photo_1,
            R.drawable.ic_site_photo_2,
            R.drawable.ic_site_photo_1,
            R.drawable.ic_site_photo_2,
        ),
        odometerPhotoResIds = listOf(
            R.drawable.ic_site_photo_1,
        ),
    )
}

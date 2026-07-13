package com.l2b.showcase.screens.rental.presentation.state

fun QuickBookingRequest.toUpcomingBooking(): RentalHomeUpcomingBooking =
    RentalHomeUpcomingBooking(
        id = id,
        title = title,
        dateRange = amountLabel,
        location = bookingForAddress,
        machineImageRes = machineImageRes,
    )

fun RentalHomeBookingOrder.toUpcomingBooking(): RentalHomeUpcomingBooking =
    RentalHomeUpcomingBooking(
        id = id,
        title = title,
        dateRange = dateRange,
        location = pickupAddress,
        dropAddress = dropAddress,
        machineImageRes = machineImageRes,
    )

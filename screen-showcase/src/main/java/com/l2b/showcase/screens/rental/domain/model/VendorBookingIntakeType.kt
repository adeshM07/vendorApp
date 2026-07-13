package com.l2b.showcase.screens.rental.domain.model

/**
 * Customer booking intake channel (FR-VENDOR-012 / FR-VENDOR-015).
 * - [Schedule]: appears under Home > Booking Orders for vendor review.
 * - [Quick]: urgent "Book now" request that takes over the active screen immediately.
 */
enum class VendorBookingIntakeType {
    Schedule,
    Quick,
}

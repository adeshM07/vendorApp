package com.l2b.showcase.screens.rental.presentation.state

/**
 * Who may act on the global Quick Booking takeover queue.
 * Vendor accept opens Assign Machine; Independent operator accepts for self (FR-DRV-023).
 */
enum class QuickBookingIntakeAudience {
    RentalVendor,
    IndependentOperator,
}

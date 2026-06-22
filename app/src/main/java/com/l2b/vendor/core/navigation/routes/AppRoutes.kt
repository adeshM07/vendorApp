package com.l2b.vendor.core.navigation.routes

object AppRoutes {
    const val ROOT = "root"
    const val RENTAL_VENDOR_HOME = "rental/home"
    const val RENTAL_UPCOMING_BOOKINGS = "rental/upcoming-bookings"
    const val RENTAL_COMPLETED_BOOKING_DETAIL = "rental/completed-booking/{bookingId}"
    const val DESIGN_COLORS = "design/colors"
    const val DESIGN_TYPOGRAPHY = "design/typography"
    const val DESIGN_COMPONENTS = "design/components"
    /** @deprecated Use [DESIGN_COLORS] */
    const val PLACEHOLDER = DESIGN_COLORS

    fun completedBookingDetail(bookingId: String): String =
        "rental/completed-booking/$bookingId"
}
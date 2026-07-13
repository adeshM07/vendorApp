package com.l2b.showcase.screens.rental.data.session

object OperatorPauseTaskSession {
    private var pendingPausedBookingId: String? = null

    fun publishPauseCompleted(bookingId: String) {
        pendingPausedBookingId = bookingId
    }

    fun consumePauseCompleted(): String? {
        val bookingId = pendingPausedBookingId
        pendingPausedBookingId = null
        return bookingId
    }
}

package com.l2b.showcase.screens.rental.data.session

object OperatorResumeTaskSession {
    private var pendingResumedBookingId: String? = null
    private var pendingShowSuccessDialog: Boolean = false

    fun publishResumeCompleted(bookingId: String, showSuccessDialog: Boolean = true) {
        pendingResumedBookingId = bookingId
        pendingShowSuccessDialog = showSuccessDialog
    }

    fun consumeResumeCompleted(): Pair<String, Boolean>? {
        val bookingId = pendingResumedBookingId ?: return null
        val showSuccess = pendingShowSuccessDialog
        pendingResumedBookingId = null
        pendingShowSuccessDialog = false
        return bookingId to showSuccess
    }
}

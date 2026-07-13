package com.l2b.vendor.feature.rental.data.session

/**
 * Hands off a completed End Task flow from [OperatorEndTaskScreen] back to
 * [OperatorBookingLifecycleScreen] after OTP verification (FR-DRV-013).
 */
object OperatorEndTaskSession {
    private var pendingCompletedBookingId: String? = null
    private var pendingShowSuccessDialog: Boolean = false

    fun publishEndTaskSuccess(bookingId: String) {
        pendingCompletedBookingId = bookingId
        pendingShowSuccessDialog = true
    }

    fun consumeCompletion(): Pair<String, Boolean>? {
        val bookingId = pendingCompletedBookingId ?: return null
        val showSuccess = pendingShowSuccessDialog
        pendingCompletedBookingId = null
        pendingShowSuccessDialog = false
        return bookingId to showSuccess
    }
}

package com.l2b.showcase.screens.rental.data.session

/**
 * Hands off a completed Start Task flow from [OperatorStartTaskScreen] back to
 * [OperatorBookingLifecycleScreen] after OTP verification (FR-DRV-011).
 */
object OperatorStartTaskSession {
    private var pendingActivatedBookingId: String? = null
    private var pendingShowSuccessDialog: Boolean = false

    fun publishStartTaskSuccess(bookingId: String) {
        pendingActivatedBookingId = bookingId
        pendingShowSuccessDialog = true
    }

    fun consumeActivation(): Pair<String, Boolean>? {
        val bookingId = pendingActivatedBookingId ?: return null
        val showSuccess = pendingShowSuccessDialog
        pendingActivatedBookingId = null
        pendingShowSuccessDialog = false
        return bookingId to showSuccess
    }
}

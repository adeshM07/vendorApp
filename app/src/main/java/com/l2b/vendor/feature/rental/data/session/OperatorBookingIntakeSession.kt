package com.l2b.vendor.feature.rental.data.session

import com.l2b.vendor.feature.rental.presentation.state.QuickBookingRequest
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

sealed interface OperatorBookingIntakeEvent {
    data class QuickBookingAccepted(val request: QuickBookingRequest) : OperatorBookingIntakeEvent
    data class BookingOrderAccepted(val orderId: String) : OperatorBookingIntakeEvent
    data class BookingOrderDeclined(val orderId: String) : OperatorBookingIntakeEvent
}

/**
 * Bridges global Quick Booking overlay (AppShell) to Independent operator Home state.
 */
@Singleton
class OperatorBookingIntakeSession @Inject constructor() {

    private val _events = MutableSharedFlow<OperatorBookingIntakeEvent>(extraBufferCapacity = 8)
    val events: SharedFlow<OperatorBookingIntakeEvent> = _events.asSharedFlow()

    fun notifyQuickBookingAccepted(request: QuickBookingRequest) {
        _events.tryEmit(OperatorBookingIntakeEvent.QuickBookingAccepted(request))
    }

    fun notifyBookingOrderAccepted(orderId: String) {
        _events.tryEmit(OperatorBookingIntakeEvent.BookingOrderAccepted(orderId))
    }

    fun notifyBookingOrderDeclined(orderId: String) {
        _events.tryEmit(OperatorBookingIntakeEvent.BookingOrderDeclined(orderId))
    }
}

package com.l2b.vendor.feature.rental.data.session

import com.l2b.vendor.feature.rental.presentation.state.QuickBookingIntakeAudience
import com.l2b.vendor.feature.rental.presentation.state.QuickBookingRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Global quick-booking queue. When non-empty, the Quick Booking takeover overlay
 * must appear above whichever screen the vendor is on (FR-VENDOR-012).
 */
@Singleton
class QuickBookingSession @Inject constructor() {

    private val _pendingRequests = MutableStateFlow<List<QuickBookingRequest>>(emptyList())
    val pendingRequests: StateFlow<List<QuickBookingRequest>> = _pendingRequests.asStateFlow()

    private val _audience = MutableStateFlow<QuickBookingIntakeAudience?>(null)
    val audience: StateFlow<QuickBookingIntakeAudience?> = _audience.asStateFlow()

    private val _overlayDismissed = MutableStateFlow(false)

    val isTakeoverVisible: Flow<Boolean> = combine(_pendingRequests, _overlayDismissed) { requests, dismissed ->
        requests.isNotEmpty() && !dismissed
    }

    fun seedPendingRequests(
        requests: List<QuickBookingRequest>,
        audience: QuickBookingIntakeAudience,
    ) {
        _pendingRequests.value = requests
        _audience.value = audience
        _overlayDismissed.value = false
    }

    fun enqueueRequest(
        request: QuickBookingRequest,
        audience: QuickBookingIntakeAudience,
    ) {
        _pendingRequests.update { it + request }
        _audience.value = audience
        _overlayDismissed.value = false
    }

    fun dismissOverlay() {
        _overlayDismissed.value = true
    }

    fun removeRequest(id: String) {
        _pendingRequests.update { requests -> requests.filterNot { it.id == id } }
        if (_pendingRequests.value.isEmpty()) {
            _overlayDismissed.value = false
            _audience.value = null
        }
    }

    fun clear() {
        _pendingRequests.value = emptyList()
        _audience.value = null
        _overlayDismissed.value = false
    }
}

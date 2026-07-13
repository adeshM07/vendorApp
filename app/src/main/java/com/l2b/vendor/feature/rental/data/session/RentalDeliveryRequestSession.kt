package com.l2b.vendor.feature.rental.data.session

import com.l2b.vendor.feature.rental.presentation.state.RentalDeliveryRequest
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Global materials delivery-request queue for rental vendors (company and individual).
 * When non-empty, the Delivery Request takeover appears above any screen.
 */
@Singleton
class RentalDeliveryRequestSession @Inject constructor() {

    private val _pendingRequests = MutableStateFlow<List<RentalDeliveryRequest>>(emptyList())
    val pendingRequests: StateFlow<List<RentalDeliveryRequest>> = _pendingRequests.asStateFlow()

    private val _overlayDismissed = MutableStateFlow(false)

    val isTakeoverVisible: Flow<Boolean> = combine(_pendingRequests, _overlayDismissed) { requests, dismissed ->
        requests.isNotEmpty() && !dismissed
    }

    fun seedPendingRequests(requests: List<RentalDeliveryRequest>) {
        _pendingRequests.value = requests
        _overlayDismissed.value = false
    }

    fun enqueueRequest(request: RentalDeliveryRequest) {
        _pendingRequests.update { it + request }
        _overlayDismissed.value = false
    }

    fun dismissOverlay() {
        _overlayDismissed.value = true
    }

    fun removeRequest(id: String) {
        _pendingRequests.update { requests -> requests.filterNot { it.id == id } }
        if (_pendingRequests.value.isEmpty()) {
            _overlayDismissed.value = false
        }
    }

    fun clear() {
        _pendingRequests.value = emptyList()
        _overlayDismissed.value = false
    }
}

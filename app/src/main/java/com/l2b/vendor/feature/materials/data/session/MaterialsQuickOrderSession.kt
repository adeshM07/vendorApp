package com.l2b.vendor.feature.materials.data.session

import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeOrderPlaced
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Global materials urgent-order queue. When non-empty, the Quick Booking takeover
 * overlay appears above whichever screen the materials vendor is on.
 */
@Singleton
class MaterialsQuickOrderSession @Inject constructor() {

    private val _pendingOrders = MutableStateFlow<List<MaterialsHomeOrderPlaced>>(emptyList())
    val pendingOrders: StateFlow<List<MaterialsHomeOrderPlaced>> = _pendingOrders.asStateFlow()

    private val _overlayDismissed = MutableStateFlow(false)

    val isTakeoverVisible: Flow<Boolean> = combine(_pendingOrders, _overlayDismissed) { orders, dismissed ->
        orders.isNotEmpty() && !dismissed
    }

    fun seedPendingOrders(orders: List<MaterialsHomeOrderPlaced>) {
        _pendingOrders.value = orders
        _overlayDismissed.value = false
    }

    fun enqueueOrder(order: MaterialsHomeOrderPlaced) {
        _pendingOrders.update { it + order }
        _overlayDismissed.value = false
    }

    fun dismissOverlay() {
        _overlayDismissed.value = true
    }

    fun removeOrder(id: String) {
        _pendingOrders.update { orders -> orders.filterNot { it.id == id } }
        if (_pendingOrders.value.isEmpty()) {
            _overlayDismissed.value = false
        }
    }

    fun clear() {
        _pendingOrders.value = emptyList()
        _overlayDismissed.value = false
    }
}

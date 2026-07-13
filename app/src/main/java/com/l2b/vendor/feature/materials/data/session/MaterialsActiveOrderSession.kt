package com.l2b.vendor.feature.materials.data.session

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

/**
 * In-memory active-order progress for mock UI.
 * Persists delivery-request state across navigation (detail ↔ select vehicle).
 */
@Singleton
class MaterialsActiveOrderSession @Inject constructor() {

    private val _deliveryRequestSentOrderIds = MutableStateFlow<Set<String>>(emptySet())
    val deliveryRequestSentOrderIds: StateFlow<Set<String>> = _deliveryRequestSentOrderIds.asStateFlow()

    fun isDeliveryRequestSent(orderId: String): Boolean =
        orderId.isNotBlank() && _deliveryRequestSentOrderIds.value.contains(orderId)

    fun markDeliveryRequestSent(orderId: String) {
        if (orderId.isBlank()) return
        _deliveryRequestSentOrderIds.update { it + orderId }
    }

    private val _dispatchedOrderIds = MutableStateFlow<Set<String>>(emptySet())
    val dispatchedOrderIds: StateFlow<Set<String>> = _dispatchedOrderIds.asStateFlow()

    fun isOrderDispatched(orderId: String): Boolean =
        orderId.isNotBlank() && _dispatchedOrderIds.value.contains(orderId)

    fun markOrderDispatched(orderId: String) {
        if (orderId.isBlank()) return
        _dispatchedOrderIds.update { it + orderId }
    }

    fun clear() {
        _deliveryRequestSentOrderIds.value = emptySet()
        _dispatchedOrderIds.value = emptySet()
    }
}

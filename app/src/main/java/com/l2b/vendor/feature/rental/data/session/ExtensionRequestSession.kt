package com.l2b.vendor.feature.rental.data.session

import com.l2b.vendor.feature.rental.presentation.state.ExtensionRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Global extension-request queue. When non-empty, the extension dialog overlay
 * appears above the current vendor screen (FR-VENDOR-019).
 */
@Singleton
class ExtensionRequestSession @Inject constructor() {

    private val _pendingRequests = MutableStateFlow<List<ExtensionRequest>>(emptyList())
    val pendingRequests: StateFlow<List<ExtensionRequest>> = _pendingRequests.asStateFlow()

    val currentRequest: ExtensionRequest?
        get() = _pendingRequests.value.firstOrNull()

    val isDialogVisible: Boolean
        get() = _pendingRequests.value.isNotEmpty()

    fun seedPendingRequest(request: ExtensionRequest) {
        _pendingRequests.value = listOf(request)
    }

    fun enqueueRequest(request: ExtensionRequest) {
        _pendingRequests.update { it + request }
    }

    fun removeRequest(id: String) {
        _pendingRequests.update { requests -> requests.filterNot { it.id == id } }
    }

    fun clear() {
        _pendingRequests.value = emptyList()
    }
}

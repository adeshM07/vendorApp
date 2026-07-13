package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.materials.data.mock.MaterialsActiveOrderDetailMockData
import com.l2b.vendor.feature.materials.data.session.MaterialsActiveOrderSession
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MaterialsActiveOrderDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val activeOrderSession: MaterialsActiveOrderSession,
) : ViewModel() {

    private val orderId: String = savedStateHandle.get<String>("orderId").orEmpty()

    private val _uiState = MutableStateFlow(initialUiState())
    val uiState: StateFlow<MaterialsActiveOrderDetailUiState> = _uiState.asStateFlow()

    private fun initialUiState(): MaterialsActiveOrderDetailUiState {
        var state = MaterialsActiveOrderDetailMockData.detail(orderId)
        if (activeOrderSession.isDeliveryRequestSent(orderId)) {
            state = applyDeliverySentState(state)
        }
        if (activeOrderSession.isOrderDispatched(orderId)) {
            state = applyDispatchedState(state)
        }
        return state
    }

    init {
        activeOrderSession.deliveryRequestSentOrderIds
            .onEach {
                if (activeOrderSession.isDeliveryRequestSent(orderId)) {
                    onDeliveryRequestSent()
                }
            }
            .launchIn(viewModelScope)

        activeOrderSession.dispatchedOrderIds
            .onEach {
                if (activeOrderSession.isOrderDispatched(orderId)) {
                    onOrderDispatched()
                }
            }
            .launchIn(viewModelScope)
    }

    fun onCancelOrderConfirmed(@Suppress("UNUSED_PARAMETER") reason: String) {
        _uiState.update { it.copy(isCancelled = true, showReadyForPickupDialog = false) }
    }

    fun onReadyForPickupClick() {
        _uiState.update { it.copy(showReadyForPickupDialog = true) }
    }

    fun onDismissReadyForPickupDialog() {
        _uiState.update { it.copy(showReadyForPickupDialog = false) }
    }

    fun onConfirmReadyForPickup(onConfirmed: (String) -> Unit = {}) {
        val id = _uiState.value.orderId
        _uiState.update {
            it.copy(
                showReadyForPickupDialog = false,
                isReadyForPickup = true,
            )
        }
        onConfirmed(id)
        // TODO: submit ready-for-pickup to repository when API is available.
    }

    fun onDispatchOrderClick() {
        _uiState.update {
            it.copy(
                showMarkDispatchedDialog = true,
                hasDispatchProof = false,
            )
        }
    }

    fun onDismissMarkDispatchedDialog() {
        _uiState.update {
            it.copy(
                showMarkDispatchedDialog = false,
                hasDispatchProof = false,
            )
        }
    }

    fun onDispatchProofCaptured() {
        _uiState.update { it.copy(hasDispatchProof = true) }
        // TODO: capture/upload handover proof when camera API is wired.
    }

    fun onConfirmDispatched() {
        if (!_uiState.value.hasDispatchProof) return
        activeOrderSession.markOrderDispatched(_uiState.value.orderId)
        _uiState.update { current ->
            applyDispatchedState(current).copy(
                showMarkDispatchedDialog = false,
                hasDispatchProof = false,
            )
        }
        // TODO: submit dispatch confirmation to repository when API is available.
    }

    fun onDeliveryRequestSent() {
        _uiState.update { current ->
            if (current.isDeliveryRequestSent) return@update current
            applyDeliverySentState(current)
        }
    }

    private fun onOrderDispatched() {
        _uiState.update { current ->
            if (current.isOrderDispatched) return@update current
            applyDispatchedState(current)
        }
    }

    private fun applyDeliverySentState(state: MaterialsActiveOrderDetailUiState): MaterialsActiveOrderDetailUiState =
        state.copy(
            isDeliveryRequestSent = true,
            isReadyForPickup = true,
            currentDeliveryStep = MaterialsActiveOrderDeliveryStep.Ready,
            deliveryStatusMessage = "A delivery partner will be assigned shortly.",
        )

    private fun applyDispatchedState(state: MaterialsActiveOrderDetailUiState): MaterialsActiveOrderDetailUiState =
        state.copy(
            isDeliveryRequestSent = true,
            isOrderDispatched = true,
            currentDeliveryStep = MaterialsActiveOrderDeliveryStep.Dispatched,
            deliveryStatusMessage = "Order handed over to the delivery partner.",
        )
}

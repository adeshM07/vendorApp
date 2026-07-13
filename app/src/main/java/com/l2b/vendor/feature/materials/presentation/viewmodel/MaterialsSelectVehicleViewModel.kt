package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsSelectVehicleMockData
import com.l2b.vendor.feature.materials.data.session.MaterialsActiveOrderSession
import com.l2b.vendor.feature.materials.presentation.state.MaterialsSelectVehicleUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MaterialsSelectVehicleViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val activeOrderSession: MaterialsActiveOrderSession,
) : ViewModel() {

    private val orderId: String = savedStateHandle.get<String>("orderId").orEmpty()

    private val _uiState = MutableStateFlow(MaterialsSelectVehicleMockData.uiState(orderId))
    val uiState: StateFlow<MaterialsSelectVehicleUiState> = _uiState.asStateFlow()

    fun onVehicleSelected(vehicleId: String) {
        _uiState.update { it.copy(selectedVehicleId = vehicleId) }
    }

    fun onConfirmClick() {
        if (_uiState.value.selectedVehicleId == null) return
        _uiState.update { it.copy(showSendDeliveryRequestDialog = true) }
    }

    fun onDismissSendDeliveryRequestDialog() {
        _uiState.update { it.copy(showSendDeliveryRequestDialog = false) }
    }

    fun onSendDeliveryRequest(onSent: (orderId: String, vehicleId: String) -> Unit = { _, _ -> }) {
        val state = _uiState.value
        val vehicleId = state.selectedVehicleId ?: return
        _uiState.update { it.copy(showSendDeliveryRequestDialog = false) }
        activeOrderSession.markDeliveryRequestSent(state.orderId)
        onSent(state.orderId, vehicleId)
        // TODO: submit delivery request to logistics API when available.
    }
}

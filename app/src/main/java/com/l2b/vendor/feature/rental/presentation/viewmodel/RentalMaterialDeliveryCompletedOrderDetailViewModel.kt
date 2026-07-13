package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.RentalMaterialDeliveryCompletedOrderDetailMockData
import com.l2b.vendor.feature.rental.presentation.state.RentalMaterialDeliveryCompletedOrderDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalMaterialDeliveryCompletedOrderDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val orderId: String = savedStateHandle.get<String>("orderId").orEmpty()

    private val _uiState = MutableStateFlow(
        RentalMaterialDeliveryCompletedOrderDetailMockData.detail(orderId),
    )
    val uiState: StateFlow<RentalMaterialDeliveryCompletedOrderDetailUiState> = _uiState.asStateFlow()
}

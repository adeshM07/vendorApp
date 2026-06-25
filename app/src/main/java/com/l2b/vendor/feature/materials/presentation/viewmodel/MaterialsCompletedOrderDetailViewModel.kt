package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsCompletedOrderDetailMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsCompletedOrderDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MaterialsCompletedOrderDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val orderId: String = savedStateHandle.get<String>("orderId").orEmpty()

    private val _uiState = MutableStateFlow(MaterialsCompletedOrderDetailMockData.detail(orderId))
    val uiState: StateFlow<MaterialsCompletedOrderDetailUiState> = _uiState.asStateFlow()
}

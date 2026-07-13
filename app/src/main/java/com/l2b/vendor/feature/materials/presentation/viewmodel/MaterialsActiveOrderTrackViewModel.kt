package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsActiveOrderTrackMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderTrackUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MaterialsActiveOrderTrackViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val orderId: String = savedStateHandle.get<String>("orderId").orEmpty()

    private val _uiState = MutableStateFlow(MaterialsActiveOrderTrackMockData.track(orderId))
    val uiState: StateFlow<MaterialsActiveOrderTrackUiState> = _uiState.asStateFlow()
}

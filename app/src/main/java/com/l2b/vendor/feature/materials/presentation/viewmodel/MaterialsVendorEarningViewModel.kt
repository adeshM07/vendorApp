package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsEarningMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorEarningUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MaterialsVendorEarningViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(MaterialsEarningMockData.uiState())
    val uiState: StateFlow<MaterialsVendorEarningUiState> = _uiState.asStateFlow()
}

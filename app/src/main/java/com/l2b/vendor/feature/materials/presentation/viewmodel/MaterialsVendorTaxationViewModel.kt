package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsTaxationMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsTaxationReportAction
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorTaxationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class MaterialsVendorTaxationViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(MaterialsTaxationMockData.uiState())
    val uiState: StateFlow<MaterialsVendorTaxationUiState> = _uiState.asStateFlow()

    fun onReportActionConfirmed(
        action: MaterialsTaxationReportAction,
        startDate: LocalDate,
        endDate: LocalDate,
    ) {
        // TODO(FR-MAT-020): Submit download/request to backend when API is available.
    }
}

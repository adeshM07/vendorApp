package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.OperatorAssignedMachineMockData
import com.l2b.vendor.feature.rental.presentation.state.OperatorAssignedMachineUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@HiltViewModel
class OperatorAssignedMachineViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        OperatorAssignedMachineUiState(
            machines = OperatorAssignedMachineMockData.assignedMachines(),
            isLoading = false,
        ),
    )
    val uiState: StateFlow<OperatorAssignedMachineUiState> = _uiState.asStateFlow()
}

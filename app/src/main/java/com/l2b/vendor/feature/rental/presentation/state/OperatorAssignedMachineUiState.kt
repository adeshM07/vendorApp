package com.l2b.vendor.feature.rental.presentation.state

import com.l2b.vendor.feature.rental.domain.model.OperatorAssignedMachine

data class OperatorAssignedMachineUiState(
    val machines: List<OperatorAssignedMachine> = emptyList(),
    val isLoading: Boolean = true,
)

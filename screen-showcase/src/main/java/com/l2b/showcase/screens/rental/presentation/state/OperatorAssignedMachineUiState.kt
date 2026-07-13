package com.l2b.showcase.screens.rental.presentation.state

import com.l2b.showcase.screens.rental.domain.model.OperatorAssignedMachine

data class OperatorAssignedMachineForm(
    val machines: List<OperatorAssignedMachine> = emptyList(),
    val isLoading: Boolean = true,
)

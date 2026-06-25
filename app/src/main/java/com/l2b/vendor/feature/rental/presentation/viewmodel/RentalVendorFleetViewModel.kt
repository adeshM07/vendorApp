package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.FleetMockData
import com.l2b.vendor.feature.rental.data.mock.FleetOperatorMockData
import com.l2b.vendor.feature.rental.presentation.state.FleetAssignmentAction
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineActionConfirmationState
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineActionConfirmationVariant
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineStatus
import com.l2b.vendor.feature.rental.presentation.state.FleetOperatorSelectionSheetState
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorFleetUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorFleetViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        RentalVendorFleetUiState(
            machines = FleetMockData.companyFleetMachines(),
        ),
    )
    val uiState: StateFlow<RentalVendorFleetUiState> = _uiState.asStateFlow()

    fun onAddMachineClick() {
        // Navigates to machine listing flow when wired.
    }

    fun onMachineActionsRevealed(machineId: String) {
        _uiState.update { it.copy(revealedActionMachineId = machineId) }
    }

    fun onMachineActionsHidden() {
        _uiState.update { it.copy(revealedActionMachineId = null) }
    }

    fun onMachineActionConfirmationRequested(machineId: String) {
        val machine = _uiState.value.machines.find { it.id == machineId } ?: return
        val variant = when (machine.status) {
            FleetMachineStatus.Active -> FleetMachineActionConfirmationVariant.ActiveDeleteOrDisable
            FleetMachineStatus.Disabled -> FleetMachineActionConfirmationVariant.DisabledDeleteOrResume
        }
        _uiState.update {
            it.copy(
                machineActionConfirmation = FleetMachineActionConfirmationState(
                    machineId = machineId,
                    variant = variant,
                ),
                revealedActionMachineId = null,
            )
        }
    }

    fun onDismissMachineActionConfirmation() {
        _uiState.update { it.copy(machineActionConfirmation = null) }
    }

    fun onConfirmDisableFromDialog() {
        val machineId = _uiState.value.machineActionConfirmation?.machineId ?: return
        onDisableMachine(machineId)
        onDismissMachineActionConfirmation()
    }

    fun onConfirmResumeFromDialog() {
        val machineId = _uiState.value.machineActionConfirmation?.machineId ?: return
        onResumeMachine(machineId)
        onDismissMachineActionConfirmation()
    }

    fun onConfirmDeleteFromDialog() {
        val machineId = _uiState.value.machineActionConfirmation?.machineId ?: return
        onDeleteMachine(machineId)
        onDismissMachineActionConfirmation()
    }

    fun onDisableMachine(machineId: String) {
        _uiState.update { state ->
            state.copy(
                machines = state.machines.map { machine ->
                    if (machine.id == machineId) {
                        machine.copy(status = FleetMachineStatus.Disabled)
                    } else {
                        machine
                    }
                },
                revealedActionMachineId = null,
            )
        }
    }

    fun onDeleteMachine(machineId: String) {
        _uiState.update { state ->
            state.copy(
                machines = state.machines.filterNot { it.id == machineId },
                revealedActionMachineId = null,
            )
        }
    }

    fun onResumeMachine(machineId: String) {
        _uiState.update { state ->
            state.copy(
                machines = state.machines.map { machine ->
                    if (machine.id == machineId) {
                        machine.copy(status = FleetMachineStatus.Active)
                    } else {
                        machine
                    }
                },
                revealedActionMachineId = null,
            )
        }
    }

    fun onAssignmentActionClick(machineId: String, rowLabel: String) {
        val machine = _uiState.value.machines.find { it.id == machineId } ?: return
        val currentRow = machine.detailRows.find { it.label == rowLabel }
        val currentOperator = currentRow?.value?.let { value ->
            FleetOperatorMockData.vendorOperators().find { operator ->
                value.equals(operator.name, ignoreCase = true) ||
                    value.equals(operator.name.substringBefore(" ("), ignoreCase = true)
            }
        }
        _uiState.update {
            it.copy(
                operatorSelectionSheet = FleetOperatorSelectionSheetState(
                    machineId = machineId,
                    rowLabel = rowLabel,
                    operators = FleetOperatorMockData.vendorOperators(),
                    selectedOperatorId = currentOperator?.id,
                ),
            )
        }
    }

    fun onOperatorSheetDismiss() {
        _uiState.update { it.copy(operatorSelectionSheet = null) }
    }

    fun onOperatorSelected(operatorId: String) {
        val sheet = _uiState.value.operatorSelectionSheet ?: return
        val operator = sheet.operators.find { it.id == operatorId } ?: return
        _uiState.update { state ->
            state.copy(
                machines = state.machines.map { machine ->
                    if (machine.id != sheet.machineId) {
                        machine
                    } else {
                        machine.copy(
                            detailRows = machine.detailRows.map { row ->
                                if (row.label != sheet.rowLabel) {
                                    row
                                } else {
                                    row.copy(
                                        value = operator.name,
                                        action = FleetAssignmentAction.Change,
                                    )
                                }
                            },
                        )
                    }
                },
                operatorSelectionSheet = null,
            )
        }
    }
}

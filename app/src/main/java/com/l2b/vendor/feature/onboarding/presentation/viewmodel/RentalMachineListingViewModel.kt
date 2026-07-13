package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.RentalMachineEntry
import com.l2b.vendor.feature.onboarding.presentation.state.RentalMachineDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalMachineListingUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalMachineListingViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val onboardingSession: RentalVendorOnboardingSession,
) : ViewModel() {

    private val machineCount: Int =
        savedStateHandle.get<Int>("machineCount")?.coerceAtLeast(1) ?: 1

    private val fromOnboarding: Boolean =
        savedStateHandle.get<Boolean>("fromOnboarding") ?: true

    private val _uiState = MutableStateFlow(
        RentalMachineListingUiState(
            machines = List(machineCount) { RentalMachineEntry() },
        ),
    )
    val uiState: StateFlow<RentalMachineListingUiState> = _uiState.asStateFlow()

    fun onDropdownExpandedChange(
        machineIndex: Int,
        field: RentalMachineDropdownField,
        expanded: Boolean,
    ) {
        _uiState.update { state ->
            if (expanded) {
                state.copy(expandedMachineIndex = machineIndex, expandedField = field)
            } else if (
                state.expandedMachineIndex == machineIndex &&
                state.expandedField == field
            ) {
                state.copy(expandedMachineIndex = null, expandedField = null)
            } else {
                state
            }
        }
    }

    fun onMachineryNameSelected(machineIndex: Int, value: String) {
        updateMachine(machineIndex) { it.copy(machineryName = value) }
        closeDropdown()
    }

    fun onMachineryCapacitySelected(machineIndex: Int, value: String) {
        updateMachine(machineIndex) { it.copy(machineryCapacity = value) }
        closeDropdown()
    }

    fun onMachineryVariantSelected(machineIndex: Int, value: String) {
        updateMachine(machineIndex) { it.copy(machineryVariant = value) }
        closeDropdown()
    }

    fun onRegistrationSerialChange(machineIndex: Int, value: String) {
        updateMachine(machineIndex) { it.copy(registrationSerialNo = value) }
    }

    fun onRcDocumentUploaded(machineIndex: Int) {
        updateMachine(machineIndex) { it.copy(hasRcDocument = true) }
    }

    fun onInsuranceDocumentUploaded(machineIndex: Int) {
        updateMachine(machineIndex) { it.copy(hasInsuranceDocument = true) }
    }

    fun onTpiCertificateUploaded(machineIndex: Int) {
        updateMachine(machineIndex) { it.copy(hasTpiCertificate = true) }
    }

    fun onContinue(onFleetAddComplete: () -> Unit = {}) {
        if (!_uiState.value.canContinue) return
        if (fromOnboarding) {
            _uiState.update { it.copy(showSelfOperatorDialog = true) }
        } else {
            onFleetAddComplete()
        }
    }

    fun onSelfOperatorNoSkill() {
        recordSelfOperatorDeclaration(hasSkill = false)
    }

    fun onSelfOperatorHasSkill(onNavigateToSkills: () -> Unit) {
        onboardingSession.setSelfOperatorEligible(true)
        _uiState.update { it.copy(showSelfOperatorDialog = false) }
        onNavigateToSkills()
    }

    private fun recordSelfOperatorDeclaration(hasSkill: Boolean) {
        onboardingSession.setSelfOperatorEligible(hasSkill)
        _uiState.update {
            it.copy(
                showSelfOperatorDialog = false,
                showSuccessDialog = true,
            )
        }
    }

    fun onSkipKyc(onNavigate: () -> Unit) {
        _uiState.update { it.copy(showSuccessDialog = false) }
        onNavigate()
    }

    fun onCompleteKyc(onNavigate: () -> Unit) {
        _uiState.update { it.copy(showSuccessDialog = false) }
        onNavigate()
    }

    private fun updateMachine(
        machineIndex: Int,
        transform: (RentalMachineEntry) -> RentalMachineEntry,
    ) {
        _uiState.update { state ->
            state.copy(
                machines = state.machines.mapIndexed { index, machine ->
                    if (index == machineIndex) transform(machine) else machine
                },
            )
        }
    }

    private fun closeDropdown() {
        _uiState.update { it.copy(expandedMachineIndex = null, expandedField = null) }
    }
}

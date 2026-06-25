package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.RentalSkillEntry
import com.l2b.vendor.feature.onboarding.presentation.state.RentalSkillDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorSkillsListingUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorSkillsListingViewModel @Inject constructor(
    private val onboardingSession: RentalVendorOnboardingSession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(RentalVendorSkillsListingUiState())
    val uiState: StateFlow<RentalVendorSkillsListingUiState> = _uiState.asStateFlow()

    fun onDropdownExpandedChange(
        skillIndex: Int,
        field: RentalSkillDropdownField,
        expanded: Boolean,
    ) {
        _uiState.update { state ->
            if (expanded) {
                state.copy(expandedSkillIndex = skillIndex, expandedField = field)
            } else if (
                state.expandedSkillIndex == skillIndex &&
                state.expandedField == field
            ) {
                state.copy(expandedSkillIndex = null, expandedField = null)
            } else {
                state
            }
        }
    }

    fun onSkillNameSelected(skillIndex: Int, value: String) {
        updateSkill(skillIndex) { it.copy(skillName = value) }
        closeDropdown()
    }

    fun onCapacitySelected(skillIndex: Int, value: String) {
        updateSkill(skillIndex) { it.copy(capacity = value) }
        closeDropdown()
    }

    fun onDlDocumentUploaded(skillIndex: Int) {
        updateSkill(skillIndex) { it.copy(hasDlDocument = true) }
    }

    fun onAddSkill() {
        _uiState.update { it.copy(skills = it.skills + RentalSkillEntry()) }
    }

    fun onRemoveSkill(skillIndex: Int) {
        _uiState.update { state ->
            if (state.skills.size <= 1) return@update state
            state.copy(
                skills = state.skills.filterIndexed { index, _ -> index != skillIndex },
                expandedSkillIndex = null,
                expandedField = null,
            )
        }
    }

    fun onContinue() {
        if (!_uiState.value.canContinue) return
        onboardingSession.setListedSkills(_uiState.value.skills)
        _uiState.update { it.copy(showSuccessDialog = true) }
    }

    fun onSkipKyc(onNavigate: () -> Unit) {
        _uiState.update { it.copy(showSuccessDialog = false) }
        onNavigate()
    }

    fun onCompleteKyc(onNavigate: () -> Unit) {
        _uiState.update { it.copy(showSuccessDialog = false) }
        onNavigate()
    }

    private fun updateSkill(
        skillIndex: Int,
        transform: (RentalSkillEntry) -> RentalSkillEntry,
    ) {
        _uiState.update { state ->
            state.copy(
                skills = state.skills.mapIndexed { index, skill ->
                    if (index == skillIndex) transform(skill) else skill
                },
            )
        }
    }

    private fun closeDropdown() {
        _uiState.update { it.copy(expandedSkillIndex = null, expandedField = null) }
    }
}

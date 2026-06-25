package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.OperatorSkillEntry
import com.l2b.vendor.feature.onboarding.presentation.state.OperatorSkillDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.OperatorSkillsListingUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OperatorSkillsListingViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val operatorOnboardingSession: OperatorOnboardingSession,
) : ViewModel() {

    val fromProfile: Boolean = savedStateHandle.get<Boolean>("fromProfile") ?: false

    private val _uiState = MutableStateFlow(resolveInitialState())
    val uiState: StateFlow<OperatorSkillsListingUiState> = _uiState.asStateFlow()

    fun onDropdownExpandedChange(
        skillIndex: Int,
        field: OperatorSkillDropdownField,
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

    fun onExperienceSelected(skillIndex: Int, value: String) {
        updateSkill(skillIndex) { it.copy(experience = value) }
        closeDropdown()
    }

    fun onDlFrontDocumentUploaded(skillIndex: Int) {
        updateSkill(skillIndex) { it.copy(hasDlFrontDocument = true) }
    }

    fun onDlBackDocumentUploaded(skillIndex: Int) {
        updateSkill(skillIndex) { it.copy(hasDlBackDocument = true) }
    }

    fun onAddSkill() {
        _uiState.update { it.copy(skills = it.skills + OperatorSkillEntry()) }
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

    fun onContinue(onProfileSaved: () -> Unit = {}) {
        if (!_uiState.value.canContinue) return
        if (fromProfile) {
            val existingSkills = operatorOnboardingSession.listedSkills.value
            val newSkills = _uiState.value.skills.filter { it.isComplete }
            operatorOnboardingSession.setListedSkills(existingSkills + newSkills)
            onProfileSaved()
            return
        }
        operatorOnboardingSession.setListedSkills(_uiState.value.skills)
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

    private fun resolveInitialState(): OperatorSkillsListingUiState {
        if (fromProfile) {
            return OperatorSkillsListingUiState(skills = listOf(OperatorSkillEntry()))
        }
        val existingSkills = operatorOnboardingSession.listedSkills.value
        return if (existingSkills.isNotEmpty()) {
            OperatorSkillsListingUiState(skills = existingSkills)
        } else {
            OperatorSkillsListingUiState()
        }
    }

    private fun updateSkill(
        skillIndex: Int,
        transform: (OperatorSkillEntry) -> OperatorSkillEntry,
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

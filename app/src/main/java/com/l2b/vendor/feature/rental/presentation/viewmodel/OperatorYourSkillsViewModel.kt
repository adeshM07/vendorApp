package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession
import com.l2b.vendor.feature.rental.presentation.screen.home.operator.skills.toListedSkills
import com.l2b.vendor.feature.rental.presentation.state.OperatorYourSkillsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OperatorYourSkillsViewModel @Inject constructor(
    private val operatorOnboardingSession: OperatorOnboardingSession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(OperatorYourSkillsUiState())
    val uiState: StateFlow<OperatorYourSkillsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            operatorOnboardingSession.listedSkills.collect { skills ->
                val listedSkills = skills.toListedSkills()
                _uiState.update { state ->
                    state.copy(
                        skills = listedSkills,
                        revealedSkillId = state.revealedSkillId
                            ?.takeIf { revealedId -> listedSkills.any { it.id == revealedId } },
                    )
                }
            }
        }
    }

    fun onSkillRevealed(skillId: String) {
        _uiState.update { it.copy(revealedSkillId = skillId) }
    }

    fun onSkillActionsHidden() {
        _uiState.update { it.copy(revealedSkillId = null) }
    }

    fun onDeleteSkill(skillId: String) {
        val index = skillId.removePrefix("skill-").toIntOrNull() ?: return
        val updated = operatorOnboardingSession.listedSkills.value
            .filterIndexed { skillIndex, _ -> skillIndex != index }
        operatorOnboardingSession.setListedSkills(updated)
    }
}

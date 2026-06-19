package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.domain.model.AppLanguage
import com.l2b.vendor.feature.onboarding.domain.repository.OnboardingRepository
import com.l2b.vendor.feature.onboarding.presentation.state.LanguageSelectionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageSelectionViewModel @Inject constructor(
    private val onboardingRepository: OnboardingRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(LanguageSelectionUiState())
    val uiState: StateFlow<LanguageSelectionUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val saved = onboardingRepository.getSelectedLanguage()
            if (saved != null) {
                _uiState.update { it.copy(selectedLanguage = saved) }
            }
        }
    }

    fun onLanguageSelected(language: AppLanguage) {
        _uiState.update { it.copy(selectedLanguage = language) }
    }

    fun onGetStarted(onSuccess: () -> Unit) {
        val selected = _uiState.value.selectedLanguage
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            onboardingRepository.saveSelectedLanguage(selected)
            _uiState.update { it.copy(isSaving = false) }
            onSuccess()
        }
    }
}

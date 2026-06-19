package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.AppLanguage

data class LanguageSelectionUiState(
    val languages: List<AppLanguage> = AppLanguage.entries,
    val selectedLanguage: AppLanguage = AppLanguage.default,
    val isSaving: Boolean = false,
) {
    val canContinue: Boolean = !isSaving
}

package com.l2b.showcase.screens.onboarding.presentation.state

import com.l2b.showcase.screens.onboarding.domain.model.AppLanguage

data class LanguageSelectionForm(
    val languages: List<AppLanguage> = AppLanguage.entries,
    val selectedLanguage: AppLanguage = AppLanguage.default,
    val isSaving: Boolean = false,
) {
    val canContinue: Boolean = !isSaving
}

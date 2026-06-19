package com.l2b.vendor.feature.onboarding.data.repository

import com.l2b.vendor.feature.onboarding.data.local.OnboardingPreferences
import com.l2b.vendor.feature.onboarding.domain.model.AppLanguage
import com.l2b.vendor.feature.onboarding.domain.repository.OnboardingRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OnboardingRepositoryImpl @Inject constructor(
    private val preferences: OnboardingPreferences,
) : OnboardingRepository {

    override suspend fun getSelectedLanguage(): AppLanguage? =
        AppLanguage.fromCode(preferences.getLanguageCode())

    override suspend fun saveSelectedLanguage(language: AppLanguage) {
        preferences.setLanguageCode(language.code)
    }
}

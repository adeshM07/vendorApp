package com.l2b.vendor.feature.onboarding.domain.repository

import com.l2b.vendor.feature.onboarding.domain.model.AppLanguage

interface OnboardingRepository {
    suspend fun getSelectedLanguage(): AppLanguage?
    suspend fun saveSelectedLanguage(language: AppLanguage)
}

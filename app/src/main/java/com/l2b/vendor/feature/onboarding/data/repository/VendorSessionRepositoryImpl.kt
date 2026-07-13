package com.l2b.vendor.feature.onboarding.data.repository

import com.l2b.vendor.feature.onboarding.data.local.VendorSessionPreferences
import com.l2b.vendor.feature.onboarding.domain.model.StoredOperatorAffiliation
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VendorSessionRepositoryImpl @Inject constructor(
    private val preferences: VendorSessionPreferences,
) : VendorSessionRepository {

    override suspend fun hasActiveSession(): Boolean =
        !getLoggedInMobileNumber().isNullOrBlank()

    override suspend fun getLoggedInMobileNumber(): String? =
        preferences.getLoggedInMobileNumber()

    override suspend fun saveLogin(mobileNumber: String) {
        preferences.saveLogin(mobileNumber)
    }

    override suspend fun getUserRole(): UserRole? =
        preferences.getUserRole()

    override suspend fun saveUserRole(role: UserRole) {
        preferences.saveUserRole(role)
    }

    override suspend fun getVendorCategory(): VendorCategory? =
        preferences.getVendorCategory()

    override suspend fun saveVendorCategory(category: VendorCategory) {
        preferences.saveVendorCategory(category)
    }

    override suspend fun isMaterialsOnboardingComplete(): Boolean =
        preferences.isMaterialsOnboardingComplete()

    override suspend fun saveMaterialsOnboardingComplete(complete: Boolean) {
        preferences.saveMaterialsOnboardingComplete(complete)
    }

    override suspend fun isRentalOnboardingComplete(): Boolean =
        preferences.isRentalOnboardingComplete()

    override suspend fun saveRentalOnboardingComplete(complete: Boolean) {
        preferences.saveRentalOnboardingComplete(complete)
    }

    override suspend fun isOperatorOnboardingComplete(): Boolean =
        preferences.isOperatorOnboardingComplete()

    override suspend fun saveOperatorOnboardingComplete(complete: Boolean) {
        preferences.saveOperatorOnboardingComplete(complete)
    }

    override suspend fun getOperatorAffiliation(): StoredOperatorAffiliation? =
        preferences.getOperatorAffiliation()

    override suspend fun saveOperatorAffiliation(affiliation: StoredOperatorAffiliation) {
        preferences.saveOperatorAffiliation(affiliation)
    }

    override suspend fun clearSession() {
        preferences.clearSession()
    }
}

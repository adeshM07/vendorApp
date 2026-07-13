package com.l2b.vendor.feature.onboarding.domain.repository

import com.l2b.vendor.feature.onboarding.domain.model.StoredOperatorAffiliation
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory

interface VendorSessionRepository {
    suspend fun hasActiveSession(): Boolean
    suspend fun getLoggedInMobileNumber(): String?
    suspend fun saveLogin(mobileNumber: String)
    suspend fun getUserRole(): UserRole?
    suspend fun saveUserRole(role: UserRole)
    suspend fun getVendorCategory(): VendorCategory?
    suspend fun saveVendorCategory(category: VendorCategory)
    suspend fun isMaterialsOnboardingComplete(): Boolean
    suspend fun saveMaterialsOnboardingComplete(complete: Boolean)
    suspend fun isRentalOnboardingComplete(): Boolean
    suspend fun saveRentalOnboardingComplete(complete: Boolean)
    suspend fun isOperatorOnboardingComplete(): Boolean
    suspend fun saveOperatorOnboardingComplete(complete: Boolean)
    suspend fun getOperatorAffiliation(): StoredOperatorAffiliation?
    suspend fun saveOperatorAffiliation(affiliation: StoredOperatorAffiliation)
    suspend fun clearSession()
}

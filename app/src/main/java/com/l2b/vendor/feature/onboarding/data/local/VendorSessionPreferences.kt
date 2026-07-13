package com.l2b.vendor.feature.onboarding.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.vendor.feature.onboarding.domain.model.StoredOperatorAffiliation
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import androidx.datastore.preferences.core.booleanPreferencesKey
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.vendorSessionDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "vendor_session_preferences",
)

@Singleton
class VendorSessionPreferences @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val dataStore = context.vendorSessionDataStore

    suspend fun getLoggedInMobileNumber(): String? =
        dataStore.data
            .map { prefs -> prefs[LOGGED_IN_MOBILE_KEY] }
            .first()

    suspend fun saveLogin(mobileNumber: String) {
        dataStore.edit { prefs ->
            prefs[LOGGED_IN_MOBILE_KEY] = mobileNumber
        }
    }

    suspend fun getUserRole(): UserRole? =
        dataStore.data
            .map { prefs ->
                prefs[USER_ROLE_KEY]?.let { value ->
                    runCatching { UserRole.valueOf(value) }.getOrNull()
                }
            }
            .first()

    suspend fun saveUserRole(role: UserRole) {
        dataStore.edit { prefs ->
            prefs[USER_ROLE_KEY] = role.name
        }
    }

    suspend fun getVendorCategory(): VendorCategory? =
        dataStore.data
            .map { prefs ->
                prefs[VENDOR_CATEGORY_KEY]?.let { value ->
                    runCatching { VendorCategory.valueOf(value) }.getOrNull()
                }
            }
            .first()

    suspend fun saveVendorCategory(category: VendorCategory) {
        dataStore.edit { prefs ->
            prefs[VENDOR_CATEGORY_KEY] = category.name
        }
    }

    suspend fun isMaterialsOnboardingComplete(): Boolean =
        dataStore.data
            .map { prefs -> prefs[MATERIALS_ONBOARDING_COMPLETE_KEY] ?: false }
            .first()

    suspend fun saveMaterialsOnboardingComplete(complete: Boolean) {
        dataStore.edit { prefs ->
            prefs[MATERIALS_ONBOARDING_COMPLETE_KEY] = complete
        }
    }

    suspend fun isRentalOnboardingComplete(): Boolean =
        dataStore.data
            .map { prefs -> prefs[RENTAL_ONBOARDING_COMPLETE_KEY] ?: false }
            .first()

    suspend fun saveRentalOnboardingComplete(complete: Boolean) {
        dataStore.edit { prefs ->
            prefs[RENTAL_ONBOARDING_COMPLETE_KEY] = complete
        }
    }

    suspend fun isOperatorOnboardingComplete(): Boolean =
        dataStore.data
            .map { prefs -> prefs[OPERATOR_ONBOARDING_COMPLETE_KEY] ?: false }
            .first()

    suspend fun saveOperatorOnboardingComplete(complete: Boolean) {
        dataStore.edit { prefs ->
            prefs[OPERATOR_ONBOARDING_COMPLETE_KEY] = complete
        }
    }

    suspend fun getOperatorAffiliation(): StoredOperatorAffiliation? =
        dataStore.data
            .map { prefs ->
                val modeValue = prefs[OPERATOR_AFFILIATION_MODE_KEY] ?: return@map null
                val mode = runCatching { OperatorAffiliationMode.valueOf(modeValue) }.getOrNull()
                    ?: return@map null
                StoredOperatorAffiliation(
                    mode = mode,
                    companyId = prefs[OPERATOR_COMPANY_ID_KEY],
                )
            }
            .first()

    suspend fun saveOperatorAffiliation(affiliation: StoredOperatorAffiliation) {
        dataStore.edit { prefs ->
            prefs[OPERATOR_AFFILIATION_MODE_KEY] = affiliation.mode.name
            affiliation.companyId?.let { companyId ->
                prefs[OPERATOR_COMPANY_ID_KEY] = companyId
            } ?: prefs.remove(OPERATOR_COMPANY_ID_KEY)
        }
    }

    suspend fun clearSession() {
        dataStore.edit { prefs ->
            prefs.remove(LOGGED_IN_MOBILE_KEY)
            prefs.remove(USER_ROLE_KEY)
            prefs.remove(VENDOR_CATEGORY_KEY)
            prefs.remove(MATERIALS_ONBOARDING_COMPLETE_KEY)
            prefs.remove(RENTAL_ONBOARDING_COMPLETE_KEY)
            prefs.remove(OPERATOR_ONBOARDING_COMPLETE_KEY)
            prefs.remove(OPERATOR_AFFILIATION_MODE_KEY)
            prefs.remove(OPERATOR_COMPANY_ID_KEY)
        }
    }

    companion object {
        private val LOGGED_IN_MOBILE_KEY = stringPreferencesKey("logged_in_mobile_number")
        private val USER_ROLE_KEY = stringPreferencesKey("user_role")
        private val VENDOR_CATEGORY_KEY = stringPreferencesKey("vendor_category")
        private val MATERIALS_ONBOARDING_COMPLETE_KEY =
            booleanPreferencesKey("materials_onboarding_complete")
        private val RENTAL_ONBOARDING_COMPLETE_KEY =
            booleanPreferencesKey("rental_onboarding_complete")
        private val OPERATOR_ONBOARDING_COMPLETE_KEY =
            booleanPreferencesKey("operator_onboarding_complete")
        private val OPERATOR_AFFILIATION_MODE_KEY = stringPreferencesKey("operator_affiliation_mode")
        private val OPERATOR_COMPANY_ID_KEY = stringPreferencesKey("operator_company_id")
    }
}

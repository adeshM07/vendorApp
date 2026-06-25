package com.l2b.vendor.app

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.core.navigation.routes.OnboardingRoutes
import com.l2b.vendor.feature.materials.data.session.MaterialsInventorySession
import com.l2b.vendor.feature.onboarding.data.session.MaterialsOnboardingSession
import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession
import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession
import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.rental.data.mock.OperatorYourSkillsMockData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class AppStartDestination {
    /** Splash → Rental Home (returning logged-in vendor). */
    ReturningUser,
    /** Splash → Operator Home (Independent or Under Vendor per session). */
    ReturningOperator,
    /** Splash → Materials Home (returning logged-in materials partner). */
    ReturningMaterials,
    /** Full onboarding graph from splash. */
    Onboarding,
}

@HiltViewModel
class AppNavigationViewModel @Inject constructor(
    private val vendorSessionRepository: VendorSessionRepository,
    private val rentalVendorOnboardingSession: RentalVendorOnboardingSession,
    private val operatorOnboardingSession: OperatorOnboardingSession,
    private val materialsOnboardingSession: MaterialsOnboardingSession,
    private val materialsInventorySession: MaterialsInventorySession,
) : ViewModel() {

    private val _startDestination = MutableStateFlow<AppStartDestination?>(null)
    val startDestination: StateFlow<AppStartDestination?> = _startDestination.asStateFlow()

    private val _onboardingStartRoute = MutableStateFlow(OnboardingRoutes.SPLASH)
    val onboardingStartRoute: StateFlow<String> = _onboardingStartRoute.asStateFlow()

    /** Bumped on logout so [AppNavHost] recreates even when destination stays [AppStartDestination.Onboarding]. */
    private val _navHostKey = MutableStateFlow(0)
    val navHostKey: StateFlow<Int> = _navHostKey.asStateFlow()

    init {
        viewModelScope.launch {
            if (AppDevFlags.START_ON_OPERATOR_HOME_FOR_TESTING) {
                seedOperatorDevAffiliationIfNeeded()
            }
            restoreOperatorAffiliationFromSession()
            resolveLaunchDestination()
        }
    }

    fun onLogout(onSessionCleared: () -> Unit) {
        viewModelScope.launch {
            vendorSessionRepository.clearSession()
            rentalVendorOnboardingSession.clear()
            operatorOnboardingSession.clear()
            materialsOnboardingSession.clear()
            materialsInventorySession.clear()
            _navHostKey.value += 1
            resolveLaunchDestination()
            onSessionCleared()
        }
    }

    private suspend fun resolveLaunchDestination() {
        val hasSession = vendorSessionRepository.hasActiveSession() ||
            AppDevFlags.START_ON_RENTAL_HOME_FOR_TESTING ||
            AppDevFlags.START_ON_MATERIALS_HOME_FOR_TESTING
        val userRole = vendorSessionRepository.getUserRole()
        val vendorCategory = vendorSessionRepository.getVendorCategory()
        val materialsOnboardingComplete = vendorSessionRepository.isMaterialsOnboardingComplete()

        _onboardingStartRoute.value = when {
            userRole == UserRole.VendorOwner &&
                vendorCategory == VendorCategory.Materials &&
                !materialsOnboardingComplete ->
                OnboardingRoutes.MATERIALS_VENDOR_TELL_US_ABOUT_YOURSELF
            userRole == UserRole.VendorOwner && vendorCategory == null ->
                OnboardingRoutes.VENDOR_CATEGORY_SELECTION
            else -> OnboardingRoutes.SPLASH
        }

        _startDestination.value = when {
            AppDevFlags.START_ON_OPERATOR_HOME_FOR_TESTING ->
                AppStartDestination.ReturningOperator
            AppDevFlags.START_ON_MATERIALS_HOME_FOR_TESTING ->
                AppStartDestination.ReturningMaterials
            userRole == UserRole.OperatorDriver && hasSession ->
                AppStartDestination.ReturningOperator
            hasSession &&
                vendorCategory == VendorCategory.Materials &&
                materialsOnboardingComplete ->
                AppStartDestination.ReturningMaterials
            hasSession -> AppStartDestination.ReturningUser
            else -> AppStartDestination.Onboarding
        }
    }

    private suspend fun restoreOperatorAffiliationFromSession() {
        val storedAffiliation = vendorSessionRepository.getOperatorAffiliation() ?: return
        operatorOnboardingSession.saveAffiliation(
            mode = storedAffiliation.mode,
            companyId = storedAffiliation.companyId,
        )
    }

    private fun seedOperatorDevAffiliationIfNeeded() {
        if (operatorOnboardingSession.affiliationMode != null) return

        val affiliationMode = if (AppDevFlags.OPERATOR_INDEPENDENT_MODE_FOR_TESTING) {
            OperatorAffiliationMode.Independent
        } else {
            OperatorAffiliationMode.UnderVendor
        }
        operatorOnboardingSession.saveAffiliation(
            mode = affiliationMode,
            companyId = if (affiliationMode == OperatorAffiliationMode.UnderVendor) "10298" else null,
        )
        operatorOnboardingSession.setListedSkills(OperatorYourSkillsMockData.sessionSkills())
    }
}

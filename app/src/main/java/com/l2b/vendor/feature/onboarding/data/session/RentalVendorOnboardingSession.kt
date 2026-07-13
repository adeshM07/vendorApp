package com.l2b.vendor.feature.onboarding.data.session

import com.l2b.vendor.feature.onboarding.domain.model.RentalSkillEntry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * In-memory onboarding decisions for the active rental vendor registration.
 * Persists self-operator eligibility from FR-VENDOR-004 and company vs individual
 * vendor type until backend session exists.
 */
@Singleton
class RentalVendorOnboardingSession @Inject constructor() {

    private val _selfOperatorEligible = MutableStateFlow<Boolean?>(null)
    val selfOperatorEligible: StateFlow<Boolean?> = _selfOperatorEligible.asStateFlow()

    private val _listedSkills = MutableStateFlow<List<RentalSkillEntry>>(emptyList())
    val listedSkills: StateFlow<List<RentalSkillEntry>> = _listedSkills.asStateFlow()

    /** `true` = company rental vendor; `false` = individual rental vendor. */
    private var _isRentalCompany: Boolean? = null
    val isRentalCompany: Boolean?
        get() = _isRentalCompany

    fun setIsRentalCompany(isCompany: Boolean) {
        _isRentalCompany = isCompany
    }

    fun isIndividualVendor(): Boolean = _isRentalCompany == false

    fun setSelfOperatorEligible(eligible: Boolean) {
        _selfOperatorEligible.value = eligible
    }

    fun setListedSkills(skills: List<RentalSkillEntry>) {
        _listedSkills.value = skills
    }

    fun clear() {
        _selfOperatorEligible.value = null
        _listedSkills.value = emptyList()
        _isRentalCompany = null
    }
}

package com.l2b.showcase.screens.onboarding.data.session

import com.l2b.showcase.screens.onboarding.domain.model.RentalSkillEntry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * In-memory onboarding decisions for the active rental vendor registration.
 * Persists self-operator eligibility from FR-VENDOR-004 until backend session exists.
 */
class RentalVendorOnboardingSession constructor() {

    private val _selfOperatorEligible = MutableStateFlow<Boolean?>(null)
    val selfOperatorEligible: StateFlow<Boolean?> = _selfOperatorEligible.asStateFlow()

    private val _listedSkills = MutableStateFlow<List<RentalSkillEntry>>(emptyList())
    val listedSkills: StateFlow<List<RentalSkillEntry>> = _listedSkills.asStateFlow()

    fun setSelfOperatorEligible(eligible: Boolean) {
        _selfOperatorEligible.value = eligible
    }

    fun setListedSkills(skills: List<RentalSkillEntry>) {
        _listedSkills.value = skills
    }

    fun clear() {
        _selfOperatorEligible.value = null
        _listedSkills.value = emptyList()
    }
}

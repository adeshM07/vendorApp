package com.l2b.vendor.feature.onboarding.data.session

import com.l2b.vendor.feature.onboarding.domain.model.OperatorAffiliationMode
import com.l2b.vendor.feature.onboarding.domain.model.OperatorSkillEntry
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OperatorOnboardingSession @Inject constructor() {

    var affiliationMode: OperatorAffiliationMode? = null
        private set

    var companyId: String? = null
        private set

    private val _listedSkills = MutableStateFlow<List<OperatorSkillEntry>>(emptyList())
    val listedSkills: StateFlow<List<OperatorSkillEntry>> = _listedSkills.asStateFlow()

    fun saveAffiliation(mode: OperatorAffiliationMode, companyId: String?) {
        affiliationMode = mode
        this.companyId = companyId
    }

    /** Affiliation from FR-DRV-002; defaults to Under Vendor when unset. */
    fun resolvedAffiliationMode(): OperatorAffiliationMode =
        affiliationMode ?: OperatorAffiliationMode.UnderVendor

    fun isIndependentOperator(): Boolean =
        resolvedAffiliationMode() == OperatorAffiliationMode.Independent

    fun setListedSkills(skills: List<OperatorSkillEntry>) {
        _listedSkills.value = skills
    }

    fun clear() {
        affiliationMode = null
        companyId = null
        _listedSkills.value = emptyList()
    }
}

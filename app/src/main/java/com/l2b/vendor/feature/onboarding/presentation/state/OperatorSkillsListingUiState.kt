package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.OperatorSkillEntry

enum class OperatorSkillDropdownField {
    SkillName,
    Capacity,
    Experience,
}

data class OperatorSkillsListingUiState(
    val skills: List<OperatorSkillEntry> = listOf(OperatorSkillEntry()),
    val expandedSkillIndex: Int? = null,
    val expandedField: OperatorSkillDropdownField? = null,
    val showSuccessDialog: Boolean = false,
) {
    val canContinue: Boolean
        get() = skills.isNotEmpty() && skills.all { it.isComplete }

    val canRemoveSkill: Boolean
        get() = skills.size > 1
}

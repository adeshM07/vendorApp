package com.l2b.showcase.screens.onboarding.presentation.state

import com.l2b.showcase.screens.onboarding.domain.model.RentalSkillEntry

enum class RentalSkillDropdownField {
    SkillName,
    Capacity,
}

data class RentalVendorSkillsListingForm(
    val skills: List<RentalSkillEntry> = listOf(RentalSkillEntry()),
    val expandedSkillIndex: Int? = null,
    val expandedField: RentalSkillDropdownField? = null,
    val showSuccessDialog: Boolean = false,
) {
    val canContinue: Boolean
        get() = skills.isNotEmpty() && skills.all { it.isComplete }

    val canRemoveSkill: Boolean
        get() = skills.size > 1
}

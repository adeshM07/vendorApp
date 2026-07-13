package com.l2b.showcase.screens.onboarding.presentation.screen.skills

data class SkillsListingConfig(
    val progress: Float,
    val showProgress: Boolean = true,
    val showAddSkills: Boolean,
    val continueButtonText: String = "Continue",
    val skillSectionTitle: (index: Int) -> String,
) {
    companion object {
        val Vendor = SkillsListingConfig(
            progress = 0.72f,
            showAddSkills = true,
            skillSectionTitle = { index -> "Skill ${index + 1}" },
        )

        val Operator = SkillsListingConfig(
            progress = 0.5f,
            showAddSkills = true,
            skillSectionTitle = { _ -> "Skill details" },
        )

        val OperatorProfile = SkillsListingConfig(
            progress = 0f,
            showProgress = false,
            showAddSkills = true,
            continueButtonText = "Save",
            skillSectionTitle = { index -> "Skill ${index + 1}" },
        )
    }
}

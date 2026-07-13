package com.l2b.showcase.screens.onboarding.domain.model

data class OperatorSkillEntry(
    val skillName: String? = null,
    val capacity: String? = null,
    val experience: String? = null,
    val hasDlFrontDocument: Boolean = false,
    val hasDlBackDocument: Boolean = false,
) {
    val isComplete: Boolean
        get() = !skillName.isNullOrBlank() &&
            !capacity.isNullOrBlank() &&
            !experience.isNullOrBlank() &&
            hasDlFrontDocument &&
            hasDlBackDocument
}

object ExperienceCatalog {
    val options = listOf(
        "Less than 1 year",
        "1 - 3 years",
        "3 - 5 years",
        "5 - 10 years",
        "10+ years",
    )
}

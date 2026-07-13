package com.l2b.showcase.screens.onboarding.domain.model

data class RentalSkillEntry(
    val skillName: String? = null,
    val capacity: String? = null,
    val hasDlDocument: Boolean = false,
) {
    val isComplete: Boolean
        get() = !skillName.isNullOrBlank() &&
            !capacity.isNullOrBlank() &&
            hasDlDocument
}

object SkillCatalog {
    val skillNames = listOf(
        "Excavator",
        "Crane",
        "Tipper",
        "Truck",
        "Bulldozer",
    )

    val capacities = listOf(
        "10 Tonnes - 40 Tonnes",
        "10 Tonnes",
        "20 Tonnes",
        "40 Tonnes",
        "6 Wheel",
    )
}

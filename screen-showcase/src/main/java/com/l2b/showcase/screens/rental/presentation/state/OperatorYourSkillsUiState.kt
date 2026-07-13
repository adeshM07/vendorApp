package com.l2b.showcase.screens.rental.presentation.state

data class OperatorListedSkill(
    val id: String,
    val machine: String,
    val capacityLabel: String,
    val capacityValue: String,
    val experience: String,
    val dlNumber: String,
)

data class OperatorYourSkillsForm(
    val skills: List<OperatorListedSkill> = emptyList(),
    val revealedSkillId: String? = null,
)

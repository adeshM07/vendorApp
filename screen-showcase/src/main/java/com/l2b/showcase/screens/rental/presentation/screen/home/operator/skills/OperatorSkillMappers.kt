package com.l2b.showcase.screens.rental.presentation.screen.home.operator.skills

import com.l2b.showcase.screens.onboarding.domain.model.OperatorSkillEntry
import com.l2b.showcase.screens.rental.presentation.state.OperatorListedSkill

fun List<OperatorSkillEntry>.toListedSkills(): List<OperatorListedSkill> =
    mapIndexed { index, entry -> entry.toListedSkill(id = "skill-$index") }

fun OperatorSkillEntry.toListedSkill(id: String): OperatorListedSkill {
    val machineName = skillName.orEmpty()
    return OperatorListedSkill(
        id = id,
        machine = machineName,
        capacityLabel = capacityLabelFor(machineName),
        capacityValue = capacity.orEmpty(),
        experience = experience.orEmpty(),
        dlNumber = if (hasDlFrontDocument && hasDlBackDocument) {
            "0420110145678"
        } else {
            "—"
        },
    )
}

private fun capacityLabelFor(machineName: String): String =
    if (machineName.contains("tipper", ignoreCase = true)) {
        "Wheel Type"
    } else {
        "Capacity"
    }

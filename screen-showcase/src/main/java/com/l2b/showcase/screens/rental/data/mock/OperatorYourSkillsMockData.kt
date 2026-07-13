package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.onboarding.domain.model.OperatorSkillEntry
import com.l2b.showcase.screens.rental.presentation.screen.home.operator.skills.toListedSkill
import com.l2b.showcase.screens.rental.presentation.state.OperatorListedSkill

object OperatorYourSkillsMockData {
    fun sessionSkills(): List<OperatorSkillEntry> = listOf(
        OperatorSkillEntry(
            skillName = "Excavator",
            capacity = "20 Tonnes",
            experience = "1 - 3 years",
            hasDlFrontDocument = true,
            hasDlBackDocument = true,
        ),
        OperatorSkillEntry(
            skillName = "Excavator",
            capacity = "40 Tonnes",
            experience = "1 - 3 years",
            hasDlFrontDocument = true,
            hasDlBackDocument = true,
        ),
        OperatorSkillEntry(
            skillName = "Tipper",
            capacity = "6 Wheel",
            experience = "1 - 3 years",
            hasDlFrontDocument = true,
            hasDlBackDocument = true,
        ),
    )

    fun listedSkills(): List<OperatorListedSkill> =
        sessionSkills().mapIndexed { index, entry ->
            entry.toListedSkill(id = "skill-$index")
        }
}

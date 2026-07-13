package com.l2b.showcase.screens.rental.domain.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.vector.ImageVector

enum class TeamMachinePriority(val label: String) {
    Primary("Primary Machine"),
    Secondary("Secondary Machine"),
    Tertiary("Tertiary Machine"),
}

data class TeamMemberMachineAssignment(
    val name: String,
    val capacity: String,
    val priority: TeamMachinePriority? = null,
)

data class TeamMember(
    val id: String,
    val name: String,
    val phone: String,
    val completedOrderCount: Int,
    @param:DrawableRes val photoRes: Int,
    val machines: List<TeamMemberMachineAssignment> = emptyList(),
)

data class InviteTeamStep(
    val title: String,
    val icon: ImageVector,
)

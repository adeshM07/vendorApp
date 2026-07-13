package com.l2b.vendor.feature.rental.presentation.state

import com.l2b.vendor.feature.rental.domain.model.TeamMemberStatus

enum class TeamMemberAction(val label: String) {
    TemporarilyDisable("Temporarily Disable"),
    Resume("Resume"),
    Suspend("Suspend Member"),
    RemoveFromTeam("Remove From Team"),
}

fun teamMemberActionsFor(status: TeamMemberStatus): List<TeamMemberAction> = when (status) {
    TeamMemberStatus.Active -> listOf(
        TeamMemberAction.TemporarilyDisable,
        TeamMemberAction.Suspend,
        TeamMemberAction.RemoveFromTeam,
    )
    TeamMemberStatus.TemporarilyDisabled,
    TeamMemberStatus.Suspended -> listOf(
        TeamMemberAction.Resume,
        TeamMemberAction.Suspend,
        TeamMemberAction.RemoveFromTeam,
    )
}

fun defaultTeamMemberActionFor(status: TeamMemberStatus): TeamMemberAction =
    teamMemberActionsFor(status).first()

val TEAM_MEMBER_DISABLE_REASONS = listOf(
    "On Leave",
    "Vacation",
    "Not Available",
    "Personal Reason",
    "Other",
)

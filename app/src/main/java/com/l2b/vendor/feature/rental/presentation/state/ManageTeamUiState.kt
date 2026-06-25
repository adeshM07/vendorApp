package com.l2b.vendor.feature.rental.presentation.state

import com.l2b.vendor.feature.rental.domain.model.InviteTeamStep
import com.l2b.vendor.feature.rental.domain.model.TeamMember

data class ManageTeamUiState(
    val inviteCode: String = "",
    val inviteSteps: List<InviteTeamStep> = emptyList(),
    val teamMembers: List<TeamMember> = emptyList(),
    val copiedMessage: String? = null,
    val selectMachineSheet: SelectTeamMachineSheetState? = null,
    val revealedActionMemberId: String? = null,
    val removeMemberConfirmationMemberId: String? = null,
) {
    val isEmpty: Boolean
        get() = teamMembers.isEmpty()
}

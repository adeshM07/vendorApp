package com.l2b.vendor.feature.rental.presentation.state

import com.l2b.vendor.feature.rental.domain.model.TeamMemberBankDetails
import com.l2b.vendor.feature.rental.domain.model.TeamMemberKycDetails
import com.l2b.vendor.feature.rental.domain.model.TeamMemberSkillAssignment

data class TeamMemberDetailUiState(
    val displayName: String = "",
    val phone: String = "",
    val kyc: TeamMemberKycDetails? = null,
    val bank: TeamMemberBankDetails? = null,
    val skillAssignments: List<TeamMemberSkillAssignment> = emptyList(),
    val isLoading: Boolean = true,
    val notFound: Boolean = false,
)

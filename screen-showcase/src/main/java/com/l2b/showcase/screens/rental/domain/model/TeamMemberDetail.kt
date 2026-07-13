package com.l2b.showcase.screens.rental.domain.model

data class TeamMemberKycDetails(
    val aadhaarDocumentType: String,
    val maskedAadhaarNumber: String,
    val panDocumentType: String,
    val maskedPanNumber: String,
)

data class TeamMemberBankDetails(
    val bankName: String,
    val maskedAccountNumber: String,
    val branchAddress: String,
    val maskedMobileLinkedToBank: String,
    val upiId: String,
)

data class TeamMemberSkillAssignment(
    val contactId: String,
    val machineType: String,
    val priority: TeamMachinePriority?,
    val capacity: String,
    val experience: String,
    val dlNumber: String,
)

data class TeamMemberDetail(
    val id: String,
    val displayName: String,
    val phone: String,
    val kyc: TeamMemberKycDetails,
    val bank: TeamMemberBankDetails,
    val skillAssignments: List<TeamMemberSkillAssignment>,
)

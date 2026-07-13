package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.domain.model.TeamMachinePriority
import com.l2b.showcase.screens.rental.domain.model.TeamMemberBankDetails
import com.l2b.showcase.screens.rental.domain.model.TeamMemberDetail
import com.l2b.showcase.screens.rental.domain.model.TeamMemberKycDetails
import com.l2b.showcase.screens.rental.domain.model.TeamMemberSkillAssignment

object TeamMemberDetailMockData {

    fun detailFor(memberId: String): TeamMemberDetail? = when (memberId) {
        "tm-1" -> samadhanDetail()
        "tm-2" -> adeshDetail()
        "tm-3" -> shrutiDetail()
        else -> null
    }

    private fun samadhanDetail() = TeamMemberDetail(
        id = "tm-1",
        displayName = "Samadhan",
        phone = "0900909222",
        kyc = TeamMemberKycDetails(
            aadhaarDocumentType = "Aadhar card",
            maskedAadhaarNumber = "********GP38",
            panDocumentType = "Company PAN card",
            maskedPanNumber = "********GP38",
        ),
        bank = TeamMemberBankDetails(
            bankName = "ICICI",
            maskedAccountNumber = "*********9294",
            branchAddress = "Bel road, Sanjay Nagar",
            maskedMobileLinkedToBank = "********09",
            upiId = "Samadhan@okicici",
        ),
        skillAssignments = listOf(
            TeamMemberSkillAssignment(
                contactId = "9898998900",
                machineType = "Excavator",
                priority = TeamMachinePriority.Primary,
                capacity = "10 Tones",
                experience = "2 year",
                dlNumber = "0420110145678",
            ),
            TeamMemberSkillAssignment(
                contactId = "9898998900",
                machineType = "Excavator",
                priority = TeamMachinePriority.Secondary,
                capacity = "20 Tones",
                experience = "2 year",
                dlNumber = "0420110145678",
            ),
            TeamMemberSkillAssignment(
                contactId = "9898998900",
                machineType = "Excavator",
                priority = TeamMachinePriority.Tertiary,
                capacity = "40 Tones",
                experience = "2 year",
                dlNumber = "0420110145678",
            ),
        ),
    )

    private fun adeshDetail() = TeamMemberDetail(
        id = "tm-2",
        displayName = "Adesh",
        phone = "9876543210",
        kyc = TeamMemberKycDetails(
            aadhaarDocumentType = "Aadhar card",
            maskedAadhaarNumber = "********AD38",
            panDocumentType = "Company PAN card",
            maskedPanNumber = "********AD38",
        ),
        bank = TeamMemberBankDetails(
            bankName = "HDFC",
            maskedAccountNumber = "*********1234",
            branchAddress = "MG Road, Bengaluru",
            maskedMobileLinkedToBank = "********10",
            upiId = "Adesh@okhdfc",
        ),
        skillAssignments = emptyList(),
    )

    private fun shrutiDetail() = TeamMemberDetail(
        id = "tm-3",
        displayName = "Shruti",
        phone = "9123456789",
        kyc = TeamMemberKycDetails(
            aadhaarDocumentType = "Aadhar card",
            maskedAadhaarNumber = "********SH38",
            panDocumentType = "Company PAN card",
            maskedPanNumber = "********SH38",
        ),
        bank = TeamMemberBankDetails(
            bankName = "SBI",
            maskedAccountNumber = "*********5678",
            branchAddress = "Koramangala, Bengaluru",
            maskedMobileLinkedToBank = "********11",
            upiId = "Shruti@oksbi",
        ),
        skillAssignments = listOf(
            TeamMemberSkillAssignment(
                contactId = "9123456789",
                machineType = "Excavator",
                priority = TeamMachinePriority.Primary,
                capacity = "20 Tones",
                experience = "3 year",
                dlNumber = "0420110145999",
            ),
            TeamMemberSkillAssignment(
                contactId = "9123456789",
                machineType = "Tipper",
                priority = TeamMachinePriority.Secondary,
                capacity = "16 Tones",
                experience = "3 year",
                dlNumber = "0420110145999",
            ),
        ),
    )
}

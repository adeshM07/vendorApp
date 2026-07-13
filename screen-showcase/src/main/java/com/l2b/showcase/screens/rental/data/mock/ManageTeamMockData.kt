package com.l2b.showcase.screens.rental.data.mock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Send
import com.l2b.showcase.R
import com.l2b.showcase.screens.rental.domain.model.InviteTeamStep
import com.l2b.showcase.screens.rental.domain.model.TeamMachinePriority
import com.l2b.showcase.screens.rental.domain.model.TeamMember
import com.l2b.showcase.screens.rental.domain.model.TeamMemberMachineAssignment

object ManageTeamMockData {
    const val INVITE_CODE = "L2B-74829"

    fun inviteSteps(): List<InviteTeamStep> = listOf(
        InviteTeamStep(
            title = "Share your team invite code.",
            icon = Icons.Outlined.Send,
        ),
        InviteTeamStep(
            title = "They'll use this code to pair your profile.",
            icon = Icons.Outlined.Link,
        ),
        InviteTeamStep(
            title = "Then you both can use L2B as a team.",
            icon = Icons.Outlined.PersonAdd,
        ),
    )

    /** Populated roster matching design — return `teamMembersPopulated()` to preview roster state. */
    fun teamMembers(): List<TeamMember> = emptyList()

    fun teamMembersPopulated(): List<TeamMember> = listOf(
        TeamMember(
            id = "tm-1",
            name = "Samadhan K",
            phone = "+91 9898989898",
            completedOrderCount = 10,
            photoRes = R.drawable.ic_vendor_profile_photo,
            machines = listOf(
                TeamMemberMachineAssignment(
                    name = "Bulldozer",
                    capacity = "10 tone",
                    priority = TeamMachinePriority.Primary,
                ),
                TeamMemberMachineAssignment(
                    name = "Bulldozer",
                    capacity = "30 tone",
                    priority = TeamMachinePriority.Secondary,
                ),
                TeamMemberMachineAssignment(
                    name = "Bulldozer",
                    capacity = "45 tone",
                    priority = TeamMachinePriority.Tertiary,
                ),
                TeamMemberMachineAssignment(
                    name = "Low Bed Trailers",
                    capacity = "20 Ft",
                ),
                TeamMemberMachineAssignment(
                    name = "Mobile Crane",
                    capacity = "Up to 12 Tones",
                ),
            ),
        ),
        TeamMember(
            id = "tm-2",
            name = "Adesh klk",
            phone = "+91 9876543210",
            completedOrderCount = 6,
            photoRes = R.drawable.ic_vendor_profile_photo,
            machines = emptyList(),
        ),
        TeamMember(
            id = "tm-3",
            name = "Shruti Sheel",
            phone = "+91 9123456789",
            completedOrderCount = 14,
            photoRes = R.drawable.ic_vendor_profile_photo,
            machines = listOf(
                TeamMemberMachineAssignment(
                    name = "Excavator",
                    capacity = "20 Tones",
                    priority = TeamMachinePriority.Primary,
                ),
                TeamMemberMachineAssignment(
                    name = "Tipper",
                    capacity = "16 Tones",
                    priority = TeamMachinePriority.Secondary,
                ),
            ),
        ),
    )
}
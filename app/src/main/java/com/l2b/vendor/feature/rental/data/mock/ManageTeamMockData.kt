package com.l2b.vendor.feature.rental.data.mock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Send
import com.l2b.vendor.app.R
import com.l2b.vendor.feature.rental.domain.model.InviteTeamStep
import com.l2b.vendor.feature.rental.domain.model.TeamMachinePriority
import com.l2b.vendor.feature.rental.domain.model.TeamMember
import com.l2b.vendor.feature.rental.domain.model.TeamMemberMachineAssignment
import com.l2b.vendor.feature.rental.domain.model.TeamMemberStatus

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
            status = TeamMemberStatus.TemporarilyDisabled,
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
            name = "Samadhan K",
            phone = "+91 9898989898",
            completedOrderCount = 6,
            photoRes = R.drawable.ic_vendor_profile_photo,
            status = TeamMemberStatus.Active,
            machines = listOf(
                TeamMemberMachineAssignment(
                    name = "Excavator",
                    capacity = "15-45 tons",
                    priority = TeamMachinePriority.Primary,
                ),
                TeamMemberMachineAssignment(
                    name = "Tipper",
                    capacity = "6 wheel",
                    priority = TeamMachinePriority.Secondary,
                ),
                TeamMemberMachineAssignment(
                    name = "Truck",
                    capacity = "6-10 ft",
                    priority = TeamMachinePriority.Tertiary,
                ),
            ),
        ),
        TeamMember(
            id = "tm-3",
            name = "Samadhan K",
            phone = "+91 9898989898",
            completedOrderCount = 14,
            photoRes = R.drawable.ic_vendor_profile_photo,
            status = TeamMemberStatus.Suspended,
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
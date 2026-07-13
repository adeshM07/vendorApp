package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.ManageTeamMockData
import com.l2b.vendor.feature.rental.data.mock.SelectTeamMachineMockData
import com.l2b.vendor.feature.rental.domain.model.TeamMachinePriority
import com.l2b.vendor.feature.rental.domain.model.TeamMemberMachineAssignment
import com.l2b.vendor.feature.rental.domain.model.TeamMemberStatus
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineCard
import com.l2b.vendor.feature.rental.presentation.state.ManageTeamUiState
import com.l2b.vendor.feature.rental.presentation.state.SelectTeamMachineSheetState
import com.l2b.vendor.feature.rental.presentation.state.TeamMemberAction
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

@HiltViewModel
class ManageTeamViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockManageTeamState())
    val uiState: StateFlow<ManageTeamUiState> = _uiState.asStateFlow()

    val shareMessage: String
        get() = "Join my L2B vendor team! Use invite code: ${_uiState.value.inviteCode}"

    fun onInviteCodeCopied() {
        _uiState.update { it.copy(copiedMessage = "Invite code copied") }
    }

    fun onCopiedMessageShown() {
        _uiState.update { it.copy(copiedMessage = null) }
    }

    fun onAssignMachineClick(memberId: String) {
        openSelectMachineSheet(memberId, preselectedIds = emptyList())
    }

    fun onChangeAssignmentClick(memberId: String) {
        val member = _uiState.value.teamMembers.find { it.id == memberId } ?: return
        val fleetMachines = SelectTeamMachineMockData.fleetMachines()
        val preselectedIds = member.machines.mapNotNull { assignment ->
            fleetMachines.find { it.machineType.startsWith(assignment.name, ignoreCase = true) }?.id
        }.take(3)
        openSelectMachineSheet(memberId, preselectedIds = preselectedIds)
    }

    fun onSelectMachineSheetDismiss() {
        _uiState.update { it.copy(selectMachineSheet = null) }
    }

    fun onSelectMachineToggle(machineId: String) {
        _uiState.update { state ->
            val sheet = state.selectMachineSheet ?: return@update state
            val updatedSelection = sheet.selectedMachineIdsInOrder.toMutableList()
            val existingIndex = updatedSelection.indexOf(machineId)
            if (existingIndex >= 0) {
                updatedSelection.removeAt(existingIndex)
            } else if (updatedSelection.size < MAX_MACHINE_ASSIGNMENTS) {
                updatedSelection.add(machineId)
            }
            state.copy(
                selectMachineSheet = sheet.copy(selectedMachineIdsInOrder = updatedSelection),
            )
        }
    }

    fun onSelectMachineConfirm() {
        _uiState.update { state ->
            val sheet = state.selectMachineSheet ?: return@update state
            if (!sheet.isSelectEnabled) return@update state

            val assignments = sheet.selectedMachineIdsInOrder.mapIndexed { index, machineId ->
                val machine = sheet.machines.find { it.id == machineId } ?: return@update state
                TeamMemberMachineAssignment(
                    name = machine.machineType,
                    capacity = capacityLabelFor(machine),
                    priority = priorityForIndex(index),
                )
            }

            state.copy(
                teamMembers = state.teamMembers.map { member ->
                    if (member.id == sheet.memberId) {
                        member.copy(machines = assignments)
                    } else {
                        member
                    }
                },
                selectMachineSheet = null,
            )
        }
    }

    fun onMemberActionsSheetDismiss() {
        _uiState.update { it.copy(memberActionsSheetMemberId = null) }
    }

    fun onTeamMemberCardClick(memberId: String) {
        _uiState.update { it.copy(memberActionsSheetMemberId = memberId) }
    }

    fun onMemberActionContinue(
        memberId: String,
        action: TeamMemberAction,
        disableReason: String?,
    ) {
        when (action) {
            TeamMemberAction.TemporarilyDisable -> {
                if (disableReason.isNullOrBlank()) return
                _uiState.update {
                    it.copy(
                        memberActionsSheetMemberId = null,
                        disableMemberConfirmationMemberId = memberId,
                        pendingDisableReason = disableReason,
                    )
                }
            }
            TeamMemberAction.Resume -> {
                updateMemberStatus(memberId, TeamMemberStatus.Active)
                onMemberActionsSheetDismiss()
            }
            TeamMemberAction.Suspend -> {
                updateMemberStatus(memberId, TeamMemberStatus.Suspended)
                onMemberActionsSheetDismiss()
            }
            TeamMemberAction.RemoveFromTeam -> {
                _uiState.update {
                    it.copy(
                        memberActionsSheetMemberId = null,
                        removeMemberConfirmationMemberId = memberId,
                    )
                }
            }
        }
    }

    fun onDismissDisableMemberConfirmation() {
        _uiState.update {
            it.copy(
                disableMemberConfirmationMemberId = null,
                pendingDisableReason = null,
            )
        }
    }

    fun onConfirmDisableMember() {
        val memberId = _uiState.value.disableMemberConfirmationMemberId ?: return
        updateMemberStatus(memberId, TeamMemberStatus.TemporarilyDisabled)
        _uiState.update {
            it.copy(
                disableMemberConfirmationMemberId = null,
                pendingDisableReason = null,
            )
        }
    }

    fun onRemoveMemberConfirmationRequested(memberId: String) {
        _uiState.update {
            it.copy(removeMemberConfirmationMemberId = memberId)
        }
    }

    fun onDismissRemoveMemberConfirmation() {
        _uiState.update { it.copy(removeMemberConfirmationMemberId = null) }
    }

    fun onConfirmRemoveMember() {
        val memberId = _uiState.value.removeMemberConfirmationMemberId ?: return
        _uiState.update { state ->
            state.copy(
                teamMembers = state.teamMembers.filterNot { it.id == memberId },
                removeMemberConfirmationMemberId = null,
                memberActionsSheetMemberId = null,
            )
        }
    }

    private fun updateMemberStatus(memberId: String, status: TeamMemberStatus) {
        _uiState.update { state ->
            state.copy(
                teamMembers = state.teamMembers.map { member ->
                    if (member.id == memberId) member.copy(status = status) else member
                },
            )
        }
    }

    private fun openSelectMachineSheet(memberId: String, preselectedIds: List<String>) {
        _uiState.update {
            it.copy(
                selectMachineSheet = SelectTeamMachineSheetState(
                    memberId = memberId,
                    machines = SelectTeamMachineMockData.fleetMachines(),
                    selectedMachineIdsInOrder = preselectedIds,
                ),
            )
        }
    }

    private fun capacityLabelFor(machine: FleetMachineCard): String {
        return machine.detailRows.firstNotNullOfOrNull { row ->
            row.value?.takeIf {
                row.label.contains("Capacity", ignoreCase = true) ||
                    row.label.contains("Body", ignoreCase = true) ||
                    row.label.contains("Wheel", ignoreCase = true)
            }
        }.orEmpty()
    }

    private fun priorityForIndex(index: Int): TeamMachinePriority? = when (index) {
        0 -> TeamMachinePriority.Primary
        1 -> TeamMachinePriority.Secondary
        2 -> TeamMachinePriority.Tertiary
        else -> null
    }

    private fun mockManageTeamState() = ManageTeamUiState(
        inviteCode = ManageTeamMockData.INVITE_CODE,
        inviteSteps = ManageTeamMockData.inviteSteps(),
        teamMembers = ManageTeamMockData.teamMembersPopulated(),
    )

    private companion object {
        const val MAX_MACHINE_ASSIGNMENTS = 3
    }
}

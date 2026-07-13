package com.l2b.vendor.feature.rental.presentation.screen.team



import androidx.annotation.DrawableRes

import androidx.compose.foundation.Image

import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Arrangement

import androidx.compose.foundation.layout.Box

import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.PaddingValues

import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.fillMaxWidth

import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.size

import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.foundation.lazy.items

import androidx.compose.foundation.shape.CircleShape

import androidx.compose.material3.HorizontalDivider

import androidx.compose.material3.SnackbarHostState

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue

import androidx.compose.runtime.remember

import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier

import androidx.compose.ui.draw.clip

import androidx.compose.ui.layout.ContentScale

import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.SpanStyle

import androidx.compose.ui.text.buildAnnotatedString

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.text.style.TextAlign

import androidx.compose.ui.text.withStyle

import androidx.compose.ui.tooling.preview.Preview

import androidx.compose.ui.unit.dp

import androidx.compose.ui.unit.sp

import androidx.hilt.navigation.compose.hiltViewModel

import androidx.lifecycle.compose.collectAsStateWithLifecycle

import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard

import com.l2b.vendor.core.designsystem.theme.AppTheme

import com.l2b.vendor.core.designsystem.theme.L2BColors

import com.l2b.vendor.core.designsystem.theme.L2BDimens

import com.l2b.vendor.core.designsystem.theme.L2BTheme

import com.l2b.vendor.core.ui.scaffold.L2BScreenScaffold

import com.l2b.vendor.core.ui.sheet.SelectMachineForOperatorBottomSheet

import com.l2b.vendor.feature.rental.data.mock.ManageTeamMockData

import com.l2b.vendor.feature.rental.domain.model.TeamMember

import com.l2b.vendor.feature.rental.domain.model.TeamMemberMachineAssignment

import com.l2b.vendor.feature.rental.presentation.state.ManageTeamUiState

import com.l2b.vendor.feature.rental.presentation.state.TeamMemberAction

import com.l2b.vendor.feature.rental.presentation.viewmodel.ManageTeamViewModel



private object ManageTeamLayout {

    val screenPadding = 16.dp

    val cardGap = 12.dp

    val profilePhotoSize = 48.dp

}



@Composable

fun ManageTeamScreen(

    onBackClick: () -> Unit,

    onAddMemberClick: () -> Unit = {},

    modifier: Modifier = Modifier,

    viewModel: ManageTeamViewModel = hiltViewModel(),

) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()



    if (uiState.isEmpty) {

        InviteTeamMemberScreen(

            onBackClick = onBackClick,

            viewModel = viewModel,

            modifier = modifier,

        )

    } else {

        ManageTeamRosterContent(

            uiState = uiState,

            onBackClick = onBackClick,

            onAddMemberClick = onAddMemberClick,

            onTeamMemberCardClick = viewModel::onTeamMemberCardClick,

            onAssignMachineClick = viewModel::onAssignMachineClick,

            onChangeAssignmentClick = viewModel::onChangeAssignmentClick,

            onSelectMachineSheetDismiss = viewModel::onSelectMachineSheetDismiss,

            onSelectMachineToggle = viewModel::onSelectMachineToggle,

            onSelectMachineConfirm = viewModel::onSelectMachineConfirm,

            onMemberActionsSheetDismiss = viewModel::onMemberActionsSheetDismiss,

            onMemberActionContinue = viewModel::onMemberActionContinue,

            onDismissDisableMemberConfirmation = viewModel::onDismissDisableMemberConfirmation,

            onConfirmDisableMember = viewModel::onConfirmDisableMember,

            onDismissRemoveMemberConfirmation = viewModel::onDismissRemoveMemberConfirmation,

            onConfirmRemoveMember = viewModel::onConfirmRemoveMember,

            modifier = modifier,

        )

    }

}



@Composable

private fun ManageTeamRosterContent(

    uiState: ManageTeamUiState,

    onBackClick: () -> Unit,

    onAddMemberClick: () -> Unit,

    onTeamMemberCardClick: (String) -> Unit,

    onAssignMachineClick: (String) -> Unit,

    onChangeAssignmentClick: (String) -> Unit,

    onSelectMachineSheetDismiss: () -> Unit,

    onSelectMachineToggle: (String) -> Unit,

    onSelectMachineConfirm: () -> Unit,

    onMemberActionsSheetDismiss: () -> Unit,

    onMemberActionContinue: (String, TeamMemberAction, String?) -> Unit,

    onDismissDisableMemberConfirmation: () -> Unit,

    onConfirmDisableMember: () -> Unit,

    onDismissRemoveMemberConfirmation: () -> Unit,

    onConfirmRemoveMember: () -> Unit,

    modifier: Modifier = Modifier,

) {

    val actionsSheetMember = uiState.memberActionsSheetMemberId?.let { memberId ->

        uiState.teamMembers.find { it.id == memberId }

    }



    Box(modifier = modifier.fillMaxSize()) {

        L2BScreenScaffold(

            title = "Manage team",

            onBackClick = onBackClick,

            outlinedActionText = "Add Member",

            onOutlinedActionClick = onAddMemberClick,

            modifier = Modifier.fillMaxSize(),

        ) { innerPadding ->

            LazyColumn(

                modifier = Modifier

                    .fillMaxSize()

                    .padding(innerPadding),

                contentPadding = PaddingValues(

                    start = ManageTeamLayout.screenPadding,

                    end = ManageTeamLayout.screenPadding,

                    top = L2BDimens.spacingMd,

                    bottom = L2BDimens.spacingXl,

                ),

                verticalArrangement = Arrangement.spacedBy(ManageTeamLayout.cardGap),

            ) {

                item {

                    Text(

                        text = "Your team member",

                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),

                        color = L2BColors.Neutral1,

                        modifier = Modifier.padding(bottom = L2BDimens.spacingXs),

                    )

                }

                items(uiState.teamMembers, key = { it.id }) { member ->

                    TeamMemberCardItem(

                        member = member,

                        onCardClick = { onTeamMemberCardClick(member.id) },

                        onAssignActionClick = {

                            if (member.machines.isEmpty()) {

                                onAssignMachineClick(member.id)

                            } else {

                                onChangeAssignmentClick(member.id)

                            }

                        },

                    )

                }

            }

        }

        SelectMachineForOperatorBottomSheet(

            visible = uiState.selectMachineSheet != null,

            sheetState = uiState.selectMachineSheet,

            onDismiss = onSelectMachineSheetDismiss,

            onMachineToggle = onSelectMachineToggle,

            onSelectClick = onSelectMachineConfirm,

        )

        TeamMemberActionsBottomSheet(

            visible = actionsSheetMember != null,

            member = actionsSheetMember,

            onDismiss = onMemberActionsSheetDismiss,

            onContinue = { action, disableReason ->

                actionsSheetMember?.let { member ->

                    onMemberActionContinue(member.id, action, disableReason)

                }

            },

        )

        if (uiState.disableMemberConfirmationMemberId != null) {

            DisableTeamMemberConfirmationDialog(

                onDismiss = onDismissDisableMemberConfirmation,

                onDisableClick = onConfirmDisableMember,

            )

        }

        if (uiState.removeMemberConfirmationMemberId != null) {

            RemoveTeamMemberConfirmationDialog(

                onDismiss = onDismissRemoveMemberConfirmation,

                onRemoveClick = onConfirmRemoveMember,

            )

        }

    }

}



@Composable

private fun TeamMemberCardItem(

    member: TeamMember,

    onCardClick: () -> Unit,

    onAssignActionClick: () -> Unit,

    modifier: Modifier = Modifier,

) {

    L2BElevatedListCard(

        modifier = modifier,

        onClick = onCardClick,

    ) {

        TeamMemberCardContent(

            member = member,

            onAssignActionClick = onAssignActionClick,

        )

    }

}



@Composable
private fun TeamMemberCardContent(

    member: TeamMember,

    onAssignActionClick: () -> Unit,

    modifier: Modifier = Modifier,

) {

    Column(modifier = modifier.fillMaxWidth()) {

        Row(

            modifier = Modifier.fillMaxWidth(),

            verticalAlignment = Alignment.Top,

        ) {

            TeamMemberPhoto(photoRes = member.photoRes)

            Column(

                modifier = Modifier

                    .weight(1f)

                    .padding(start = L2BDimens.spacingMd),

            ) {

                Text(

                    text = member.name,

                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),

                    color = L2BColors.Neutral1,

                )

                TeamMemberStatusBadge(
                    status = member.status,
                    modifier = Modifier.padding(top = L2BDimens.spacingXs),
                )

            }

            Column(

                horizontalAlignment = Alignment.End,

            ) {

                Text(

                    text = member.phone,

                    style = L2BTheme.typography.subTitle,

                    color = L2BColors.Neutral2,

                    textAlign = TextAlign.End,

                )

                Text(

                    text = if (member.machines.isEmpty()) "Assign machine" else "Change",

                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),

                    color = L2BColors.Success1,

                    textAlign = TextAlign.End,

                    modifier = Modifier.clickable(onClick = onAssignActionClick),

                )

            }

        }



        if (member.machines.isNotEmpty()) {

            HorizontalDivider(

                modifier = Modifier.padding(vertical = L2BDimens.spacingMd),

                thickness = L2BDimens.inputFieldBorder,

                color = L2BColors.Neutral5,

            )

            TeamMemberMachineTable(machines = member.machines)

        }

    }

}



@Composable

private fun TeamMemberPhoto(

    @DrawableRes photoRes: Int,

    modifier: Modifier = Modifier,

) {

    Image(

        painter = painterResource(photoRes),

        contentDescription = null,

        modifier = modifier

            .size(ManageTeamLayout.profilePhotoSize)

            .clip(CircleShape),

        contentScale = ContentScale.Crop,

    )

}



@Composable

private fun TeamMemberMachineTable(

    machines: List<TeamMemberMachineAssignment>,

    modifier: Modifier = Modifier,

) {

    Column(modifier = modifier.fillMaxWidth()) {

        Row(modifier = Modifier.fillMaxWidth()) {

            Text(

                text = "Machine",

                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),

                color = L2BColors.Neutral2,

                modifier = Modifier.weight(1f),

            )

            Text(

                text = "Capacity",

                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),

                color = L2BColors.Neutral2,

                modifier = Modifier.weight(1f),

                textAlign = TextAlign.End,

            )

        }

        machines.forEach { machine ->

            Row(

                modifier = Modifier

                    .fillMaxWidth()

                    .padding(top = L2BDimens.spacingSm),

                verticalAlignment = Alignment.Top,

            ) {

                Text(

                    text = buildMachineNameLabel(machine),

                    style = L2BTheme.typography.subTitle,

                    color = if (machine.priority != null) L2BColors.Success1 else L2BColors.Neutral1,

                    modifier = Modifier.weight(1f),

                )

                Text(

                    text = machine.capacity,

                    style = L2BTheme.typography.subTitle,

                    color = L2BColors.Neutral1,

                    modifier = Modifier.weight(1f),

                    textAlign = TextAlign.End,

                )

            }

        }

    }

}



private fun buildMachineNameLabel(machine: TeamMemberMachineAssignment) = buildAnnotatedString {

    append(machine.name)

    machine.priority?.let { priority ->

        append(" ")

        withStyle(

            SpanStyle(

                color = L2BColors.Success1,

                fontWeight = FontWeight.Medium,

                fontSize = 10.sp,

            ),

        ) {

            append("(${priority.label})")

        }

    }

}



@Preview(showBackground = true)

@Composable

private fun ManageTeamRosterPreview() {

    AppTheme {

        ManageTeamRosterContent(

            uiState = ManageTeamUiState(

                inviteCode = ManageTeamMockData.INVITE_CODE,

                teamMembers = ManageTeamMockData.teamMembersPopulated(),

            ),

            onBackClick = {},

            onAddMemberClick = {},

            onTeamMemberCardClick = {},

            onAssignMachineClick = {},

            onChangeAssignmentClick = {},

            onSelectMachineSheetDismiss = {},

            onSelectMachineToggle = {},

            onSelectMachineConfirm = {},

            onMemberActionsSheetDismiss = {},

            onMemberActionContinue = { _, _, _ -> },

            onDismissDisableMemberConfirmation = {},

            onConfirmDisableMember = {},

            onDismissRemoveMemberConfirmation = {},

            onConfirmRemoveMember = {},

        )

    }

}



@Preview(showBackground = true)

@Composable

private fun ManageTeamEmptyPreview() {

    AppTheme {

        InviteTeamMemberContent(

            uiState = ManageTeamUiState(

                inviteCode = ManageTeamMockData.INVITE_CODE,

                inviteSteps = ManageTeamMockData.inviteSteps(),

            ),

            snackbarHostState = remember { SnackbarHostState() },

            onBackClick = {},

            onCopyCodeClick = {},

            onSendCodeClick = {},

        )

    }

}



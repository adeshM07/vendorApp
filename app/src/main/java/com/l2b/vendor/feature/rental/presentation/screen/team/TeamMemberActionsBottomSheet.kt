package com.l2b.vendor.feature.rental.presentation.screen.team

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.control.L2BRadio
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.data.mock.ManageTeamMockData
import com.l2b.vendor.feature.rental.domain.model.TeamMember
import com.l2b.vendor.feature.rental.presentation.state.TEAM_MEMBER_DISABLE_REASONS
import com.l2b.vendor.feature.rental.presentation.state.TeamMemberAction
import com.l2b.vendor.feature.rental.presentation.state.defaultTeamMemberActionFor
import com.l2b.vendor.feature.rental.presentation.state.teamMemberActionsFor

private object TeamMemberActionsSheetLayout {
    val avatarSize = 48.dp
    val optionRadius = 12.dp
    val optionGap = 10.dp
}

@Composable
fun TeamMemberActionsBottomSheet(
    visible: Boolean,
    member: TeamMember?,
    onDismiss: () -> Unit,
    onContinue: (TeamMemberAction, disableReason: String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BModalBottomSheet(
        visible = visible && member != null,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = false,
        showDragHandle = true,
        requestExpanded = member != null,
    ) {
        member?.let { teamMember ->
            TeamMemberActionsSheetContent(
                member = teamMember,
                onDismiss = onDismiss,
                onContinue = onContinue,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TeamMemberActionsSheetContent(
    member: TeamMember,
    onDismiss: () -> Unit,
    onContinue: (TeamMemberAction, disableReason: String?) -> Unit,
) {
    val availableActions = teamMemberActionsFor(member.status)
    var selectedAction by rememberSaveable(member.id, member.status) {
        mutableStateOf(defaultTeamMemberActionFor(member.status))
    }
    var selectedDisableReason by rememberSaveable(member.id) { mutableStateOf<String?>(null) }
    var disableReasonMenuExpanded by rememberSaveable(member.id) { mutableStateOf(false) }

    val continueEnabled = when (selectedAction) {
        TeamMemberAction.TemporarilyDisable -> selectedDisableReason != null
        else -> true
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(bottom = L2BDimens.spacingXl),
    ) {
        TeamMemberActionsSheetHeader(member = member)
        HorizontalDivider(
            modifier = Modifier.padding(vertical = L2BDimens.spacingMd),
            thickness = L2BDimens.inputFieldBorder,
            color = L2BColors.Neutral5,
        )
        Column(
            modifier = Modifier.padding(horizontal = L2BDimens.screenPadding),
        ) {
            Text(
                text = "What would you like to do?",
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
            Column(
                modifier = Modifier.padding(top = L2BDimens.spacingMd),
                verticalArrangement = Arrangement.spacedBy(TeamMemberActionsSheetLayout.optionGap),
            ) {
                availableActions.forEach { action ->
                    TeamMemberActionOptionRow(
                        label = action.label,
                        selected = selectedAction == action,
                        onSelect = { selectedAction = action },
                    )
                }
            }

            if (selectedAction == TeamMemberAction.TemporarilyDisable) {
                Text(
                    text = "Why are you disabling this member?",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral2,
                    modifier = Modifier.padding(top = L2BDimens.spacingLg),
                )
                ExposedDropdownMenuBox(
                    expanded = disableReasonMenuExpanded,
                    onExpandedChange = { disableReasonMenuExpanded = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = L2BDimens.spacingSm)
                        .zIndex(1f),
                ) {
                    val chevronRotation by animateFloatAsState(
                        targetValue = if (disableReasonMenuExpanded) 180f else 0f,
                        label = "disableReasonChevron",
                    )
                    Row(
                        modifier = Modifier
                            .menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true)
                            .fillMaxWidth()
                            .height(L2BDimens.inputFieldHeight)
                            .clip(L2BShapes.inputField)
                            .border(
                                width = L2BDimens.inputFieldBorder,
                                color = L2BColors.Neutral5,
                                shape = L2BShapes.inputField,
                            )
                            .background(L2BColors.White)
                            .padding(horizontal = L2BDimens.inputFieldPadding),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = selectedDisableReason ?: "Select a reason",
                            style = L2BTheme.typography.subTitle,
                            color = if (selectedDisableReason == null) {
                                L2BColors.Neutral4
                            } else {
                                L2BColors.Neutral1
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f),
                        )
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = null,
                            tint = L2BColors.Neutral3,
                            modifier = Modifier
                                .size(L2BDimens.iconSizeSmall)
                                .rotate(chevronRotation),
                        )
                    }
                    ExposedDropdownMenu(
                        expanded = disableReasonMenuExpanded,
                        onDismissRequest = { disableReasonMenuExpanded = false },
                        modifier = Modifier.offset(y = 4.dp),
                        containerColor = L2BColors.White,
                        tonalElevation = 0.dp,
                    ) {
                        TEAM_MEMBER_DISABLE_REASONS.forEach { reason ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = reason,
                                        style = L2BTheme.typography.subTitle,
                                        color = if (selectedDisableReason == reason) {
                                            L2BColors.Neutral1
                                        } else {
                                            L2BColors.Neutral3
                                        },
                                        fontWeight = if (selectedDisableReason == reason) {
                                            FontWeight.SemiBold
                                        } else {
                                            FontWeight.Normal
                                        },
                                    )
                                },
                                onClick = {
                                    selectedDisableReason = reason
                                    disableReasonMenuExpanded = false
                                },
                                contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = L2BDimens.spacingXl),
            ) {
                L2BOutlinedButton(
                    text = "Cancel",
                    onClick = onDismiss,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 6.dp),
                    contentColor = L2BColors.Primary2,
                    textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                )
                L2BPrimaryButton(
                    text = "Continue",
                    onClick = {
                        onContinue(
                            selectedAction,
                            selectedDisableReason.takeIf {
                                selectedAction == TeamMemberAction.TemporarilyDisable
                            },
                        )
                    },
                    enabled = continueEnabled,
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 6.dp),
                    fillWidth = false,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral1,
                )
            }
        }
    }
}

@Composable
private fun TeamMemberActionsSheetHeader(member: TeamMember) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = L2BDimens.screenPadding),
        verticalAlignment = Alignment.Top,
    ) {
        Image(
            painter = painterResource(member.photoRes),
            contentDescription = null,
            modifier = Modifier
                .size(TeamMemberActionsSheetLayout.avatarSize)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingMd),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = member.name,
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f, fill = false),
                )
                TeamMemberStatusBadge(
                    status = member.status,
                    modifier = Modifier.padding(start = L2BDimens.spacingSm),
                )
            }
            Text(
                text = member.phone,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(top = 2.dp),
            )
            primaryMachineLabel(member)?.let { machineLabel ->
                Text(
                    text = machineLabel,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Success1,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
    }
}

@Composable
private fun TeamMemberActionOptionRow(
    label: String,
    selected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(TeamMemberActionsSheetLayout.optionRadius)
    androidx.compose.material3.Surface(
        onClick = onSelect,
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = L2BColors.White,
        border = BorderStroke(
            width = L2BDimens.inputFieldBorder,
            color = if (selected) L2BColors.Primary2 else L2BColors.Neutral5,
        ),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = L2BDimens.spacingSm, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            L2BRadio(
                selected = selected,
                onClick = onSelect,
            )
            Text(
                text = label,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral1,
                modifier = Modifier.padding(start = L2BDimens.spacingXs),
            )
        }
    }
}

private fun primaryMachineLabel(member: TeamMember): String? {
    val primary = member.machines.firstOrNull { it.priority != null } ?: return null
    return buildString {
        append(primary.name)
        primary.priority?.let { priority ->
            append(" (${priority.label})")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TeamMemberActionsBottomSheetPreview() {
    AppTheme {
        TeamMemberActionsBottomSheet(
            visible = true,
            member = ManageTeamMockData.teamMembersPopulated().first(),
            onDismiss = {},
            onContinue = { _, _ -> },
        )
    }
}

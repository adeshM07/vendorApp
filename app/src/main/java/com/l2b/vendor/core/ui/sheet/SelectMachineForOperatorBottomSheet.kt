package com.l2b.vendor.core.ui.sheet

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.sheet.L2BBottomSheetHeader
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.feature.rental.data.mock.SelectTeamMachineMockData
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineCard
import com.l2b.vendor.feature.rental.presentation.state.SelectTeamMachineSheetState

private object SelectMachineForOperatorLayout {
    val selectionBadgeSize = 24.dp
    val selectionBadgeCorner = 6.dp
    val cardGap = 12.dp
    val machineTypeFontSize = 16.sp
}

@Composable
fun SelectMachineForOperatorBottomSheet(
    visible: Boolean,
    sheetState: SelectTeamMachineSheetState?,
    onDismiss: () -> Unit,
    onMachineToggle: (String) -> Unit,
    onSelectClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val state = sheetState ?: return

    L2BModalBottomSheet(
        visible = visible,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = false,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
        ) {
            L2BBottomSheetHeader(title = "Select machine for operator/driver")
            Column(
                modifier = Modifier.padding(horizontal = L2BDimens.screenPadding),
            ) {
                state.machines.forEach { machine ->
                    SelectTeamMachineCard(
                        machine = machine,
                        selectionOrder = state.selectionOrder(machine.id),
                        onToggle = { onMachineToggle(machine.id) },
                        modifier = Modifier.padding(bottom = SelectMachineForOperatorLayout.cardGap),
                    )
                }
                L2BPrimaryButton(
                    text = "Select",
                    onClick = onSelectClick,
                    enabled = state.isSelectEnabled,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral1,
                    modifier = Modifier.padding(
                        top = L2BDimens.spacingSm,
                        bottom = L2BDimens.spacingXl,
                    ),
                )
            }
        }
    }
}

@Composable
private fun SelectTeamMachineCard(
    machine: FleetMachineCard,
    selectionOrder: Int?,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(
        modifier = modifier,
        onClick = onToggle,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            MachineSelectionBadge(
                selectionOrder = selectionOrder,
                onClick = onToggle,
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = L2BDimens.spacingMd),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                ) {
                    Text(
                        text = machine.machineType,
                        style = L2BTheme.typography.title.copy(
                            fontSize = SelectMachineForOperatorLayout.machineTypeFontSize,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        color = L2BColors.Neutral1,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = machine.registrationId,
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        modifier = Modifier.padding(start = L2BDimens.spacingSm),
                    )
                }
                machine.detailRows.forEach { row ->
                    row.value?.let { value ->
                        L2BDetailRow(
                            label = row.label,
                            value = value,
                            modifier = Modifier.padding(top = L2BDimens.spacingSm),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MachineSelectionBadge(
    selectionOrder: Int?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(SelectMachineForOperatorLayout.selectionBadgeCorner)
    if (selectionOrder != null) {
        Box(
            modifier = modifier
                .size(SelectMachineForOperatorLayout.selectionBadgeSize)
                .clip(shape)
                .background(L2BColors.Success1, shape)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = selectionOrder.toString(),
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.White,
            )
        }
    } else {
        Box(
            modifier = modifier
                .size(SelectMachineForOperatorLayout.selectionBadgeSize)
                .clip(shape)
                .border(L2BDimens.inputFieldBorder, L2BColors.Neutral4, shape)
                .clickable(onClick = onClick),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun SelectMachineForOperatorBottomSheetPreview() {
    AppTheme {
        SelectMachineForOperatorBottomSheet(
            visible = true,
            sheetState = SelectTeamMachineSheetState(
                memberId = "tm-1",
                machines = SelectTeamMachineMockData.fleetMachines(),
                selectedMachineIdsInOrder = listOf(
                    "fleet-excavator-1",
                    "fleet-tipper-1",
                    "fleet-truck-1",
                ),
            ),
            onDismiss = {},
            onMachineToggle = {},
            onSelectClick = {},
        )
    }
}

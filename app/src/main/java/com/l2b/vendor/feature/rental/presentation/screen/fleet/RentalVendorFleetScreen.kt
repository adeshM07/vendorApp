package com.l2b.vendor.feature.rental.presentation.screen.fleet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.sheet.SelectDriverOperatorBottomSheet
import com.l2b.vendor.feature.rental.data.mock.FleetMockData
import com.l2b.vendor.feature.rental.presentation.state.FleetAssignmentAction
import com.l2b.vendor.feature.rental.presentation.state.FleetDetailRow
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineActionConfirmationVariant
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineCard
import com.l2b.vendor.feature.rental.presentation.state.FleetMachineStatus
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorFleetUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.RentalVendorFleetViewModel

private object FleetLayout {
    val screenPadding = 16.dp
    val rowSpacing = 10.dp
}

@Composable
fun RentalVendorFleetScreen(
    onBackClick: (() -> Unit)? = null,
    onAddMachineClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: RentalVendorFleetViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    RentalVendorFleetContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onAddMachineClick = onAddMachineClick,
        onAssignmentActionClick = viewModel::onAssignmentActionClick,
        onOperatorSheetDismiss = viewModel::onOperatorSheetDismiss,
        onOperatorSelected = viewModel::onOperatorSelected,
        onMachineActionsRevealed = viewModel::onMachineActionsRevealed,
        onMachineActionsHidden = viewModel::onMachineActionsHidden,
        onMachineActionConfirmationRequested = viewModel::onMachineActionConfirmationRequested,
        onDismissMachineActionConfirmation = viewModel::onDismissMachineActionConfirmation,
        onConfirmDisableFromDialog = viewModel::onConfirmDisableFromDialog,
        onConfirmResumeFromDialog = viewModel::onConfirmResumeFromDialog,
        onConfirmDeleteFromDialog = viewModel::onConfirmDeleteFromDialog,
        modifier = modifier,
    )
}

@Composable
private fun RentalVendorFleetContent(
    uiState: RentalVendorFleetUiState,
    onBackClick: (() -> Unit)?,
    onAddMachineClick: () -> Unit,
    onAssignmentActionClick: (machineId: String, rowLabel: String) -> Unit,
    onOperatorSheetDismiss: () -> Unit,
    onOperatorSelected: (String) -> Unit,
    onMachineActionsRevealed: (String) -> Unit,
    onMachineActionsHidden: () -> Unit,
    onMachineActionConfirmationRequested: (String) -> Unit,
    onDismissMachineActionConfirmation: () -> Unit,
    onConfirmDisableFromDialog: () -> Unit,
    onConfirmResumeFromDialog: () -> Unit,
    onConfirmDeleteFromDialog: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = L2BColors.White,
            topBar = {
                L2BTopBar(
                    title = uiState.title,
                    onBackClick = onBackClick,
                    outlinedActionText = "Add Machine",
                    onOutlinedActionClick = onAddMachineClick,
                    containerColor = L2BColors.White,
                    titleStyle = FleetTypography.screenTitle,
                    titleColor = L2BColors.Neutral1,
                    reserveLeadingSpaceWhenNoBack = onBackClick == null,
                )
            },
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(
                    start = FleetLayout.screenPadding,
                    end = FleetLayout.screenPadding,
                    top = L2BDimens.spacingMd,
                    bottom = L2BDimens.spacingXl,
                ),
                verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
            ) {
                items(uiState.machines, key = { it.id }) { machine ->
                    FleetMachineCardItem(
                        machine = machine,
                        isActionsRevealed = uiState.revealedActionMachineId == machine.id,
                        onRevealActions = { onMachineActionsRevealed(machine.id) },
                        onHideActions = onMachineActionsHidden,
                        onActionClick = { onMachineActionConfirmationRequested(machine.id) },
                        onAssignmentActionClick = { rowLabel ->
                            onAssignmentActionClick(machine.id, rowLabel)
                        },
                    )
                }
            }
        }
        SelectDriverOperatorBottomSheet(
            visible = uiState.operatorSelectionSheet != null,
            sheetState = uiState.operatorSelectionSheet,
            onDismiss = onOperatorSheetDismiss,
            onOperatorSelected = onOperatorSelected,
        )
        uiState.machineActionConfirmation?.let { confirmation ->
            FleetMachineActionConfirmationDialog(
                variant = confirmation.variant,
                onDismiss = onDismissMachineActionConfirmation,
                onSecondaryAction = when (confirmation.variant) {
                    FleetMachineActionConfirmationVariant.ActiveDeleteOrDisable -> onConfirmDisableFromDialog
                    FleetMachineActionConfirmationVariant.DisabledDeleteOrResume -> onConfirmResumeFromDialog
                },
                onDeleteAction = onConfirmDeleteFromDialog,
            )
        }
    }
}

@Composable
private fun FleetMachineCardItem(
    machine: FleetMachineCard,
    isActionsRevealed: Boolean,
    onRevealActions: () -> Unit,
    onHideActions: () -> Unit,
    onActionClick: () -> Unit,
    onAssignmentActionClick: (rowLabel: String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val isDisabled = machine.status == FleetMachineStatus.Disabled
    val titleColor = if (isDisabled) L2BColors.Neutral4 else L2BColors.Neutral1
    val bodyColor = if (isDisabled) L2BColors.Neutral4 else L2BColors.Neutral3

    FleetMachineSwipeableCard(
        revealed = isActionsRevealed,
        isDisabled = isDisabled,
        onRevealRequest = onRevealActions,
        onHideRequest = onHideActions,
        onActionClick = onActionClick,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(L2BDimens.cardPadding),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                Text(
                    text = machine.machineType,
                    style = FleetTypography.machineType,
                    color = titleColor,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = machine.registrationId,
                    style = FleetTypography.registrationId,
                    color = titleColor,
                    modifier = Modifier.padding(start = L2BDimens.spacingSm),
                )
            }
            machine.detailRows.forEach { row ->
                FleetDetailRowItem(
                    row = row,
                    textColor = bodyColor,
                    actionEnabled = !isDisabled,
                    onActionClick = { onAssignmentActionClick(row.label) },
                    modifier = Modifier.padding(top = FleetLayout.rowSpacing),
                )
            }
        }
    }
}

@Composable
private fun FleetDetailRowItem(
    row: FleetDetailRow,
    textColor: androidx.compose.ui.graphics.Color,
    actionEnabled: Boolean,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = row.label,
            style = L2BTheme.typography.subTitle,
            color = textColor,
            modifier = Modifier.weight(1f),
        )
        when {
            row.action == FleetAssignmentAction.Select && actionEnabled -> {
                Text(
                    text = "Select",
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Success1,
                    modifier = Modifier
                        .padding(start = L2BDimens.spacingMd)
                        .clickable(onClick = onActionClick),
                )
            }
            row.action == FleetAssignmentAction.Change && actionEnabled -> {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(L2BDimens.spacingXs),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = L2BDimens.spacingMd),
                ) {
                    Text(
                        text = "Change",
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Success1,
                        modifier = Modifier.clickable(onClick = onActionClick),
                    )
                    row.value?.let { value ->
                        Text(
                            text = value,
                            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                            color = L2BColors.Neutral1,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
            }
            else -> {
                row.value?.let { value ->
                    Text(
                        text = value,
                        style = L2BTheme.typography.subTitle,
                        color = textColor,
                        modifier = Modifier.padding(start = L2BDimens.spacingMd),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

private object FleetTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val machineType = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val registrationId = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
}

@Preview(showBackground = true)
@Composable
private fun RentalVendorFleetScreenPreview() {
    AppTheme {
        RentalVendorFleetContent(
            uiState = RentalVendorFleetUiState(
                machines = FleetMockData.companyFleetMachines(),
            ),
            onBackClick = {},
            onAddMachineClick = {},
            onAssignmentActionClick = { _, _ -> },
            onOperatorSheetDismiss = {},
            onOperatorSelected = {},
            onMachineActionsRevealed = {},
            onMachineActionsHidden = {},
            onMachineActionConfirmationRequested = {},
            onDismissMachineActionConfirmation = {},
            onConfirmDisableFromDialog = {},
            onConfirmResumeFromDialog = {},
            onConfirmDeleteFromDialog = {},
            modifier = Modifier.background(L2BColors.White),
        )
    }
}

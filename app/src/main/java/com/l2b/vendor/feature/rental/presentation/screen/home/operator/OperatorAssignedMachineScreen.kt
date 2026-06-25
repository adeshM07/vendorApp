package com.l2b.vendor.feature.rental.presentation.screen.home.operator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.details.L2BDetailRow
import com.l2b.vendor.feature.rental.data.mock.OperatorAssignedMachineMockData
import com.l2b.vendor.feature.rental.domain.model.OperatorAssignedMachine
import com.l2b.vendor.feature.rental.domain.model.TeamMachinePriority
import com.l2b.vendor.feature.rental.presentation.state.OperatorAssignedMachineUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.OperatorAssignedMachineViewModel

private val cardGap = 12.dp

/**
 * FR-DRV-016 — Assigned Machine list for Under Vendor operators.
 */
@Composable
fun OperatorAssignedMachineScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OperatorAssignedMachineViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OperatorAssignedMachineContent(
        uiState = uiState,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
private fun OperatorAssignedMachineContent(
    uiState: OperatorAssignedMachineUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Assigned Machine",
                onBackClick = onBackClick,
            )
        },
    ) { innerPadding ->
        if (uiState.machines.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "No machines assigned yet",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = L2BDimens.screenPadding),
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(
                    horizontal = L2BDimens.screenPadding,
                    vertical = L2BDimens.spacingMd,
                ),
                verticalArrangement = Arrangement.spacedBy(cardGap),
            ) {
                items(
                    items = uiState.machines,
                    key = { it.id },
                ) { machine ->
                    AssignedMachineCard(machine = machine)
                }
            }
        }
    }
}

@Composable
private fun AssignedMachineCard(
    machine: OperatorAssignedMachine,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = machine.contactId,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = buildAssignedMachineTitle(machine),
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f),
            )
        }
        L2BDetailRow(
            label = "Capacity",
            value = machine.capacity,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
        L2BDetailRow(
            label = "DL No",
            value = machine.dlNumber,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
    }
}

private fun buildAssignedMachineTitle(machine: OperatorAssignedMachine) = buildAnnotatedString {
    machine.priority?.let { priority ->
        withStyle(
            SpanStyle(
                color = L2BColors.Success1,
                fontWeight = FontWeight.Medium,
                fontSize = 10.sp,
            ),
        ) {
            append("(${priority.shortLabel}) ")
        }
    }
    append(machine.machineType)
}

private val TeamMachinePriority.shortLabel: String
    get() = when (this) {
        TeamMachinePriority.Primary -> "Primary"
        TeamMachinePriority.Secondary -> "Secondary"
        TeamMachinePriority.Tertiary -> "Tertiary"
    }

@Preview(showBackground = true)
@Composable
private fun OperatorAssignedMachineScreenPreview() {
    AppTheme {
        OperatorAssignedMachineContent(
            uiState = OperatorAssignedMachineUiState(
                machines = OperatorAssignedMachineMockData.assignedMachines(),
                isLoading = false,
            ),
            onBackClick = {},
        )
    }
}

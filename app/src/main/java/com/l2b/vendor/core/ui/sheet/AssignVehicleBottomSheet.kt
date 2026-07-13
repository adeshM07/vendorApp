package com.l2b.vendor.core.ui.sheet

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.control.L2BRadio
import com.l2b.vendor.core.designsystem.components.sheet.L2BBottomSheetHeader
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.data.mock.AssignVehicleMockData
import com.l2b.vendor.feature.rental.data.mock.RentalDeliveryRequestMockData
import com.l2b.vendor.feature.rental.presentation.state.AssignVehicleSheetUiState
import com.l2b.vendor.feature.rental.presentation.state.AssignableDeliveryVehicle
import com.l2b.vendor.feature.rental.presentation.state.AssignableDriver

private object AssignVehicleLayout {
    val driverDropdownWidth = 160.dp
    val rowVerticalPadding = 10.dp
}

@Composable
fun AssignVehicleBottomSheet(
    visible: Boolean,
    vehicleSummary: String,
    vehicles: List<AssignableDeliveryVehicle>,
    selectedVehicleId: String?,
    selectedDriverByVehicleId: Map<String, String>,
    onDismiss: () -> Unit,
    onSkipClick: () -> Unit,
    onVehicleSelected: (String) -> Unit,
    onDriverSelected: (vehicleId: String, driverId: String) -> Unit,
    onConfirmClick: () -> Unit,
    modifier: Modifier = Modifier,
    confirmEnabled: Boolean = false,
) {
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
            L2BBottomSheetHeader(
                title = "Assign Vehicle",
                actionLabel = "Skip",
                onActionClick = onSkipClick,
            )
            Text(
                text = vehicleSummary,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding)
                    .padding(bottom = L2BDimens.spacingSm),
            )
            Column(
                modifier = Modifier.padding(horizontal = L2BDimens.screenPadding),
            ) {
                vehicles.forEach { vehicle ->
                    AssignVehicleRow(
                        vehicle = vehicle,
                        selected = vehicle.id == selectedVehicleId,
                        selectedDriverId = selectedDriverByVehicleId[vehicle.id],
                        onVehicleSelected = { onVehicleSelected(vehicle.id) },
                        onDriverSelected = { driverId ->
                            onDriverSelected(vehicle.id, driverId)
                        },
                    )
                }
                L2BPrimaryButton(
                    text = "Confirm",
                    onClick = onConfirmClick,
                    enabled = confirmEnabled,
                    containerColor = L2BColors.Primary1,
                    contentColor = L2BColors.Neutral1,
                    modifier = Modifier.padding(
                        top = L2BDimens.spacingLg,
                        bottom = L2BDimens.spacingXl,
                    ),
                )
            }
        }
    }
}

@Composable
private fun AssignVehicleRow(
    vehicle: AssignableDeliveryVehicle,
    selected: Boolean,
    selectedDriverId: String?,
    onVehicleSelected: () -> Unit,
    onDriverSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = AssignVehicleLayout.rowVerticalPadding),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        L2BRadio(
            selected = selected,
            onClick = onVehicleSelected,
        )
        Text(
            text = vehicle.plateNumber,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingXs),
        )
        AssignVehicleDriverDropdown(
            drivers = vehicle.drivers,
            selectedDriverId = selectedDriverId,
            onDriverSelected = onDriverSelected,
            modifier = Modifier.padding(start = L2BDimens.spacingSm),
        )
    }
}

@Composable
private fun AssignVehicleDriverDropdown(
    drivers: List<AssignableDriver>,
    selectedDriverId: String?,
    onDriverSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val selectedDriver = drivers.find { it.id == selectedDriverId }
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "assignVehicleDriverChevron",
    )

    Box(modifier = modifier.width(AssignVehicleLayout.driverDropdownWidth)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(40.dp)
                .clip(RoundedCornerShape(L2BDimens.spacingSm))
                .border(
                    width = L2BDimens.inputFieldBorder,
                    color = if (expanded) L2BColors.Neutral4 else L2BColors.Neutral5,
                    shape = RoundedCornerShape(L2BDimens.spacingSm),
                )
                .background(L2BColors.White)
                .clickable(enabled = drivers.isNotEmpty()) { expanded = true }
                .padding(horizontal = L2BDimens.spacingSm),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = selectedDriver?.displayName ?: "Select driver",
                style = L2BTheme.typography.subTitle,
                color = if (selectedDriver != null) L2BColors.Neutral1 else L2BColors.Neutral4,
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
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier
                .width(AssignVehicleLayout.driverDropdownWidth)
                .background(L2BColors.White),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
            shadowElevation = 6.dp,
            shape = RoundedCornerShape(L2BDimens.spacingSm),
            border = BorderStroke(
                width = L2BDimens.inputFieldBorder,
                color = L2BColors.Neutral5,
            ),
        ) {
            drivers.forEach { driver ->
                val isSelected = driver.id == selectedDriverId
                DropdownMenuItem(
                    text = {
                        Text(
                            text = driver.displayName,
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.Neutral1,
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    onClick = {
                        onDriverSelected(driver.id)
                        expanded = false
                    },
                    colors = MenuDefaults.itemColors(textColor = L2BColors.Neutral1),
                    contentPadding = PaddingValues(
                        horizontal = L2BDimens.spacingSm,
                        vertical = L2BDimens.spacingXs,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (isSelected) L2BColors.Neutral7 else L2BColors.White),
                )
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun AssignVehicleBottomSheetPreview() {
    val request = RentalDeliveryRequestMockData.pendingRequests().first()
    val vehicles = AssignVehicleMockData.vehiclesForRequest(request)
    val defaultSelections = AssignVehicleSheetUiState.initialSelections(vehicles)
    AppTheme {
        AssignVehicleBottomSheet(
            visible = true,
            vehicleSummary = AssignVehicleMockData.vehicleSummaryFor(request),
            vehicles = vehicles,
            selectedVehicleId = vehicles.first().id,
            selectedDriverByVehicleId = defaultSelections,
            onDismiss = {},
            onSkipClick = {},
            onVehicleSelected = {},
            onDriverSelected = { _, _ -> },
            onConfirmClick = {},
            confirmEnabled = true,
        )
    }
}

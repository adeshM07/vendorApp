package com.l2b.vendor.app

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.zIndex
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.ui.sheet.AssignMachineBottomSheet
import com.l2b.vendor.core.ui.sheet.AssignVehicleBottomSheet
import com.l2b.vendor.feature.rental.presentation.screen.extension.RentalVendorExtensionRequestDialog
import com.l2b.vendor.feature.materials.presentation.screen.quickbooking.MaterialsVendorQuickBookingScreen
import com.l2b.vendor.feature.rental.presentation.screen.deliveryrequest.RentalVendorDeliveryRequestScreen
import com.l2b.vendor.feature.rental.presentation.screen.quickbooking.QuickBookingScreen
import com.l2b.vendor.feature.rental.presentation.viewmodel.AppShellViewModel

@Composable
fun RootSessionRouter(
    appShellViewModel: AppShellViewModel = hiltViewModel(),
) {
    val quickBookingRequests by appShellViewModel.quickBookingRequests.collectAsStateWithLifecycle()
    val isQuickBookingTakeoverVisible by appShellViewModel.isQuickBookingTakeoverVisible
        .collectAsStateWithLifecycle()
    val deliveryRequests by appShellViewModel.deliveryRequests.collectAsStateWithLifecycle()
    val isDeliveryRequestTakeoverVisible by appShellViewModel.isDeliveryRequestTakeoverVisible
        .collectAsStateWithLifecycle()
    val materialsQuickOrders by appShellViewModel.materialsQuickOrders.collectAsStateWithLifecycle()
    val isMaterialsQuickOrderTakeoverVisible by appShellViewModel.isMaterialsQuickOrderTakeoverVisible
        .collectAsStateWithLifecycle()
    val assignMachineState by appShellViewModel.assignMachineState.collectAsStateWithLifecycle()
    val assignVehicleState by appShellViewModel.assignVehicleState.collectAsStateWithLifecycle()
    val extensionRequest by appShellViewModel.extensionRequest.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        AppNavHost(
            onRentalHomeVisible = appShellViewModel::onRentalHomeVisibleForDevTest,
            onOperatorHomeVisible = appShellViewModel::onOperatorHomeVisibleForDevTest,
            onMaterialsHomeVisible = appShellViewModel::onMaterialsHomeVisibleForDevTest,
            onUpcomingBookingAssignClick = appShellViewModel::onUpcomingBookingAssignClick,
            onSessionEnded = appShellViewModel::onSessionEnded,
        )

        if (AppDevFlags.MATERIALS_QUICK_ORDER_TAKEOVER_ENABLED && isMaterialsQuickOrderTakeoverVisible) {
            MaterialsVendorQuickBookingScreen(
                orders = materialsQuickOrders,
                onCloseClick = appShellViewModel::onDismissMaterialsQuickOrderOverlay,
                onDeclineConfirmed = { id, _ -> appShellViewModel.onMaterialsQuickOrderDecline(id) },
                onAccept = appShellViewModel::onMaterialsQuickOrderAccept,
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(1f),
            )
        } else if (AppDevFlags.DELIVERY_REQUEST_TAKEOVER_ENABLED && isDeliveryRequestTakeoverVisible) {
            RentalVendorDeliveryRequestScreen(
                requests = deliveryRequests,
                onCloseClick = appShellViewModel::onDismissDeliveryRequestOverlay,
                onDeclineConfirmed = { id, _ -> appShellViewModel.onDeliveryRequestDecline(id) },
                onAccept = appShellViewModel::onDeliveryRequestAccept,
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(1f),
            )
        } else if (AppDevFlags.QUICK_BOOKING_TAKEOVER_ENABLED && isQuickBookingTakeoverVisible) {
            QuickBookingScreen(
                requests = quickBookingRequests,
                onCloseClick = appShellViewModel::onDismissQuickBookingOverlay,
                onDeclineConfirmed = { id, _ -> appShellViewModel.onQuickBookingDecline(id) },
                onAccept = appShellViewModel::onQuickBookingAccept,
                onExpired = appShellViewModel::onQuickBookingExpired,
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(1f),
            )
        }

        assignMachineState?.let { state ->
            AssignMachineBottomSheet(
                visible = true,
                machines = state.machines,
                selectedMachineId = state.selectedMachineId,
                selectedDriverByMachineId = state.selectedDriverByMachineId,
                confirmEnabled = state.isConfirmEnabled,
                onDismiss = appShellViewModel::onAssignMachineDismiss,
                onSkipClick = appShellViewModel::onAssignMachineSkip,
                onMachineSelected = appShellViewModel::onAssignMachineSelected,
                onDriverSelected = appShellViewModel::onAssignMachineDriverSelected,
                onConfirmClick = appShellViewModel::onAssignMachineConfirm,
                modifier = Modifier.zIndex(2f),
            )
        }

        assignVehicleState?.let { state ->
            AssignVehicleBottomSheet(
                visible = true,
                vehicleSummary = state.selectedVehicleSummary,
                vehicles = state.vehicles,
                selectedVehicleId = state.selectedVehicleId,
                selectedDriverByVehicleId = state.selectedDriverByVehicleId,
                confirmEnabled = state.isConfirmEnabled,
                onDismiss = appShellViewModel::onAssignVehicleDismiss,
                onSkipClick = appShellViewModel::onAssignVehicleSkip,
                onVehicleSelected = appShellViewModel::onAssignVehicleSelected,
                onDriverSelected = appShellViewModel::onAssignVehicleDriverSelected,
                onConfirmClick = appShellViewModel::onAssignVehicleConfirm,
                modifier = Modifier.zIndex(2f),
            )
        }

        extensionRequest?.let { request ->
            RentalVendorExtensionRequestDialog(
                request = request,
                onDecline = appShellViewModel::onExtensionRequestDecline,
                onAccept = appShellViewModel::onExtensionRequestAccept,
                modifier = Modifier
                    .fillMaxSize()
                    .zIndex(3f),
            )
        }
    }
}

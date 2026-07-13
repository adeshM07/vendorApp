package com.l2b.vendor.feature.rental.presentation.viewmodel



import androidx.lifecycle.ViewModel

import androidx.lifecycle.viewModelScope

import com.l2b.vendor.app.AppDevFlags

import com.l2b.vendor.feature.materials.data.mock.MaterialsQuickOrderMockData

import com.l2b.vendor.feature.materials.data.session.MaterialsQuickOrderSession

import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeOrderPlaced

import com.l2b.vendor.feature.onboarding.data.session.OperatorOnboardingSession

import com.l2b.vendor.feature.rental.data.mock.AssignMachineMockData

import com.l2b.vendor.feature.rental.data.mock.ExtensionRequestMockData

import com.l2b.vendor.feature.rental.data.mock.QuickBookingMockData

import com.l2b.vendor.feature.rental.data.session.ExtensionRequestSession

import com.l2b.vendor.feature.rental.data.session.OperatorBookingIntakeSession

import com.l2b.vendor.feature.rental.data.session.QuickBookingSession

import com.l2b.vendor.feature.onboarding.data.session.RentalVendorOnboardingSession

import com.l2b.vendor.feature.rental.data.mock.AssignVehicleMockData

import com.l2b.vendor.feature.rental.data.mock.RentalDeliveryRequestMockData

import com.l2b.vendor.feature.rental.data.session.RentalDeliveryRequestSession

import com.l2b.vendor.feature.rental.presentation.state.AssignMachineSheetSource

import com.l2b.vendor.feature.rental.presentation.state.AssignMachineSheetUiState

import com.l2b.vendor.feature.rental.presentation.state.AssignableFleetMachine

import com.l2b.vendor.feature.rental.presentation.state.ExtensionRequest

import com.l2b.vendor.feature.rental.presentation.state.QuickBookingIntakeAudience

import com.l2b.vendor.feature.rental.presentation.state.QuickBookingRequest

import com.l2b.vendor.feature.rental.presentation.state.AssignVehicleSheetUiState

import com.l2b.vendor.feature.rental.presentation.state.AssignableDeliveryVehicle

import com.l2b.vendor.feature.rental.presentation.state.RentalDeliveryRequest

import kotlinx.coroutines.Job

import kotlinx.coroutines.delay

import kotlinx.coroutines.flow.MutableStateFlow

import kotlinx.coroutines.flow.SharingStarted

import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.flow.asStateFlow

import kotlinx.coroutines.flow.map

import kotlinx.coroutines.flow.stateIn

import kotlinx.coroutines.flow.update

import kotlinx.coroutines.launch

import javax.inject.Inject

import dagger.hilt.android.lifecycle.HiltViewModel



@HiltViewModel

class AppShellViewModel @Inject constructor(

    private val quickBookingSession: QuickBookingSession,

    private val deliveryRequestSession: RentalDeliveryRequestSession,

    private val materialsQuickOrderSession: MaterialsQuickOrderSession,

    private val extensionRequestSession: ExtensionRequestSession,

    private val operatorBookingIntakeSession: OperatorBookingIntakeSession,

    private val operatorOnboardingSession: OperatorOnboardingSession,

    private val rentalVendorOnboardingSession: RentalVendorOnboardingSession,

) : ViewModel() {



    val quickBookingRequests: StateFlow<List<QuickBookingRequest>> =

        quickBookingSession.pendingRequests.stateIn(

            scope = viewModelScope,

            started = SharingStarted.WhileSubscribed(5_000),

            initialValue = emptyList(),

        )



    val isQuickBookingTakeoverVisible: StateFlow<Boolean> =

        quickBookingSession.isTakeoverVisible.stateIn(

            scope = viewModelScope,

            started = SharingStarted.WhileSubscribed(5_000),

            initialValue = false,

        )



    val deliveryRequests: StateFlow<List<RentalDeliveryRequest>> =

        deliveryRequestSession.pendingRequests.stateIn(

            scope = viewModelScope,

            started = SharingStarted.WhileSubscribed(5_000),

            initialValue = emptyList(),

        )



    val isDeliveryRequestTakeoverVisible: StateFlow<Boolean> =

        deliveryRequestSession.isTakeoverVisible.stateIn(

            scope = viewModelScope,

            started = SharingStarted.WhileSubscribed(5_000),

            initialValue = false,

        )



    val materialsQuickOrders: StateFlow<List<MaterialsHomeOrderPlaced>> =

        materialsQuickOrderSession.pendingOrders.stateIn(

            scope = viewModelScope,

            started = SharingStarted.WhileSubscribed(5_000),

            initialValue = emptyList(),

        )



    val isMaterialsQuickOrderTakeoverVisible: StateFlow<Boolean> =

        materialsQuickOrderSession.isTakeoverVisible.stateIn(

            scope = viewModelScope,

            started = SharingStarted.WhileSubscribed(5_000),

            initialValue = false,

        )



    val extensionRequest: StateFlow<ExtensionRequest?> =

        extensionRequestSession.pendingRequests

            .map { requests -> requests.firstOrNull() }

            .stateIn(

                scope = viewModelScope,

                started = SharingStarted.WhileSubscribed(5_000),

                initialValue = null,

            )



    private val _assignMachineState = MutableStateFlow<AssignMachineSheetUiState?>(null)

    val assignMachineState: StateFlow<AssignMachineSheetUiState?> =

        _assignMachineState.asStateFlow()



    private val _assignVehicleState = MutableStateFlow<AssignVehicleSheetUiState?>(null)

    val assignVehicleState: StateFlow<AssignVehicleSheetUiState?> =

        _assignVehicleState.asStateFlow()



    private var devExtensionDialogJob: Job? = null



    /** Dev-only: seed Materials Quick Booking takeover when Materials Home is visible. */

    fun onMaterialsHomeVisibleForDevTest() {

        if (!AppDevFlags.MATERIALS_QUICK_ORDER_TAKEOVER_ENABLED) return

        materialsQuickOrderSession.seedPendingOrders(

            orders = MaterialsQuickOrderMockData.pendingOrders(),

        )

    }



    /** Dev-only: schedule mock extension request after Rental Home is visible. */

    fun onRentalHomeVisibleForDevTest() {

        if (AppDevFlags.DELIVERY_REQUEST_TAKEOVER_ENABLED) {

            deliveryRequestSession.seedPendingRequests(

                requests = RentalDeliveryRequestMockData.pendingRequests(),

            )

        }

        if (AppDevFlags.QUICK_BOOKING_TAKEOVER_ENABLED) {

            quickBookingSession.seedPendingRequests(

                requests = QuickBookingMockData.pendingRequests(),

                audience = QuickBookingIntakeAudience.RentalVendor,

            )

        }

        if (!AppDevFlags.DELIVERY_REQUEST_TAKEOVER_ENABLED &&

            !AppDevFlags.QUICK_BOOKING_TAKEOVER_ENABLED &&

            AppDevFlags.EXTENSION_REQUEST_DIALOG_DEV_TEST_ENABLED

        ) {

            scheduleExtensionRequestDevDialog()

        }

    }



    /** Dev-only: seed Quick Booking for Independent operator when Operator Home is visible (FR-DRV-023). */

    fun onOperatorHomeVisibleForDevTest() {

        if (!AppDevFlags.QUICK_BOOKING_TAKEOVER_ENABLED) return

        if (!isIndependentOperator()) return

        quickBookingSession.seedPendingRequests(

            requests = QuickBookingMockData.pendingRequests(),

            audience = QuickBookingIntakeAudience.IndependentOperator,

        )

    }



    fun onSessionEnded() {

        devExtensionDialogJob?.cancel()

        devExtensionDialogJob = null

        quickBookingSession.clear()

        deliveryRequestSession.clear()

        materialsQuickOrderSession.clear()

        extensionRequestSession.clear()

        _assignMachineState.value = null

        _assignVehicleState.value = null

    }



    private fun isIndependentOperator(): Boolean =
        operatorOnboardingSession.isIndependentOperator()

    private fun scheduleExtensionRequestDevDialog() {

        if (extensionRequestSession.isDialogVisible) return

        if (devExtensionDialogJob?.isActive == true) return

        devExtensionDialogJob = viewModelScope.launch {

            delay(AppDevFlags.EXTENSION_REQUEST_DIALOG_DEV_DELAY_MS)

            if (!extensionRequestSession.isDialogVisible) {

                extensionRequestSession.seedPendingRequest(

                    ExtensionRequestMockData.pendingRequest(),

                )

            }

        }

    }



    fun onDismissQuickBookingOverlay() {

        quickBookingSession.dismissOverlay()

    }



    fun onDismissDeliveryRequestOverlay() {

        deliveryRequestSession.dismissOverlay()

    }



    fun onDismissMaterialsQuickOrderOverlay() {

        materialsQuickOrderSession.dismissOverlay()

    }



    fun onMaterialsQuickOrderDecline(orderId: String) {

        materialsQuickOrderSession.removeOrder(orderId)

    }



    fun onMaterialsQuickOrderAccept(orderId: String) {

        // TODO(FR-MAT-010): persist acceptance via API and sync Home order queue.

        materialsQuickOrderSession.removeOrder(orderId)

    }



    fun onQuickBookingDecline(requestId: String) {

        if (_assignMachineState.value?.requestId == requestId) {

            _assignMachineState.value = null

        }

        quickBookingSession.removeRequest(requestId)

    }

    fun onQuickBookingExpired(requestId: String) {
        if (_assignMachineState.value?.requestId == requestId) {
            _assignMachineState.value = null
        }
        quickBookingSession.removeRequest(requestId)
    }



    fun onDeliveryRequestDecline(requestId: String) {

        if (_assignVehicleState.value?.requestId == requestId) {

            _assignVehicleState.value = null

        }

        deliveryRequestSession.removeRequest(requestId)

    }



    fun onDeliveryRequestAccept(requestId: String) {

        val request = deliveryRequests.value.find { it.id == requestId } ?: return

        val isRentalCompany = rentalVendorOnboardingSession.isRentalCompany ?: true

        openAssignVehicleSheet(

            requestId = requestId,

            request = request,

            vehicles = AssignVehicleMockData.vehiclesForRequest(
                request = request,
                isRentalCompany = isRentalCompany,
            ),

        )

    }



    fun onQuickBookingAccept(requestId: String) {

        when (quickBookingSession.audience.value) {

            QuickBookingIntakeAudience.RentalVendor -> acceptVendorQuickBooking(requestId)

            QuickBookingIntakeAudience.IndependentOperator -> acceptOperatorQuickBooking(requestId)

            null -> Unit

        }

    }



    private fun acceptVendorQuickBooking(requestId: String) {

        val request = quickBookingRequests.value.find { it.id == requestId } ?: return

        openAssignMachineSheet(

            source = AssignMachineSheetSource.QuickBooking,

            requestId = requestId,

            machines = AssignMachineMockData.machinesForRequest(request),

        )

    }



    private fun acceptOperatorQuickBooking(requestId: String) {

        val request = quickBookingRequests.value.find { it.id == requestId } ?: return

        operatorBookingIntakeSession.notifyQuickBookingAccepted(request)

        quickBookingSession.removeRequest(requestId)

    }



    fun onUpcomingBookingAssignClick(bookingId: String, bookingTitle: String) {

        openAssignMachineSheet(

            source = AssignMachineSheetSource.UpcomingBooking,

            requestId = bookingId,

            machines = AssignMachineMockData.machinesForMachineTitle(bookingTitle),

        )

    }



    private fun openAssignMachineSheet(

        source: AssignMachineSheetSource,

        requestId: String,

        machines: List<AssignableFleetMachine>,

    ) {

        _assignMachineState.value = AssignMachineSheetUiState(

            source = source,

            requestId = requestId,

            machines = machines,

            selectedMachineId = machines.firstOrNull()?.id,

            selectedDriverByMachineId = AssignMachineSheetUiState.initialSelections(machines),

        )

    }



    fun onAssignMachineDismiss() {

        _assignMachineState.value = null

    }



    fun onAssignMachineSkip() {

        when (_assignMachineState.value?.source) {

            AssignMachineSheetSource.QuickBooking -> finalizeVendorQuickBookingAccept()

            AssignMachineSheetSource.UpcomingBooking -> _assignMachineState.value = null

            null -> Unit

        }

    }



    fun onAssignMachineSelected(machineId: String) {

        _assignMachineState.update { state ->

            state ?: return

            val machine = state.machines.find { it.id == machineId }

            val defaultDriverId = state.selectedDriverByMachineId[machineId]

                ?: machine?.defaultDriverId

            state.copy(

                selectedMachineId = machineId,

                selectedDriverByMachineId = if (defaultDriverId != null) {

                    state.selectedDriverByMachineId + (machineId to defaultDriverId)

                } else {

                    state.selectedDriverByMachineId

                },

            )

        }

    }



    fun onAssignMachineDriverSelected(machineId: String, driverId: String) {

        _assignMachineState.update { state ->

            state?.copy(

                selectedMachineId = machineId,

                selectedDriverByMachineId = state.selectedDriverByMachineId + (machineId to driverId),

            )

        }

    }



    fun onAssignMachineConfirm() {

        val state = _assignMachineState.value ?: return

        if (!state.isConfirmEnabled) return

        when (state.source) {

            AssignMachineSheetSource.QuickBooking -> finalizeVendorQuickBookingAccept()

            AssignMachineSheetSource.UpcomingBooking -> {

                // TODO: persist machine/operator assignment for upcoming booking via API.

                _assignMachineState.value = null

            }

        }

    }



    private fun finalizeVendorQuickBookingAccept() {

        val requestId = _assignMachineState.value?.requestId ?: return

        _assignMachineState.value = null

        quickBookingSession.removeRequest(requestId)

    }



    private fun openAssignVehicleSheet(

        requestId: String,

        request: RentalDeliveryRequest,

        vehicles: List<AssignableDeliveryVehicle>,

    ) {

        _assignVehicleState.value = AssignVehicleSheetUiState(

            requestId = requestId,

            selectedVehicleSummary = AssignVehicleMockData.vehicleSummaryFor(request),

            vehicles = vehicles,

            selectedVehicleId = vehicles.firstOrNull()?.id,

            selectedDriverByVehicleId = AssignVehicleSheetUiState.initialSelections(vehicles),

        )

    }



    fun onAssignVehicleDismiss() {

        _assignVehicleState.value = null

    }



    fun onAssignVehicleSkip() {

        finalizeDeliveryRequestAccept()

    }



    fun onAssignVehicleSelected(vehicleId: String) {

        _assignVehicleState.update { state ->

            state ?: return

            val vehicle = state.vehicles.find { it.id == vehicleId }

            val defaultDriverId = state.selectedDriverByVehicleId[vehicleId]

                ?: vehicle?.defaultDriverId

            state.copy(

                selectedVehicleId = vehicleId,

                selectedDriverByVehicleId = if (defaultDriverId != null) {

                    state.selectedDriverByVehicleId + (vehicleId to defaultDriverId)

                } else {

                    state.selectedDriverByVehicleId

                },

            )

        }

    }



    fun onAssignVehicleDriverSelected(vehicleId: String, driverId: String) {

        _assignVehicleState.update { state ->

            state?.copy(

                selectedVehicleId = vehicleId,

                selectedDriverByVehicleId = state.selectedDriverByVehicleId + (vehicleId to driverId),

            )

        }

    }



    fun onAssignVehicleConfirm() {

        val state = _assignVehicleState.value ?: return

        if (!state.isConfirmEnabled) return

        // TODO: persist vehicle/driver assignment for material delivery via API.

        finalizeDeliveryRequestAccept()

    }



    private fun finalizeDeliveryRequestAccept() {

        val requestId = _assignVehicleState.value?.requestId ?: return

        _assignVehicleState.value = null

        deliveryRequestSession.removeRequest(requestId)

    }



    fun onExtensionRequestDecline() {

        extensionRequestSession.currentRequest?.let { request ->

            extensionRequestSession.removeRequest(request.id)

        }

    }



    fun onExtensionRequestAccept() {

        extensionRequestSession.currentRequest?.let { request ->

            extensionRequestSession.removeRequest(request.id)

        }

    }

}


package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.sheet.OdometerLogSamples
import com.l2b.vendor.feature.rental.data.mock.FleetOperatorMockData
import com.l2b.vendor.feature.rental.data.mock.RentalMaterialDeliveryBookingMockData
import com.l2b.vendor.feature.rental.presentation.state.FleetOperatorSelectionSheetState
import com.l2b.vendor.feature.rental.presentation.state.ActiveBookingMapOverlay
import com.l2b.vendor.feature.rental.presentation.state.RentalUpcomingBookingListItem
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorUpcomingBookingListUiState
import com.l2b.vendor.feature.rental.presentation.state.UpcomingBookingLifecycleTab
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorUpcomingBookingListViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val expandedBookingId: String? = savedStateHandle.get<String>("bookingId")

    private val _uiState = MutableStateFlow(buildMockState(expandedBookingId))
    val uiState: StateFlow<RentalVendorUpcomingBookingListUiState> = _uiState.asStateFlow()

    fun onTabSelected(tab: UpcomingBookingLifecycleTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun onChangeOperatorClick(bookingId: String) {
        val booking = _uiState.value.bookings.find { it.id == bookingId } ?: return
        val currentOperator = booking.operatorName?.let { operatorName ->
            FleetOperatorMockData.vendorOperators().find { operator ->
                operatorName.equals(operator.name, ignoreCase = true) ||
                    operatorName.equals(operator.name.substringBefore(" ("), ignoreCase = true)
            }
        }
        _uiState.update {
            it.copy(
                operatorSelectionSheet = FleetOperatorSelectionSheetState(
                    machineId = bookingId,
                    rowLabel = "operator",
                    operators = FleetOperatorMockData.vendorOperators(),
                    selectedOperatorId = currentOperator?.id,
                ),
            )
        }
    }

    fun onOperatorSheetDismiss() {
        _uiState.update { it.copy(operatorSelectionSheet = null) }
    }

    fun onOperatorSelected(operatorId: String) {
        val sheet = _uiState.value.operatorSelectionSheet ?: return
        val operator = sheet.operators.find { it.id == operatorId } ?: return
        _uiState.update { state ->
            state.copy(
                bookings = state.bookings.map { booking ->
                    if (booking.id != sheet.machineId) {
                        booking
                    } else {
                        booking.copy(
                            operatorName = operator.name,
                            operatorIsSelf = false,
                            showChangeOperator = true,
                        )
                    }
                },
                operatorSelectionSheet = null,
            )
        }
    }

    private fun buildMockState(expandedBookingId: String? = null): RentalVendorUpcomingBookingListUiState {
        val address =
            "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
        val dropAddress =
            "9th Cross Road MG, Secunderabad 500094, TS IND"

        return RentalVendorUpcomingBookingListUiState(
            bookings = listOf(
                RentalMaterialDeliveryBookingMockData.upcomingDelivery(id = "md-up-1"),
                RentalMaterialDeliveryBookingMockData.upcomingDelivery(id = "md-up-2"),
                RentalUpcomingBookingListItem(
                    id = "up-1",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan (16:00) - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                    lifecycleTab = UpcomingBookingLifecycleTab.Upcoming,
                    purpose = "Dozing",
                    soilType = "Dry Soil",
                    sitePhotoResIds = listOf(
                        R.drawable.ic_site_photo_1,
                        R.drawable.ic_site_photo_2,
                        R.drawable.ic_site_photo_1,
                        R.drawable.ic_site_photo_2,
                    ),
                    initiallyExpanded = true,
                ),
                RentalUpcomingBookingListItem(
                    id = "up-2",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    dateRange = "15 Jan - 18 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹20,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    lifecycleTab = UpcomingBookingLifecycleTab.Upcoming,
                    bookingTypeLabel = "Quick Booking",
                    initiallyExpanded = expandedBookingId == "up-2",
                ),
                RentalUpcomingBookingListItem(
                    id = "up-3",
                    title = "Truck · 6 - 10 FT",
                    dateRange = "10 Jan 2025 (8hrs)",
                    amountLabel = "Amount · Online · ₹10,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
                    lifecycleTab = UpcomingBookingLifecycleTab.Upcoming,
                ),
                RentalMaterialDeliveryBookingMockData.activeDelivery(
                    id = "md-act-1",
                    orderLabel = "#ORD-877543 · 11 items",
                    amountLabel = "Amount: Online Mode · ₹2,00,000 · 12 Aug 2026",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalMaterialDeliveryBookingMockData.activeDelivery(
                    id = "md-act-2",
                    orderLabel = "#ORD-987654 · 05 items",
                    amountLabel = "Amount: Online Mode · ₹2,00,000 · 12 Aug 2026",
                    vehiclePlate = "TS09 CD 7845",
                    driverName = "Adesh (Primary)",
                ),
                RentalMaterialDeliveryBookingMockData.activeDelivery(
                    id = "md-act-3",
                    orderLabel = "#ORD-676586 · 06 items",
                    amountLabel = "Amount: Online Mode · ₹2,00,000 · 12 Aug 2026",
                    vehiclePlate = "KA03 MN 2145",
                    driverName = "Shruti Sheel",
                ),
                RentalUpcomingBookingListItem(
                    id = "act-1",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    dateRange = "10 Jan - 13 Feb 2025 (33 days)",
                    amountLabel = "Amount · Online Mode ₹20,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    bookingForAddress = address,
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    lifecycleTab = UpcomingBookingLifecycleTab.Active,
                    operatorName = "Samadhan",
                    showChangeOperator = true,
                    timeRemainingLabel = "00:30 hrs left",
                    activeMapOverlay = ActiveBookingMapOverlay.TimeRemaining,
                    purpose = "Dozing",
                    soilType = "Dry Soil",
                    sitePhotoResIds = listOf(
                        R.drawable.ic_site_photo_1,
                        R.drawable.ic_site_photo_2,
                        R.drawable.ic_site_photo_1,
                        R.drawable.ic_site_photo_2,
                    ),
                    odometerPhotoResIds = listOf(
                        R.drawable.ic_site_photo_1,
                    ),
                    initiallyExpanded = true,
                    activeProgressFraction = 0.18f,
                    odometerLogGroups = OdometerLogSamples.defaultLogGroups(
                        thumbnailRes = R.drawable.ic_site_photo_1,
                    ),
                ),
                RentalUpcomingBookingListItem(
                    id = "act-2",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                    lifecycleTab = UpcomingBookingLifecycleTab.Active,
                    bookingTypeLabel = "Quick Booking",
                    operatorName = "Adesh",
                    operatorIsSelf = true,
                    activeMapOverlay = ActiveBookingMapOverlay.Track,
                    activeProgressFraction = 0.78f,
                ),
                RentalMaterialDeliveryBookingMockData.completedDelivery(
                    id = "md-comp-1",
                    orderLabel = "#ORD-877543 · 11 items",
                    amountLabel = "Amount COD · ₹5,000",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                    materialDeliveryStatusLabel = "Amount pending",
                ),
                RentalMaterialDeliveryBookingMockData.completedDelivery(
                    id = "md-comp-2",
                    orderLabel = "#ORD-877543 · 11 items",
                    amountLabel = "Amount Online Mode · ₹2,00,000 · 12 Aug 2026",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalMaterialDeliveryBookingMockData.completedDelivery(
                    id = "md-comp-3",
                    orderLabel = "#ORD-877543 · 11 items",
                    amountLabel = "Amount Online Mode · ₹2,00,000 · 12 Aug 2026",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalMaterialDeliveryBookingMockData.completedDelivery(
                    id = "md-comp-4",
                    orderLabel = "#ORD-877543 · 11 items",
                    amountLabel = "Amount COD · ₹5,000",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalUpcomingBookingListItem(
                    id = "comp-1",
                    title = "BullDozer · Dozer · Small",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_upcoming_machine_bulldozer,
                    lifecycleTab = UpcomingBookingLifecycleTab.Completed,
                ),
                RentalUpcomingBookingListItem(
                    id = "comp-2",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    lifecycleTab = UpcomingBookingLifecycleTab.Completed,
                    disputeLabel = "Disputed : Open",
                ),
                RentalUpcomingBookingListItem(
                    id = "comp-3",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    lifecycleTab = UpcomingBookingLifecycleTab.Completed,
                ),
                RentalUpcomingBookingListItem(
                    id = "comp-4",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan 2025 8:00am - 3:00pm (7hrs)",
                    amountLabel = "Amount · Online Mode ₹20,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                    lifecycleTab = UpcomingBookingLifecycleTab.Completed,
                ),
                RentalUpcomingBookingListItem(
                    id = "comp-5",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "Amount · Online Mode ₹2,00,000",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                    lifecycleTab = UpcomingBookingLifecycleTab.Completed,
                ),
            ),
        ).let { state ->
            if (expandedBookingId == null) {
                state
            } else {
                state.copy(
                    selectedTab = UpcomingBookingLifecycleTab.Upcoming,
                    bookings = state.bookings.map { booking ->
                        booking.copy(initiallyExpanded = booking.id == expandedBookingId)
                    },
                )
            }
        }
    }
}

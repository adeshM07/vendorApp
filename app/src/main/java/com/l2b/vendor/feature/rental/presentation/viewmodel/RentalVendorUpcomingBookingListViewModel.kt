package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.sheet.OdometerLogSamples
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

    private fun buildMockState(expandedBookingId: String? = null): RentalVendorUpcomingBookingListUiState {
        val address =
            "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
        val dropAddress =
            "9th Cross Road MG, Secunderabad 500094, TS IND"

        return RentalVendorUpcomingBookingListUiState(
            bookings = listOf(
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

package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.sheet.OdometerLogSamples
import com.l2b.vendor.feature.rental.data.mock.RentalMaterialDeliveryBookingMockData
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
class OperatorBookingLifecycleViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val expandedBookingId: String? = savedStateHandle.get<String>("bookingId")

    private val _uiState = MutableStateFlow(buildOperatorMockState(expandedBookingId))
    val uiState: StateFlow<RentalVendorUpcomingBookingListUiState> = _uiState.asStateFlow()

    fun onTabSelected(tab: UpcomingBookingLifecycleTab) {
        _uiState.update { it.copy(selectedTab = tab) }
    }

    fun onBookingActivated(bookingId: String, showSuccessDialog: Boolean = false) {
        _uiState.update { state ->
            state.copy(
                selectedTab = UpcomingBookingLifecycleTab.Active,
                showStartTaskSuccessDialog = showSuccessDialog,
                bookings = state.bookings.map { booking ->
                    if (booking.id != bookingId) {
                        booking
                    } else {
                        booking.copy(
                            lifecycleTab = UpcomingBookingLifecycleTab.Active,
                            initiallyExpanded = true,
                            isTaskPaused = false,
                            activeProgressFraction = 0.22f,
                            activeMapOverlay = ActiveBookingMapOverlay.GetDirection,
                            purpose = booking.purpose ?: "Dozing",
                            soilType = booking.soilType ?: "Dry Soil",
                            sitePhotoResIds = booking.sitePhotoResIds.ifEmpty {
                                listOf(
                                    R.drawable.ic_site_photo_1,
                                    R.drawable.ic_site_photo_2,
                                    R.drawable.ic_site_photo_1,
                                    R.drawable.ic_site_photo_2,
                                )
                            },
                            odometerPhotoResIds = listOf(R.drawable.ic_site_photo_1),
                            odometerLogGroups = OdometerLogSamples.defaultLogGroups(
                                thumbnailRes = R.drawable.ic_site_photo_1,
                            ),
                        )
                    }
                },
            )
        }
    }

    fun onStartTaskSuccessAcknowledged() {
        _uiState.update { it.copy(showStartTaskSuccessDialog = false) }
    }

    fun onTaskPauseChanged(bookingId: String, paused: Boolean) {
        _uiState.update { state ->
            state.copy(
                bookings = state.bookings.map { booking ->
                    if (booking.id == bookingId) {
                        booking.copy(isTaskPaused = paused)
                    } else {
                        booking
                    }
                },
            )
        }
    }

    fun onTaskResumed(bookingId: String, showSuccessDialog: Boolean = true) {
        _uiState.update { state ->
            state.copy(
                showResumeTaskSuccessDialog = showSuccessDialog,
                bookings = state.bookings.map { booking ->
                    if (booking.id == bookingId) {
                        booking.copy(isTaskPaused = false)
                    } else {
                        booking
                    }
                },
            )
        }
    }

    fun onResumeTaskSuccessAcknowledged() {
        _uiState.update { it.copy(showResumeTaskSuccessDialog = false) }
    }

    fun onBookingCompleted(bookingId: String, showSuccessDialog: Boolean = true) {
        _uiState.update { state ->
            state.copy(
                selectedTab = UpcomingBookingLifecycleTab.Completed,
                showEndTaskSuccessDialog = showSuccessDialog,
                bookings = state.bookings.map { booking ->
                    if (booking.id != bookingId) {
                        booking
                    } else {
                        booking.copy(
                            lifecycleTab = UpcomingBookingLifecycleTab.Completed,
                            initiallyExpanded = true,
                            isTaskPaused = false,
                        )
                    }
                },
            )
        }
    }

    fun onEndTaskSuccessAcknowledged() {
        _uiState.update { it.copy(showEndTaskSuccessDialog = false) }
    }

    private fun buildOperatorMockState(expandedBookingId: String? = null): RentalVendorUpcomingBookingListUiState {
        val address =
            "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
        val dropAddress =
            "9th Cross Road MG, Secunderabad 500094, TS IND"

        return RentalVendorUpcomingBookingListUiState(
            bookings = listOf(
                RentalMaterialDeliveryBookingMockData.upcomingDelivery(
                    id = "md-up-1",
                    operatorName = "Samadhan",
                    operatorIsSelf = true,
                    showChangeOperator = false,
                ),
                RentalMaterialDeliveryBookingMockData.upcomingDelivery(
                    id = "md-up-2",
                    operatorName = "Samadhan",
                    operatorIsSelf = true,
                    showChangeOperator = false,
                ),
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
                    initiallyExpanded = expandedBookingId == "up-1",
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
                    initiallyExpanded = expandedBookingId == "up-3",
                ),
                RentalMaterialDeliveryBookingMockData.activeDelivery(
                    id = "md-op-act-1",
                    orderLabel = "#ORD-987654 · 05 items",
                    amountLabel = "Amount Online Mode · 12 Aug 2026",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalMaterialDeliveryBookingMockData.activeDelivery(
                    id = "md-op-act-2",
                    orderLabel = "#ORD-987654 · 05 items",
                    amountLabel = "Amount Online Mode · 12 Aug 2026",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalMaterialDeliveryBookingMockData.activeDelivery(
                    id = "md-op-act-3",
                    orderLabel = "#ORD-987654 · 05 items",
                    amountLabel = "Amount Online Mode · 12 Aug 2026",
                    vehiclePlate = "KA24A3344",
                    driverName = "Suresh.K.N",
                ),
                RentalUpcomingBookingListItem(
                    id = "act-1",
                    title = "Tipper · 6 wheel",
                    dateRange = "10 Jan - 13 Jan 2025 (3 days)",
                    amountLabel = "KA0989898181 · COD (Not paid)",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_loader,
                    lifecycleTab = UpcomingBookingLifecycleTab.Active,
                    activeMapOverlay = ActiveBookingMapOverlay.GetDirection,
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
                    isTaskPaused = false,
                    odometerLogGroups = OdometerLogSamples.defaultLogGroups(
                        thumbnailRes = R.drawable.ic_site_photo_1,
                    ),
                ),
                RentalUpcomingBookingListItem(
                    id = "act-2",
                    title = "Excavators · 10 Tonnes · 14-16 ft",
                    dateRange = "15 Jan - 18 Jan 2025 (3 days)",
                    amountLabel = "L&T - PC 20D Online Mode",
                    pickupAddress = address,
                    dropAddress = dropAddress,
                    machineImageRes = R.drawable.ic_fleet_machine_excavator,
                    lifecycleTab = UpcomingBookingLifecycleTab.Active,
                    bookingTypeLabel = "Quick Booking",
                    activeMapOverlay = ActiveBookingMapOverlay.Track,
                    activeProgressFraction = 0.78f,
                    initiallyExpanded = true,
                    isTaskPaused = true,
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
            ),
        ).let { state ->
            if (expandedBookingId == null) {
                state
            } else {
                state.copy(
                    selectedTab = when {
                        expandedBookingId.startsWith("act-") ||
                            expandedBookingId.startsWith("md-act-") ||
                            expandedBookingId.startsWith("md-op-act-") ->
                            UpcomingBookingLifecycleTab.Active
                        expandedBookingId.startsWith("comp-") -> UpcomingBookingLifecycleTab.Completed
                        else -> UpcomingBookingLifecycleTab.Upcoming
                    },
                    bookings = state.bookings.map { booking ->
                        booking.copy(initiallyExpanded = booking.id == expandedBookingId)
                    },
                )
            }
        }
    }
}

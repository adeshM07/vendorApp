package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.R
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.core.ui.sheet.OdometerLogSamples
import com.l2b.vendor.feature.rental.presentation.state.RentalCompletedBookingDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalCompletedBookingDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val bookingId: String = savedStateHandle.get<String>("bookingId").orEmpty()

    private val _uiState = MutableStateFlow(buildMockDetail(bookingId))
    val uiState: StateFlow<RentalCompletedBookingDetailUiState> = _uiState.asStateFlow()

    private fun buildMockDetail(id: String): RentalCompletedBookingDetailUiState {
        val address =
            "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"
        val billItems = listOf(
            BillLineItem("Total bill", "₹9,200"),
            BillLineItem("Booking paid amount", "₹7200"),
            BillLineItem("Extend time amount", "₹2000"),
            BillLineItem("CGST Tax", "₹0"),
            BillLineItem("SGST Tax", "₹0"),
        )

        return when (id) {
            "comp-2" -> RentalCompletedBookingDetailUiState(
                orderId = "#PMNMPB121213",
                machineTitle = "Excavators · 10 Tonnes · 14-16 ft",
                assignmentLine = "KA-01-MN-4489 | Samadhan",
                startedOn = "10 Jan, 1:58PM",
                endedOn = "13 Jan, 10:21AM",
                purpose = "Dozing",
                soilType = "Dry Soil",
                sitePhotoResIds = listOf(
                    R.drawable.ic_site_photo_1,
                    R.drawable.ic_site_photo_2,
                    R.drawable.ic_site_photo_1,
                    R.drawable.ic_site_photo_2,
                ),
                bookingForAddress = address,
                odometerPhotoResIds = listOf(
                    R.drawable.ic_site_photo_1,
                    R.drawable.ic_site_photo_2,
                ),
                odometerLogGroups = OdometerLogSamples.defaultLogGroups(),
                billItems = billItems,
                totalAmount = "₹20,000",
                rating = 3f,
                reviewText = "Good service and on-time delivery. Machine was in excellent condition.",
            )
            else -> RentalCompletedBookingDetailUiState(
                orderId = "#PMNMPB121212",
                machineTitle = "BullDozer · Dozer · Small",
                assignmentLine = "KA-01-MN-4489 | Samadhan",
                startedOn = "10 Jan, 1:58PM",
                endedOn = "13 Feb, 10:21AM",
                purpose = "Dozing",
                soilType = "Dry Soil",
                sitePhotoResIds = listOf(
                    R.drawable.ic_site_photo_1,
                    R.drawable.ic_site_photo_2,
                    R.drawable.ic_site_photo_1,
                    R.drawable.ic_site_photo_2,
                ),
                bookingForAddress = address,
                odometerPhotoResIds = listOf(
                    R.drawable.ic_site_photo_1,
                    R.drawable.ic_site_photo_2,
                ),
                odometerLogGroups = OdometerLogSamples.defaultLogGroups(),
                billItems = billItems,
                totalAmount = "₹20,000",
                rating = 3f,
                reviewText = "Good service and on-time delivery. Machine was in excellent condition.",
            )
        }
    }
}

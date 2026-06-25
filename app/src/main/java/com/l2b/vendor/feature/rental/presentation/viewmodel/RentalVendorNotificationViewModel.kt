package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.NotificationMockData
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorNotificationUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalVendorNotificationViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(NotificationMockData.notificationHubState())
    val uiState: StateFlow<RentalVendorNotificationUiState> = _uiState.asStateFlow()

    fun onNotificationClick(notificationId: String) {
        // Deep link routing will be wired when notification targets are available.
    }

    fun onSectionSeeAllClick(sectionId: String) {
        // Section list expansion will be wired when API is available.
    }
}

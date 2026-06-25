package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.data.mock.SettingsMockData
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorSettingsUiState
import com.l2b.vendor.feature.rental.presentation.state.SettingsPermissionId
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class RentalVendorSettingsViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsMockData.settingsState())
    val uiState: StateFlow<RentalVendorSettingsUiState> = _uiState.asStateFlow()

    fun onPermissionToggleChanged(id: SettingsPermissionId, enabled: Boolean) {
        _uiState.update { state ->
            state.copy(
                permissions = state.permissions.map { permission ->
                    if (permission.id == id) permission.copy(enabled = enabled) else permission
                },
            )
        }
        // OS permission request will be wired when platform integration is available.
    }
}

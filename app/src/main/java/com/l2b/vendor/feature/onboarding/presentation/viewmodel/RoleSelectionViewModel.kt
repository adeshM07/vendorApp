package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.domain.model.UserRole
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.onboarding.presentation.state.RoleSelectionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RoleSelectionViewModel @Inject constructor(
    private val vendorSessionRepository: VendorSessionRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(RoleSelectionUiState())
    val uiState: StateFlow<RoleSelectionUiState> = _uiState.asStateFlow()

    fun onRegisterYourself() {
        _uiState.update { it.copy(showPostOtpDialog = false) }
    }

    fun onContactUsToRegister(onOpenSupport: () -> Unit) {
        onOpenSupport()
    }

    fun onRoleSelected(role: UserRole) {
        _uiState.update { it.copy(selectedRole = role) }
    }

    fun onNext(onSuccess: (UserRole) -> Unit) {
        val role = _uiState.value.selectedRole ?: return
        if (_uiState.value.showPostOtpDialog) return
        viewModelScope.launch {
            vendorSessionRepository.saveUserRole(role)
            onSuccess(role)
        }
    }
}

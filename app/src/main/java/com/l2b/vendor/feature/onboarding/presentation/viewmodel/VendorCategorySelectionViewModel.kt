package com.l2b.vendor.feature.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.domain.repository.VendorSessionRepository
import com.l2b.vendor.feature.onboarding.presentation.state.VendorCategorySelectionUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class VendorCategorySelectionViewModel @Inject constructor(
    private val vendorSessionRepository: VendorSessionRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(VendorCategorySelectionUiState())
    val uiState: StateFlow<VendorCategorySelectionUiState> = _uiState.asStateFlow()

    fun onCategorySelected(category: VendorCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun onContinue(onSuccess: (VendorCategory) -> Unit) {
        val category = _uiState.value.selectedCategory ?: return
        viewModelScope.launch {
            vendorSessionRepository.saveVendorCategory(category)
            onSuccess(category)
        }
    }
}

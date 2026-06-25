package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.app.AppDevFlags
import com.l2b.vendor.feature.materials.data.mock.MaterialsHomeMockData
import com.l2b.vendor.feature.materials.data.session.MaterialsInventorySession
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorHomeUiState
import com.l2b.vendor.feature.onboarding.data.session.MaterialsOnboardingSession
import com.l2b.vendor.feature.rental.presentation.state.RentalHomePeriodFilter
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class MaterialsVendorHomeViewModel @Inject constructor(
    private val materialsOnboardingSession: MaterialsOnboardingSession,
    private val inventorySession: MaterialsInventorySession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(buildInitialState())
    val uiState: StateFlow<MaterialsVendorHomeUiState> = _uiState.asStateFlow()

    fun onBottomNavSelected(index: Int) {
        _uiState.update { it.copy(selectedBottomNavIndex = index) }
        if (index == 1) {
            syncCatalogState()
        }
    }

    fun onPeriodFilterSelected(filter: RentalHomePeriodFilter) {
        _uiState.update { it.copy(periodFilter = filter) }
    }

    fun onToggleOrderDetails(orderId: String) {
        _uiState.update { state ->
            val expanded = state.expandedOrderIds.toMutableSet()
            if (orderId in expanded) {
                expanded.remove(orderId)
            } else {
                expanded.add(orderId)
            }
            state.copy(expandedOrderIds = expanded)
        }
    }

    fun onAcceptOrder(orderId: String) {
        _uiState.update { state ->
            state.copy(orderPlacedQueue = state.orderPlacedQueue.filterNot { it.id == orderId })
        }
    }

    fun onDeclineOrder(orderId: String) {
        // TODO: mandatory decline reason dialog (FR-MAT-010 / FR-VENDOR-026).
        _uiState.update { state ->
            state.copy(orderPlacedQueue = state.orderPlacedQueue.filterNot { it.id == orderId })
        }
    }

    fun syncCatalogState() {
        val hasCatalog = catalogIsAvailable()
        _uiState.update { state ->
            if (!hasCatalog) {
                state.copy(
                    hasCatalog = false,
                    upcomingOrders = emptyList(),
                    orderPlacedQueue = emptyList(),
                )
            } else if (state.hasCatalog && state.upcomingOrders.isNotEmpty()) {
                state.copy(hasCatalog = true)
            } else {
                buildPopulatedState(state).copy(
                    selectedBottomNavIndex = state.selectedBottomNavIndex,
                    expandedOrderIds = state.expandedOrderIds,
                    periodFilter = state.periodFilter,
                    orderPlacedQueue = state.orderPlacedQueue.ifEmpty {
                        MaterialsHomeMockData.homeUiState(hasCatalog = true).orderPlacedQueue
                    },
                )
            }
        }
    }

    private fun buildInitialState(): MaterialsVendorHomeUiState {
        val hasCatalog = catalogIsAvailable()
        return MaterialsHomeMockData.homeUiState(
            vendorName = vendorDisplayName(),
            hasCatalog = hasCatalog,
        )
    }

    private fun buildPopulatedState(
        preserve: MaterialsVendorHomeUiState,
    ): MaterialsVendorHomeUiState {
        return MaterialsHomeMockData.homeUiState(
            vendorName = preserve.vendorName.ifBlank { vendorDisplayName() },
            companyId = preserve.companyId.ifBlank { "10298" },
            hasCatalog = true,
        )
    }

    private fun catalogIsAvailable(): Boolean =
        inventorySession.hasCatalogSaved || AppDevFlags.START_ON_MATERIALS_HOME_FOR_TESTING

    private fun vendorDisplayName(): String =
        materialsOnboardingSession.name.ifBlank { "Ramesh Reddy" }
}

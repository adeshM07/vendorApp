package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.mock.MaterialsInventoryMockData
import com.l2b.vendor.feature.materials.data.session.MaterialsInventorySession
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryDeletePrompt
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryStockFilter
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorInventoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

private val ALLOWED_EXTENSIONS = setOf("csv", "txt", "xls")

@HiltViewModel
class MaterialsVendorInventoryViewModel @Inject constructor(
    private val inventorySession: MaterialsInventorySession,
) : ViewModel() {

    private val _uiState = MutableStateFlow(buildInitialState())
    val uiState: StateFlow<MaterialsVendorInventoryUiState> = _uiState.asStateFlow()

    fun onImportSectionExpandedChange(expanded: Boolean) {
        _uiState.update { it.copy(importSectionExpanded = expanded) }
    }

    fun onImportCsvClick() {
        val mockFileName = "inventory_catalog.csv"
        val mockItems = MaterialsInventoryMockData.catalogItems()
        inventorySession.stageImportFile(mockFileName, mockItems)
        _uiState.update {
            it.copy(
                selectedFileName = mockFileName,
                items = mockItems,
                importSectionExpanded = false,
                revealedItemId = null,
            )
        }
    }

    fun onDownloadSampleCsvClick() {
        // TODO: download sample CSV template (FR-MAT-008).
    }

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onStockFilterSelected(filter: MaterialsInventoryStockFilter) {
        _uiState.update { it.copy(stockFilter = filter) }
    }

    fun onRevealItemRequest(itemId: String) {
        _uiState.update { it.copy(revealedItemId = itemId) }
    }

    fun onHideRevealedItemRequest() {
        _uiState.update { it.copy(revealedItemId = null) }
    }

    fun onItemDeleteClick(itemId: String) {
        _uiState.update {
            it.copy(
                deletePrompt = MaterialsInventoryDeletePrompt.SingleItem,
                pendingDeleteItemId = itemId,
            )
        }
    }

    fun onDeleteInventoryClick() {
        _uiState.update {
            it.copy(deletePrompt = MaterialsInventoryDeletePrompt.EntireCatalog)
        }
    }

    fun onDismissDeletePrompt() {
        _uiState.update {
            it.copy(
                deletePrompt = null,
                pendingDeleteItemId = null,
            )
        }
    }

    fun onConfirmDelete() {
        _uiState.update { state ->
            when (state.deletePrompt) {
                MaterialsInventoryDeletePrompt.SingleItem -> {
                    val itemId = state.pendingDeleteItemId ?: return@update state
                    val updatedItems = state.items.filterNot { it.id == itemId }
                    inventorySession.updateCatalogItems(updatedItems)
                    state.copy(
                        items = updatedItems,
                        revealedItemId = null,
                        deletePrompt = null,
                        pendingDeleteItemId = null,
                    )
                }
                MaterialsInventoryDeletePrompt.EntireCatalog -> {
                    inventorySession.clearCatalogItems()
                    state.copy(
                        items = emptyList(),
                        selectedFileName = null,
                        revealedItemId = null,
                        deletePrompt = null,
                        pendingDeleteItemId = null,
                        importSectionExpanded = true,
                    )
                }
                null -> state
            }
        }
    }

    fun onIncrementQuantity(itemId: String) {
        updateItemQuantity(itemId) { quantity -> quantity + 1 }
    }

    fun onDecrementQuantity(itemId: String) {
        updateItemQuantity(itemId) { quantity -> (quantity - 1).coerceAtLeast(0) }
    }

    fun onSaveChanges(onSuccess: () -> Unit) {
        val state = _uiState.value
        if (!state.canSaveChanges) return

        _uiState.update { it.copy(isSaving = true) }
        inventorySession.updateCatalogItems(state.items)
        inventorySession.commitCatalog()
        _uiState.update { it.copy(isSaving = false) }
        onSuccess()
    }

    private fun updateItemQuantity(itemId: String, transform: (Int) -> Int) {
        _uiState.update { state ->
            val updatedItems = state.items.map { item ->
                if (item.id == itemId) item.copy(quantity = transform(item.quantity)) else item
            }
            inventorySession.updateCatalogItems(updatedItems)
            state.copy(items = updatedItems)
        }
    }

    private fun buildInitialState(): MaterialsVendorInventoryUiState {
        val stagedFile = inventorySession.pendingImportFileName
        val items = inventorySession.catalogItems
        return MaterialsVendorInventoryUiState(
            selectedFileName = stagedFile?.takeIf { isValidCatalogFile(it) },
            items = items,
            importSectionExpanded = items.isEmpty(),
        )
    }

    private fun isValidCatalogFile(fileName: String): Boolean {
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in ALLOWED_EXTENSIONS
    }
}

package com.l2b.vendor.feature.materials.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.materials.data.session.MaterialsInventorySession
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
        // TODO: open system file picker (FR-MAT-008); mock valid catalog file for now.
        val mockFileName = "inventory_catalog.csv"
        inventorySession.stageImportFile(mockFileName)
        _uiState.update { it.copy(selectedFileName = mockFileName) }
    }

    fun onDownloadSampleCsvClick() {
        // TODO: download sample CSV template (FR-MAT-008).
    }

    fun onSaveChanges(onSuccess: () -> Unit) {
        val fileName = _uiState.value.selectedFileName ?: return
        if (!isValidCatalogFile(fileName)) return

        _uiState.update { it.copy(isSaving = true) }
        inventorySession.commitCatalog()
        _uiState.update { it.copy(isSaving = false) }
        onSuccess()
    }

    private fun buildInitialState(): MaterialsVendorInventoryUiState {
        val stagedFile = inventorySession.pendingImportFileName
        return MaterialsVendorInventoryUiState(
            selectedFileName = stagedFile?.takeIf { isValidCatalogFile(it) },
        )
    }

    private fun isValidCatalogFile(fileName: String): Boolean {
        val extension = fileName.substringAfterLast('.', "").lowercase()
        return extension in ALLOWED_EXTENSIONS
    }
}

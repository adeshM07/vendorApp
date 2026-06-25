package com.l2b.vendor.feature.materials.presentation.state

data class MaterialsVendorInventoryUiState(
    val importSectionExpanded: Boolean = true,
    val selectedFileName: String? = null,
    val isSaving: Boolean = false,
) {
    val canSaveChanges: Boolean
        get() = !selectedFileName.isNullOrBlank() && !isSaving
}

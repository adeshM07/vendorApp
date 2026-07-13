package com.l2b.showcase.screens.materials.data.session

import com.l2b.showcase.screens.materials.presentation.state.MaterialsInventoryItem

class MaterialsInventorySession constructor() {

    var hasCatalogSaved: Boolean = false
        private set

    var pendingImportFileName: String? = null
        private set

    var catalogItems: List<MaterialsInventoryItem> = emptyList()
        private set

    fun stageImportFile(fileName: String, items: List<MaterialsInventoryItem>) {
        pendingImportFileName = fileName
        catalogItems = items
    }

    fun commitCatalog() {
        if (pendingImportFileName.isNullOrBlank() && catalogItems.isEmpty()) return
        hasCatalogSaved = true
    }

    fun updateCatalogItems(items: List<MaterialsInventoryItem>) {
        catalogItems = items
    }

    fun clearCatalogItems() {
        catalogItems = emptyList()
        hasCatalogSaved = false
        pendingImportFileName = null
    }

    fun clear() {
        hasCatalogSaved = false
        pendingImportFileName = null
        catalogItems = emptyList()
    }
}

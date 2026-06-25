package com.l2b.vendor.feature.materials.data.session

import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryItem
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MaterialsInventorySession @Inject constructor() {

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

package com.l2b.vendor.feature.materials.data.session

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MaterialsInventorySession @Inject constructor() {

    var hasCatalogSaved: Boolean = false
        private set

    var pendingImportFileName: String? = null
        private set

    fun stageImportFile(fileName: String) {
        pendingImportFileName = fileName
    }

    fun commitCatalog() {
        if (pendingImportFileName.isNullOrBlank()) return
        hasCatalogSaved = true
    }

    fun clear() {
        hasCatalogSaved = false
        pendingImportFileName = null
    }
}

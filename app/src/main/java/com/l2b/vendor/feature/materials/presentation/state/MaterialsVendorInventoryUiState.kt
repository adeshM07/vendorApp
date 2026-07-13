package com.l2b.vendor.feature.materials.presentation.state

enum class MaterialsInventoryDeletePrompt {
    SingleItem,
    EntireCatalog,
}

data class MaterialsVendorInventoryUiState(
    val importSectionExpanded: Boolean = true,
    val selectedFileName: String? = null,
    val items: List<MaterialsInventoryItem> = emptyList(),
    val searchQuery: String = "",
    val stockFilter: MaterialsInventoryStockFilter = MaterialsInventoryStockFilter.All,
    val revealedItemId: String? = null,
    val deletePrompt: MaterialsInventoryDeletePrompt? = null,
    val pendingDeleteItemId: String? = null,
    val isSaving: Boolean = false,
) {
    val hasCatalogLoaded: Boolean
        get() = items.isNotEmpty()

    val visibleItems: List<MaterialsInventoryItem>
        get() {
            val filtered = items.filter { it.matchesStockFilter(stockFilter) }
            val query = searchQuery.trim()
            if (query.isBlank()) return filtered
            return filtered.filter { item ->
                item.name.contains(query, ignoreCase = true) ||
                    item.spec.contains(query, ignoreCase = true)
            }
        }

    val isDeleteInteractionActive: Boolean
        get() = revealedItemId != null

    val canSaveChanges: Boolean
        get() = hasCatalogLoaded && !isSaving && !isDeleteInteractionActive

    val bottomActionLabel: String
        get() = if (isDeleteInteractionActive) "Delete Inventory" else "Save changes"
}

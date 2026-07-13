package com.l2b.vendor.feature.materials.presentation.state

enum class MaterialsInventoryStockFilter(val label: String) {
    All("All"),
    InStock("In Stock"),
    LowStock("Low Stock"),
    OutOfStock("Out of Stock"),
    Hidden("Hidden"),
}

fun MaterialsInventoryItem.matchesStockFilter(filter: MaterialsInventoryStockFilter): Boolean =
    when (filter) {
        MaterialsInventoryStockFilter.All -> true
        MaterialsInventoryStockFilter.InStock -> !isHidden && quantity > 0 &&
            (minQuantity == null || quantity >= minQuantity)
        MaterialsInventoryStockFilter.LowStock -> !isHidden && quantity > 0 &&
            minQuantity != null && quantity < minQuantity
        MaterialsInventoryStockFilter.OutOfStock -> !isHidden && quantity <= 0
        MaterialsInventoryStockFilter.Hidden -> isHidden
    }

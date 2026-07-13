package com.l2b.showcase.screens.materials.data.mock

import com.l2b.showcase.R
import com.l2b.showcase.screens.materials.presentation.state.MaterialsInventoryItem

object MaterialsInventoryMockData {

    fun catalogItems(): List<MaterialsInventoryItem> = listOf(
        MaterialsInventoryItem(
            id = "inv-1",
            name = "Red Clay Brick",
            spec = "9\"x4\"x3\" (230x100x75mm) - Standard",
            imageRes = R.drawable.ic_material_cement,
            quantity = 100,
            minQuantity = 500,
        ),
        MaterialsInventoryItem(
            id = "inv-2",
            name = "Red Clay Brick",
            spec = "9\"x4\"x3\" (230x100x75mm) - Standard",
            imageRes = R.drawable.ic_material_cement,
            quantity = 2_000,
        ),
        MaterialsInventoryItem(
            id = "inv-3",
            name = "Red Clay Brick",
            spec = "9\"x4\"x3\" (230x100x75mm) - Standard",
            imageRes = R.drawable.ic_material_cement,
            quantity = 2_000,
        ),
        MaterialsInventoryItem(
            id = "inv-4",
            name = "Red Clay Brick",
            spec = "9\"x4\"x3\" (230x100x75mm) - Standard",
            imageRes = R.drawable.ic_material_cement,
            quantity = 2_000,
        ),
        MaterialsInventoryItem(
            id = "inv-5",
            name = "Red Clay Brick",
            spec = "9\"x4\"x3\" (230x100x75mm) - Standard",
            imageRes = R.drawable.ic_material_cement,
            quantity = 2_000,
        ),
    )
}

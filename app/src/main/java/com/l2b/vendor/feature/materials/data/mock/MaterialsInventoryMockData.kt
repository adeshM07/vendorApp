package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.feature.materials.presentation.state.MaterialsInventoryItem

object MaterialsInventoryMockData {

    fun catalogItems(): List<MaterialsInventoryItem> = listOf(
        MaterialsInventoryItem(
            id = "inv-brick",
            name = "Red Clay Brick",
            spec = "9\"x3\"x3\" (230x75x75mm) - Single",
            imageRes = R.drawable.ic_material_cement,
            quantity = 2_000,
        ),
        MaterialsInventoryItem(
            id = "inv-cement",
            name = "UltraTech Cement",
            spec = "OPC 53",
            imageRes = R.drawable.ic_material_cement,
            quantity = 0,
        ),
        MaterialsInventoryItem(
            id = "inv-steel",
            name = "TMT Steel Bars",
            spec = "Fe500D",
            imageRes = R.drawable.ic_material_cement,
            quantity = 35,
        ),
        MaterialsInventoryItem(
            id = "inv-aac",
            name = "AAC Blocks",
            spec = "Standard",
            imageRes = R.drawable.ic_material_cement,
            quantity = 850,
        ),
        MaterialsInventoryItem(
            id = "inv-pvc",
            name = "PVC Pipes",
            spec = "Plumbing Grade",
            imageRes = R.drawable.ic_material_cement,
            quantity = 2_000,
        ),
    )
}

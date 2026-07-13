package com.l2b.showcase.screens.materials.presentation.state

import androidx.annotation.DrawableRes

data class MaterialsInventoryItem(
    val id: String,
    val name: String,
    val spec: String,
    @DrawableRes val imageRes: Int,
    val quantity: Int,
    val minQuantity: Int? = null,
) {
    val hasQuantityWarning: Boolean
        get() = minQuantity != null && quantity < minQuantity
}

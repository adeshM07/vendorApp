package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.VendorCategory
import com.l2b.vendor.feature.onboarding.domain.model.description

data class VendorCategorySelectionUiState(
    val selectedCategory: VendorCategory? = null,
) {
    val canContinue: Boolean = selectedCategory != null

    /** Shown below cards; defaults to Materials copy until user selects a category. */
    val categoryDescription: String =
        selectedCategory?.description() ?: VendorCategory.Materials.description()
}

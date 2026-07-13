package com.l2b.showcase.screens.onboarding.presentation.state

import com.l2b.showcase.screens.onboarding.domain.model.VendorCategory
import com.l2b.showcase.screens.onboarding.domain.model.description

data class VendorCategorySelectionForm(
    val selectedCategory: VendorCategory? = null,
) {
    val canContinue: Boolean = selectedCategory != null

    /** Shown below cards; defaults to Materials copy until user selects a category. */
    val categoryDescription: String =
        selectedCategory?.description() ?: VendorCategory.Materials.description()
}

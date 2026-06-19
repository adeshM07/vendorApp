package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.WalkthroughPage

data class OnboardingWalkthroughUiState(
    val pages: List<WalkthroughPage> = emptyList(),
    val currentPageIndex: Int = 0,
) {
    val currentPage: WalkthroughPage?
        get() = pages.getOrNull(currentPageIndex)

    val isLastPage: Boolean
        get() = currentPageIndex >= pages.lastIndex

    val primaryButtonLabel: String
        get() = if (isLastPage) "Get started" else "Next"
}

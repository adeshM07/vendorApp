package com.l2b.vendor.feature.helplegal.presentation.state

data class ReferAndEarnStep(
    val stepNumber: Int,
    val title: String,
    val description: String,
)

data class ReferAndEarnUiState(
    val headline: String,
    val referralCode: String,
    val steps: List<ReferAndEarnStep>,
    val copiedMessage: String? = null,
)

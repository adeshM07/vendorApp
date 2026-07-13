package com.l2b.showcase.screens.helplegal.presentation.state

data class ReferAndEarnStep(
    val stepNumber: Int,
    val title: String,
    val description: String,
)

data class ReferAndEarnForm(
    val headline: String,
    val referralCode: String,
    val steps: List<ReferAndEarnStep>,
    val copiedMessage: String? = null,
)

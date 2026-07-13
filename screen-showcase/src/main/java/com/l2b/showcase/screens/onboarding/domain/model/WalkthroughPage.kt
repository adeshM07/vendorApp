package com.l2b.showcase.screens.onboarding.domain.model

import androidx.annotation.DrawableRes

data class WalkthroughPage(
    @DrawableRes val illustrationRes: Int,
    val title: String,
    val subtitle: String,
    /** 1× mockup width in dp (default matches onboarding screen 3). */
    val illustrationWidthDp: Float = 319f,
    /** 1× mockup height in dp. */
    val illustrationHeightDp: Float = 205.5f,
)

package com.l2b.vendor.core.ui.sheet

import androidx.annotation.DrawableRes

data class OdometerLogEntry(
    val id: String,
    @DrawableRes val thumbnailRes: Int,
    val eventLabel: String,
    val readingValue: String,
    val reason: String? = null,
)

data class OdometerLogDateGroup(
    val dateLabel: String,
    val entries: List<OdometerLogEntry>,
)

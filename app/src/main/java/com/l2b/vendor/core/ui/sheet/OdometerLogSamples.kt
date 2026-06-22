package com.l2b.vendor.core.ui.sheet

import androidx.annotation.DrawableRes
import com.l2b.vendor.app.R

object OdometerLogSamples {
    fun defaultLogGroups(
        @DrawableRes thumbnailRes: Int = R.drawable.ic_site_photo_1,
    ): List<OdometerLogDateGroup> = listOf(
        OdometerLogDateGroup(
            dateLabel = "16 Dec",
            entries = listOf(
                OdometerLogEntry(
                    id = "log-1",
                    thumbnailRes = thumbnailRes,
                    eventLabel = "Start Reading",
                    readingValue = "0910920191",
                ),
                OdometerLogEntry(
                    id = "log-2",
                    thumbnailRes = thumbnailRes,
                    eventLabel = "Pause (08:30am)",
                    readingValue = "0910920191",
                    reason = "Lunch Break (default)",
                ),
                OdometerLogEntry(
                    id = "log-3",
                    thumbnailRes = thumbnailRes,
                    eventLabel = "Resume (16:30pm)",
                    readingValue = "0910920191",
                ),
                OdometerLogEntry(
                    id = "log-4",
                    thumbnailRes = thumbnailRes,
                    eventLabel = "Pause (08:30am)",
                    readingValue = "0910920191",
                    reason = "Day Ended",
                ),
                OdometerLogEntry(
                    id = "log-5",
                    thumbnailRes = thumbnailRes,
                    eventLabel = "Start Reading",
                    readingValue = "0910920191",
                ),
            ),
        ),
    )
}

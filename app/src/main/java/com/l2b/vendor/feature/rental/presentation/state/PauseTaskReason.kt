package com.l2b.vendor.feature.rental.presentation.state

enum class PauseTaskReason(val label: String) {
    LunchBreak("Lunch Break (default)"),
    BreakDown("Break Down"),
    ShiftEnded("Shift Ended"),
    Other("Other"),
    ;

    val requiresPleaseSpecify: Boolean
        get() = this == BreakDown || this == Other
}

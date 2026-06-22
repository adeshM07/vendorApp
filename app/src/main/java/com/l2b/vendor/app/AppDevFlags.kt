package com.l2b.vendor.app

object AppDevFlags {
    /** Set to `true` to re-enable global Quick Booking takeover (FR-VENDOR-012). */
    const val QUICK_BOOKING_TAKEOVER_ENABLED = false

    /**
     * Dev-only: after Home is shown, wait [EXTENSION_REQUEST_DIALOG_DEV_DELAY_MS]
     * then surface the extension request dialog with mock data (FR-VENDOR-019).
     * Set to `false` for production builds.
     */
    const val EXTENSION_REQUEST_DIALOG_DEV_TEST_ENABLED = true

    /** Dev-only delay before showing the extension dialog on Home. */
    const val EXTENSION_REQUEST_DIALOG_DEV_DELAY_MS = 2_000L
}

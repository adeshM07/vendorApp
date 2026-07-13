package com.l2b.vendor.app

object AppDevFlags {
    /**
     * When `true`, app opens with a short splash then Rental Home (skips onboarding).
     * Set to `false` to test the full onboarding flow from splash → language → walkthrough → sign-up.
     */
    const val START_ON_RENTAL_HOME_FOR_TESTING = false

    /**
     * When `true`, app opens with a short splash then Materials Home (skips onboarding).
     * Onboarding graph remains registered; only the entry route is bypassed for dev testing.
     * Set back to `false` to reconnect the full onboarding flow.
     */
    const val START_ON_MATERIALS_HOME_FOR_TESTING = false

    /**
     * When `true`, app opens with a short splash then Operator Home (skips onboarding).
     * Set to `false` to test the full onboarding flow (role selection → operator/vendor paths).
     */
    const val START_ON_OPERATOR_HOME_FOR_TESTING = false

    /** Dev-only default when [START_ON_OPERATOR_HOME_FOR_TESTING] seeds a session with no affiliation. */
    const val OPERATOR_INDEPENDENT_MODE_FOR_TESTING = false

    /** Set to `true` to re-enable global Quick Booking takeover (FR-VENDOR-012). */
    const val QUICK_BOOKING_TAKEOVER_ENABLED = true

    /** Set to `true` to surface Material Delivery request takeover for all rental vendors on Home. */
    const val DELIVERY_REQUEST_TAKEOVER_ENABLED = true

    /**
     * Dev-only: when [START_ON_RENTAL_HOME_FOR_TESTING] is `true`, seed an individual
     * rental vendor session (not a company) so Home reflects solo-vendor flows.
     */
    const val RENTAL_INDIVIDUAL_VENDOR_FOR_TESTING = false

    /** Set to `true` to re-enable Materials vendor urgent-order Quick Booking takeover. */
    const val MATERIALS_QUICK_ORDER_TAKEOVER_ENABLED = true

    /**
     * Dev-only: after Home is shown, wait [EXTENSION_REQUEST_DIALOG_DEV_DELAY_MS]
     * then surface the extension request dialog with mock data (FR-VENDOR-019).
     * Set to `false` for production builds.
     */
    const val EXTENSION_REQUEST_DIALOG_DEV_TEST_ENABLED = true

    /** Dev-only delay before showing the extension dialog on Home. */
    const val EXTENSION_REQUEST_DIALOG_DEV_DELAY_MS = 2_000L
}

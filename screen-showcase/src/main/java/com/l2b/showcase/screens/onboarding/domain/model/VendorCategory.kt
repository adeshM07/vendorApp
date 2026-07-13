package com.l2b.showcase.screens.onboarding.domain.model

enum class VendorCategory {
    Materials,
    Rental,
}

fun VendorCategory.description(): String = when (this) {
    VendorCategory.Materials ->
        "Effortlessly connect with buyers needing bulk materials. Simplify order management, " +
            "streamline transactions, and secure prompt, reliable payments."
    VendorCategory.Rental ->
        "Easily track bookings, manage availability, and receive payments securely and promptly."
}

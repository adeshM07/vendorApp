package com.l2b.showcase.screens.helplegal.data.mock

import com.l2b.showcase.screens.helplegal.domain.model.FaqItem

object FaqMockData {
    fun items(): List<FaqItem> = listOf(
        FaqItem(
            id = "what-is-app",
            question = "What is this app?",
            answer = "L2B is a marketplace that connects construction professionals with " +
                "equipment rental vendors and material suppliers. Vendors list fleet and " +
                "inventory, receive bookings, and manage operations from this app.",
        ),
        FaqItem(
            id = "who-can-use",
            question = "Who can use it?",
            answer = "Registered rental vendors (company or individual), materials vendors, " +
                "and affiliated driver/operators can use L2B after completing onboarding " +
                "and KYC verification.",
        ),
        FaqItem(
            id = "cities",
            question = "Which cities are supported?",
            answer = "L2B is expanding city by city. Supported locations appear during " +
                "booking and fleet setup. Check the app for the latest service areas in your region.",
        ),
        FaqItem(
            id = "rental-includes",
            question = "What's included in equipment rental?",
            answer = "A typical rental includes the machine, agreed rental duration, and any " +
                "add-ons selected at booking such as operator assignment, attachments, or " +
                "delivery. Exact inclusions are shown before you confirm each booking.",
        ),
        FaqItem(
            id = "min-duration",
            question = "What's the minimum rental duration?",
            answer = "Minimum rental duration varies by vendor and machine type. The minimum " +
                "for each listing is displayed on the booking screen before checkout.",
        ),
        FaqItem(
            id = "before-delivery",
            question = "What should I arrange before delivery?",
            answer = "Ensure site access, a safe unloading area, and a reachable contact person " +
                "on site. Confirm delivery timing with the customer and keep your fleet " +
                "status up to date in the app.",
        ),
    )
}

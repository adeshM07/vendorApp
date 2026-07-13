package com.l2b.showcase.screens.helplegal.data.mock

import com.l2b.showcase.screens.helplegal.domain.model.PolicySection

object TermsMockData {
    fun sections(): List<PolicySection> = listOf(
        PolicySection(
            title = "About This App",
            paragraphs = listOf(
                "L2B is a marketplace connecting construction professionals with equipment " +
                    "rental vendors and material suppliers. We facilitate bookings and payments " +
                    "but are not the owners of the equipment or materials listed on the platform.",
            ),
        ),
        PolicySection(
            title = "Registration and Account",
            paragraphs = listOf(
                "You must provide accurate and complete information when creating your account. " +
                    "You are responsible for maintaining the confidentiality of your login " +
                    "credentials. We reserve the right to suspend or delete accounts that violate " +
                    "these terms or applicable law.",
            ),
        ),
        PolicySection(
            title = "Account & Registration",
            paragraphs = listOf(
                "You must provide accurate and complete information when creating your account. " +
                    "You are responsible for maintaining the confidentiality of your login " +
                    "credentials. We reserve the right to suspend or delete accounts that violate " +
                    "these terms or applicable law.",
            ),
        ),
        PolicySection(
            title = "Equipment Rentals",
            paragraphs = listOf(
                "• Machine availability is shown in real time based on vendor fleet status.",
                "• Rental rates and additional charges such as delivery, fuel, and operator fees " +
                    "are set by individual vendors and displayed before you confirm a booking.",
                "• Minimum rental duration and service-level commitments may vary by vendor " +
                    "and equipment type.",
            ),
        ),
    )
}

package com.l2b.showcase.screens.helplegal.data.mock

import com.l2b.showcase.screens.helplegal.domain.model.PolicySection
import com.l2b.showcase.screens.helplegal.domain.model.PolicySubsection

object PoliciesMockData {
    fun sections(): List<PolicySection> = listOf(
        PolicySection(
            title = "Introduction",
            paragraphs = listOf(
                "L2B is a marketplace application that connects construction professionals " +
                    "with equipment rental vendors and material suppliers.",
                "This Privacy Policy explains how we collect, use, and protect your information " +
                    "when you use the L2B mobile application, website, and related services.",
            ),
        ),
        PolicySection(
            title = "What Information We Collect",
            subsections = listOf(
                PolicySubsection(
                    title = "A. Information You Provide Directly",
                    bullets = listOf(
                        "Registration Data: Name, phone number, email, business details, and role.",
                        "Profile Data: Photo, company ID, KYC documents, and fleet or inventory details.",
                        "Booking & Transaction Data: Orders, machine assignments, payments, and invoices.",
                        "Communication Data: Support tickets, chat messages, and call records.",
                        "Payment Data: UPI, bank account, and wallet transaction references.",
                    ),
                ),
                PolicySubsection(
                    title = "B. Information We Collect Automatically",
                    bullets = listOf(
                        "Device Data: Device model, OS version, and unique identifiers.",
                        "Usage Data: Screens visited, features used, and session duration.",
                        "Location Data: GPS (if enabled), IP address, and approximate location for bookings.",
                    ),
                ),
            ),
        ),
    )
}

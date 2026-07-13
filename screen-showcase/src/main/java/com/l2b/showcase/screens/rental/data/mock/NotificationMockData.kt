package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.screens.rental.presentation.state.RentalVendorNotificationForm
import com.l2b.showcase.screens.rental.presentation.state.VendorNotificationAction
import com.l2b.showcase.screens.rental.presentation.state.VendorNotificationBackground
import com.l2b.showcase.screens.rental.presentation.state.VendorNotificationIcon
import com.l2b.showcase.screens.rental.presentation.state.VendorNotificationItem
import com.l2b.showcase.screens.rental.presentation.state.VendorNotificationSection

object NotificationMockData {
    fun notificationHubState() = RentalVendorNotificationForm(
        sections = listOf(
            VendorNotificationSection(
                id = "worker-request",
                title = "Worker request",
                items = listOf(
                    VendorNotificationItem(
                        id = "worker-1",
                        title = "COD Payment Dispute: Order #12345",
                        message = "Payment was not received for this order.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Alert,
                        action = VendorNotificationAction.ViewDetails,
                    ),
                    VendorNotificationItem(
                        id = "worker-2",
                        title = "Materials request | Adesh - Site architect",
                        message = "A material request is awaiting your approval.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Alert,
                        action = VendorNotificationAction.ViewDetails,
                    ),
                ),
            ),
            VendorNotificationSection(
                id = "registration-kyc",
                title = "Registration & KYC",
                items = listOf(
                    VendorNotificationItem(
                        id = "kyc-1",
                        title = "Complete your Registration",
                        message = "Fill in the remaining details to proceed.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Alert,
                    ),
                    VendorNotificationItem(
                        id = "kyc-2",
                        title = "Account Under Review",
                        message = "you'll get access once approved.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Locked,
                        background = VendorNotificationBackground.WarningPink,
                    ),
                ),
            ),
            VendorNotificationSection(
                id = "rentals",
                title = "Rentals",
                items = listOf(
                    VendorNotificationItem(
                        id = "rental-1",
                        title = "Low Wallet Balance",
                        message = "Add money to your wallet to place your next order.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Locked,
                        background = VendorNotificationBackground.WarningYellow,
                    ),
                    VendorNotificationItem(
                        id = "rental-2",
                        title = "Money Added to Wallet",
                        message = "₹XXX has been added successfully.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Locked,
                    ),
                ),
            ),
            VendorNotificationSection(
                id = "marketplace",
                title = "Market Place",
                items = listOf(
                    VendorNotificationItem(
                        id = "market-1",
                        title = "Payment Pending",
                        message = "complete your payment to confirm your booking.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Locked,
                    ),
                    VendorNotificationItem(
                        id = "market-2",
                        title = "Payment Failed",
                        message = "Your payment couldn't be processed. Please try again.",
                        timeAgo = "10 min ago",
                        icon = VendorNotificationIcon.Alert,
                        background = VendorNotificationBackground.WarningPink,
                    ),
                ),
            ),
        ),
    )
}

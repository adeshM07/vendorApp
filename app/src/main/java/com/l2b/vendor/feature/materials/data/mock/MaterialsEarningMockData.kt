package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningMetricCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransaction
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionFilter
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningWithdrawalItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsEarningTransactionType
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHealthVendorProgress
import com.l2b.vendor.feature.materials.presentation.state.MaterialsVendorEarningUiState

object MaterialsEarningMockData {

    fun uiState(): MaterialsVendorEarningUiState = MaterialsVendorEarningUiState(
        walletBalance = "₹ 6,000",
        netRevenue = "₹ 1,00,000",
        metricCards = listOf(
            MaterialsEarningMetricCard(
                label = "Gross Revenue",
                value = "₹ 2,00,000",
                trendLabel = "+14% Last Months",
                trendPositive = true,
            ),
            MaterialsEarningMetricCard(
                label = "Deduction",
                value = "₹ 1,00,000",
                trendLabel = "-12% Last Months",
                trendPositive = false,
            ),
            MaterialsEarningMetricCard(
                label = "Taxation",
                value = "₹ 2,00,000",
                trendLabel = "+14% Last Months",
                trendPositive = true,
            ),
            MaterialsEarningMetricCard(
                label = "Penalties",
                value = "₹ 1,00,000",
                trendLabel = "-12% Last Months",
                trendPositive = false,
            ),
        ),
        healthVendorProgress = MaterialsHealthVendorProgress(
            title = "Unlock Health Vendor Status",
            subtitle = "Complete 3 more orders to reach the Health Vendor category.",
            currentCount = 9,
            targetCount = 10,
            progressFraction = 0.48f,
            progressPercentLabel = "48%",
        ),
        recentWithdrawals = listOf(
            MaterialsEarningWithdrawalItem(
                id = "w-1",
                bankName = "HDFC Bank",
                timestamp = "10 nov 25, 12.30 PM",
                amount = "₹ 1,200",
                isCredit = true,
            ),
            MaterialsEarningWithdrawalItem(
                id = "w-2",
                bankName = "HDFC Bank",
                timestamp = "10 nov 25, 12.30 PM",
                amount = "₹ 2,000",
                isCredit = false,
            ),
            MaterialsEarningWithdrawalItem(
                id = "w-3",
                bankName = "HDFC Bank",
                timestamp = "10 nov 25, 12.30 PM",
                amount = "₹ 2,000",
                isCredit = false,
            ),
        ),
        transactions = listOf(
            MaterialsEarningTransaction(
                id = "t-1",
                type = MaterialsEarningTransactionType.Earning,
                title = "Order Earnings",
                subtitle = "Order #ORD12345",
                amount = "₹ 1,200",
                timestamp = "2 nov, 12:30 PM",
            ),
            MaterialsEarningTransaction(
                id = "t-2",
                type = MaterialsEarningTransactionType.Penalty,
                title = "Late Delivery Penalty",
                subtitle = "Order #ORD12340",
                amount = "₹ 500",
                timestamp = "1 nov, 12:30 PM",
            ),
            MaterialsEarningTransaction(
                id = "t-3",
                type = MaterialsEarningTransactionType.Withdrawal,
                title = "Withdrawal Request",
                subtitle = "HDFC Bank",
                amount = "₹ 2,000",
                timestamp = "30 oct, 12:30 PM",
            ),
            MaterialsEarningTransaction(
                id = "t-4",
                type = MaterialsEarningTransactionType.Earning,
                title = "Order Earnings",
                subtitle = "Order #ORD12312",
                amount = "₹ 3,400",
                timestamp = "28 oct, 9:15 AM",
            ),
            MaterialsEarningTransaction(
                id = "t-5",
                type = MaterialsEarningTransactionType.Withdrawal,
                title = "HDFC Bank",
                subtitle = "Withdrawal processed",
                amount = "₹ 2,000",
                timestamp = "10 nov 25, 12.30 PM",
            ),
            MaterialsEarningTransaction(
                id = "t-6",
                type = MaterialsEarningTransactionType.Penalty,
                title = "SLA Penalty",
                subtitle = "Order #ORD12298",
                amount = "₹ 300",
                timestamp = "8 nov, 4:45 PM",
            ),
        ),
    )
}

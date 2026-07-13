package com.l2b.showcase.screens.materials.data.mock

import com.l2b.showcase.screens.materials.presentation.state.MaterialsEarningMetricCard
import com.l2b.showcase.screens.materials.presentation.state.MaterialsEarningWithdrawalItem
import com.l2b.showcase.screens.materials.presentation.state.MaterialsHealthVendorProgress
import com.l2b.showcase.screens.materials.presentation.state.MaterialsVendorEarningForm

object MaterialsEarningMockData {

    fun uiState(): MaterialsVendorEarningForm = MaterialsVendorEarningForm(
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
    )
}

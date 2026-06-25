package com.l2b.vendor.feature.materials.presentation.state

data class MaterialsEarningMetricCard(
    val label: String,
    val value: String,
    val trendLabel: String,
    val trendPositive: Boolean,
)

data class MaterialsHealthVendorProgress(
    val title: String,
    val subtitle: String,
    val currentCount: Int,
    val targetCount: Int,
    val progressFraction: Float,
    val progressPercentLabel: String,
)

data class MaterialsEarningWithdrawalItem(
    val id: String,
    val bankName: String,
    val timestamp: String,
    val amount: String,
    val isCredit: Boolean,
)

data class MaterialsVendorEarningUiState(
    val walletBalance: String = "₹ 0",
    val netRevenue: String = "₹ 0",
    val metricCards: List<MaterialsEarningMetricCard> = emptyList(),
    val healthVendorProgress: MaterialsHealthVendorProgress = MaterialsHealthVendorProgress(
        title = "",
        subtitle = "",
        currentCount = 0,
        targetCount = 0,
        progressFraction = 0f,
        progressPercentLabel = "0%",
    ),
    val recentWithdrawals: List<MaterialsEarningWithdrawalItem> = emptyList(),
)

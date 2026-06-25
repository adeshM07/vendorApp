package com.l2b.vendor.feature.rental.presentation.state

data class EarningIncentiveProgress(
    val title: String,
    val subtitle: String,
    val currentCount: Int,
    val targetCount: Int,
    val progressFraction: Float,
    val progressPercentLabel: String,
)

data class EarningPerformanceStat(
    val label: String,
    val value: String,
    val trendLabel: String,
    val trendPositive: Boolean,
)

enum class EarningIncentiveGuideIcon {
    Share,
    Link,
    Team,
}

/** Wallet quick actions on Earning & Incentive — operator is withdraw-only (FR-DRV-017). */
enum class EarningWalletQuickActionsMode {
    /** Rental vendor: Withdraw, Transfer, Add Money. */
    RentalVendorFull,
    /** Driver/Operator: Withdraw only. */
    OperatorWithdrawOnly,
}

data class EarningIncentiveGuideStep(
    val text: String,
    val icon: EarningIncentiveGuideIcon,
)

data class RentalVendorEarningIncentiveUiState(
    val walletBalance: String = "₹ 0",
    val incentiveAmount: String = "₹ 0",
    val incentiveProgress: EarningIncentiveProgress = EarningIncentiveProgress(
        title = "",
        subtitle = "",
        currentCount = 0,
        targetCount = 0,
        progressFraction = 0f,
        progressPercentLabel = "0%",
    ),
    val orderStat: EarningPerformanceStat = EarningPerformanceStat(
        label = "Order",
        value = "0",
        trendLabel = "",
        trendPositive = true,
    ),
    val saleStat: EarningPerformanceStat = EarningPerformanceStat(
        label = "Sale",
        value = "₹ 0",
        trendLabel = "",
        trendPositive = true,
    ),
    val incentiveGuideSteps: List<EarningIncentiveGuideStep> = emptyList(),
)

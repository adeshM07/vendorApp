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

enum class MaterialsEarningTransactionType {
    Earning,
    Withdrawal,
    Penalty,
}

enum class MaterialsEarningTransactionFilter(val label: String) {
    All("All"),
    Earnings("Earnings"),
    Withdrawals("Withdrawals"),
    Penalties("Penalties"),
    ;

    val historyScreenTitle: String
        get() = when (this) {
            Penalties -> "Penalty"
            else -> label
        }

    val historySectionTitle: String
        get() = when (this) {
            All -> "All Transactions"
            Earnings -> "Earnings History"
            Withdrawals -> "Withdrawals History"
            Penalties -> "Penalty History"
        }

    fun matches(type: MaterialsEarningTransactionType): Boolean = when (this) {
        All -> true
        Earnings -> type == MaterialsEarningTransactionType.Earning
        Withdrawals -> type == MaterialsEarningTransactionType.Withdrawal
        Penalties -> type == MaterialsEarningTransactionType.Penalty
    }
}

data class MaterialsPenaltyHistoryItem(
    val id: String,
    val title: String,
    val amount: String,
    val date: String,
    val orderId: String,
    val reason: String,
)

data class MaterialsEarningTransaction(
    val id: String,
    val type: MaterialsEarningTransactionType,
    val title: String,
    val subtitle: String,
    val amount: String,
    val timestamp: String,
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
    val transactions: List<MaterialsEarningTransaction> = emptyList(),
)

package com.l2b.vendor.feature.rental.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.l2b.vendor.feature.rental.presentation.state.EarningIncentiveGuideIcon
import com.l2b.vendor.feature.rental.presentation.state.EarningIncentiveGuideStep
import com.l2b.vendor.feature.rental.presentation.state.EarningIncentiveProgress
import com.l2b.vendor.feature.rental.presentation.state.EarningPerformanceStat
import com.l2b.vendor.feature.rental.presentation.state.RentalVendorEarningIncentiveUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class RentalVendorEarningIncentiveViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(mockEarningIncentiveState())
    val uiState: StateFlow<RentalVendorEarningIncentiveUiState> = _uiState.asStateFlow()

    private fun mockEarningIncentiveState() = RentalVendorEarningIncentiveUiState(
        walletBalance = "₹ 6,00,000",
        incentiveAmount = "₹ 1,000",
        incentiveProgress = EarningIncentiveProgress(
            title = "Grab ₹100 extra! Just finish 10 orders.",
            subtitle = "Don't just earn—earn extra. Grab a ₹100 bonus today!",
            currentCount = 9,
            targetCount = 10,
            progressFraction = 0.48f,
            progressPercentLabel = "48%",
        ),
        orderStat = EarningPerformanceStat(
            label = "Order",
            value = "1223",
            trendLabel = "+14% Last Months",
            trendPositive = true,
        ),
        saleStat = EarningPerformanceStat(
            label = "Sale",
            value = "₹ 1,00,000",
            trendLabel = "-12% Last Months",
            trendPositive = false,
        ),
        incentiveGuideSteps = listOf(
            EarningIncentiveGuideStep(
                text = "Share your team invite code.",
                icon = EarningIncentiveGuideIcon.Share,
            ),
            EarningIncentiveGuideStep(
                text = "They'll use this code to pair your profile.",
                icon = EarningIncentiveGuideIcon.Link,
            ),
            EarningIncentiveGuideStep(
                text = "Then you both can use L2B as a team.",
                icon = EarningIncentiveGuideIcon.Team,
            ),
            EarningIncentiveGuideStep(
                text = "They'll use this code to pair your profile.",
                icon = EarningIncentiveGuideIcon.Link,
            ),
            EarningIncentiveGuideStep(
                text = "Then you both can use L2B as a team.",
                icon = EarningIncentiveGuideIcon.Team,
            ),
        ),
    )
}

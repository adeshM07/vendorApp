package com.l2b.showcase.screens.helplegal.data.mock

import com.l2b.showcase.screens.helplegal.presentation.state.ReferAndEarnStep

object ReferAndEarnMockData {
    const val REFERRAL_CODE = "4JYFFQ"
    const val REWARD_AMOUNT_LABEL = "₹200"
    const val HEADLINE = "Refer freinds and earn ₹200 cashback instantly."
    const val SHARE_MESSAGE =
        "Join L2B using my referral code $REFERRAL_CODE and start managing machines, jobs, and earnings. Download the app today!"

    fun steps(): List<ReferAndEarnStep> = listOf(
        ReferAndEarnStep(
            stepNumber = 1,
            title = "Share Your Code",
            description = "Send your unique referral code or link to friends on WhatsApp, SMS, or social media.",
        ),
        ReferAndEarnStep(
            stepNumber = 2,
            title = "Friend Signs Up",
            description = "Your friend downloads the L2B app and completes signup using your referral code.",
        ),
        ReferAndEarnStep(
            stepNumber = 3,
            title = "Earn Your Reward",
            description = "Once their account is verified, you instantly earn ₹200 cashback in your wallet.",
        ),
    )
}

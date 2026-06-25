package com.l2b.vendor.feature.rental.data.mock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Handyman
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material.icons.outlined.Settings
import com.l2b.vendor.core.ui.drawer.ProfileMenuItem

object OperatorProfileMenuMockData {
    fun menuItems(
        onAccountClick: () -> Unit = {},
        onKycClick: () -> Unit = {},
        onYourSkillsClick: () -> Unit = {},
        onEarningsClick: () -> Unit = {},
        showEarnings: Boolean = false,
        onSettingsClick: () -> Unit = {},
        onLanguageClick: () -> Unit = {},
        onHelpClick: () -> Unit = {},
        onReferClick: () -> Unit = {},
        onPoliciesClick: () -> Unit = {},
        onTermsClick: () -> Unit = {},
        onFaqClick: () -> Unit = {},
    ): List<ProfileMenuItem> = buildList {
        add(ProfileMenuItem("Account", Icons.Outlined.Person, onClick = onAccountClick))
        add(ProfileMenuItem("KYC", Icons.Outlined.Badge, onClick = onKycClick))
        add(ProfileMenuItem("Your Skills", Icons.Outlined.Handyman, onClick = onYourSkillsClick))
        if (showEarnings) {
            add(ProfileMenuItem("Earnings", Icons.Outlined.AccountBalanceWallet, onClick = onEarningsClick))
        }
        add(ProfileMenuItem("Help", Icons.Outlined.HelpOutline, onClick = onHelpClick))
        add(ProfileMenuItem("Language", Icons.Outlined.Language, onClick = onLanguageClick))
        add(ProfileMenuItem("Refer & Earn", Icons.Outlined.CardGiftcard, onClick = onReferClick))
        add(ProfileMenuItem("FAQ", Icons.Outlined.QuestionAnswer, onClick = onFaqClick))
        add(ProfileMenuItem("Terms & Services", Icons.Outlined.Description, onClick = onTermsClick))
        add(ProfileMenuItem("Policies", Icons.Outlined.Policy, onClick = onPoliciesClick))
        add(ProfileMenuItem("Settings", Icons.Outlined.Settings, onClick = onSettingsClick))
    }
}

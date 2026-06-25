package com.l2b.vendor.feature.rental.data.mock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material.icons.outlined.Settings
import com.l2b.vendor.core.ui.drawer.ProfileMenuItem

object ProfileMenuMockData {
    fun menuItems(
        onAccountClick: () -> Unit = {},
        onKycClick: () -> Unit = {},
        onYourMachinesClick: () -> Unit = {},
        onSettingsClick: () -> Unit = {},
        onLanguageClick: () -> Unit = {},
        onHelpClick: () -> Unit = {},
        onReferClick: () -> Unit = {},
        onManageTeamClick: () -> Unit = {},
        onPoliciesClick: () -> Unit = {},
        onTermsClick: () -> Unit = {},
        onFaqClick: () -> Unit = {},
        onItemClick: (String) -> Unit = {},
    ): List<ProfileMenuItem> = listOf(
        ProfileMenuItem("Account", Icons.Outlined.Person, onClick = onAccountClick),
        ProfileMenuItem("KYC", Icons.Outlined.Badge, onClick = onKycClick),
        ProfileMenuItem("Your machines", Icons.Outlined.LocalShipping, onClick = onYourMachinesClick),
        ProfileMenuItem("Manage team", Icons.Outlined.Groups, onClick = onManageTeamClick),
        ProfileMenuItem("Help", Icons.Outlined.HelpOutline, onClick = onHelpClick),
        ProfileMenuItem("Language", Icons.Outlined.Language, onClick = onLanguageClick),
        ProfileMenuItem("Refer & Earn", Icons.Outlined.CardGiftcard, onClick = onReferClick),
        ProfileMenuItem("FAQ", Icons.Outlined.QuestionAnswer, onClick = onFaqClick),
        ProfileMenuItem("Terms & Services", Icons.Outlined.Description, onClick = onTermsClick),
        ProfileMenuItem("Policies", Icons.Outlined.Policy, onClick = onPoliciesClick),
        ProfileMenuItem("Settings", Icons.Outlined.Settings, onClick = onSettingsClick),
    )
}

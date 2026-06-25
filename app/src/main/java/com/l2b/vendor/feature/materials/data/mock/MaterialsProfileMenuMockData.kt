package com.l2b.vendor.feature.materials.data.mock

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.QuestionAnswer
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Settings
import com.l2b.vendor.core.ui.drawer.ProfileMenuItem

object MaterialsProfileMenuMockData {

    fun menuItems(
        onAccountClick: () -> Unit = {},
        onKycClick: () -> Unit = {},
        onInventoryClick: () -> Unit = {},
        onTaxationClick: () -> Unit = {},
        onHelpClick: () -> Unit = {},
        onLanguageClick: () -> Unit = {},
        onReferClick: () -> Unit = {},
        onFaqClick: () -> Unit = {},
        onTermsClick: () -> Unit = {},
        onPoliciesClick: () -> Unit = {},
        onSettingsClick: () -> Unit = {},
    ): List<ProfileMenuItem> = listOf(
        ProfileMenuItem("Account", Icons.Outlined.Person, onClick = onAccountClick),
        ProfileMenuItem("KYC", Icons.Outlined.Badge, onClick = onKycClick),
        ProfileMenuItem("Your Inventory", Icons.Outlined.Inventory2, onClick = onInventoryClick),
        ProfileMenuItem("Taxation", Icons.Outlined.ReceiptLong, onClick = onTaxationClick),
        ProfileMenuItem("Help", Icons.Outlined.HelpOutline, onClick = onHelpClick),
        ProfileMenuItem("Language", Icons.Outlined.Language, onClick = onLanguageClick),
        ProfileMenuItem("Refer & Earn", Icons.Outlined.CardGiftcard, onClick = onReferClick),
        ProfileMenuItem("FAQ", Icons.Outlined.QuestionAnswer, onClick = onFaqClick),
        ProfileMenuItem("Terms & Services", Icons.Outlined.Description, onClick = onTermsClick),
        ProfileMenuItem("Policies", Icons.Outlined.Policy, onClick = onPoliciesClick),
        ProfileMenuItem("Settings", Icons.Outlined.Settings, onClick = onSettingsClick),
    )
}

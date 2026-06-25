package com.l2b.vendor.feature.onboarding.presentation.state

import android.util.Patterns

data class OperatorTellUsAboutYourselfUiState(
    val name: String = "",
    val email: String = "",
    val hasProfilePhoto: Boolean = false,
    val hasTpiDocument: Boolean = false,
    val isAssociatedWithCompany: Boolean = false,
    val companyId: String = "",
    val companyIdError: String? = null,
) {
    private val hasRequiredProfileFields: Boolean
        get() = name.isNotBlank() &&
            email.isNotBlank() &&
            Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() &&
            hasProfilePhoto &&
            hasTpiDocument

    val canContinue: Boolean
        get() {
            if (!hasRequiredProfileFields) return false
            // Independent L2B operator — checkbox unchecked; company ID not required.
            if (!isAssociatedWithCompany) return true
            // Under Vendor — valid company ID required when associated.
            return companyId.isNotBlank() && companyIdError == null
        }
}

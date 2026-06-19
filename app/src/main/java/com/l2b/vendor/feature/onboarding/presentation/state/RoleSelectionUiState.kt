package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.UserRole

data class RoleSelectionUiState(
    val showPostOtpDialog: Boolean = true,
    val selectedRole: UserRole? = null,
) {
    val canContinue: Boolean
        get() = selectedRole != null && !showPostOtpDialog
}

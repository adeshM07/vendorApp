package com.l2b.showcase.screens.onboarding.presentation.state

import com.l2b.showcase.screens.onboarding.domain.model.UserRole

data class RoleSelectionForm(
    val showPostOtpDialog: Boolean = true,
    val selectedRole: UserRole? = null,
) {
    val canContinue: Boolean
        get() = selectedRole != null && !showPostOtpDialog
}

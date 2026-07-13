package com.l2b.vendor.feature.onboarding.presentation.state



import android.util.Patterns

import com.l2b.vendor.feature.onboarding.domain.model.CompanyType



data class MaterialsVendorTellUsAboutYourselfUiState(

    val name: String = "",

    val email: String = "",

    val hasProfilePhoto: Boolean = false,

    val companyType: CompanyType? = null,

    val companyTypeMenuExpanded: Boolean = false,

    val showKycPromptDialog: Boolean = false,

) {

    val canContinue: Boolean

        get() = name.isNotBlank() &&

            email.isNotBlank() &&

            Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() &&

            hasProfilePhoto &&

            companyType != null

}



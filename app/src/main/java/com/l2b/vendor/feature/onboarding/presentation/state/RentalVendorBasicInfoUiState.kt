package com.l2b.vendor.feature.onboarding.presentation.state

import com.l2b.vendor.feature.onboarding.domain.model.CompanyType
import com.l2b.vendor.feature.onboarding.domain.model.VendorRegistrationType

data class RentalVendorBasicInfoUiState(
    val hasProfilePhoto: Boolean = false,
    val name: String = "",
    val email: String = "",
    val registrationType: VendorRegistrationType? = null,
    val companyType: CompanyType? = null,
    val machineCount: Int? = null,
    val registrationTypeMenuExpanded: Boolean = false,
    val companyTypeMenuExpanded: Boolean = false,
    val machineCountMenuExpanded: Boolean = false,
) {
    val isCompany: Boolean = registrationType == VendorRegistrationType.YesCompany

    val maxMachineCount: Int = if (isCompany) 50 else 5

    val machineCountOptions: List<Int> = (1..maxMachineCount).toList()

    val canContinue: Boolean
        get() {
            if (name.isBlank() || email.isBlank()) return false
            if (registrationType == null || machineCount == null) return false
            if (isCompany && companyType == null) return false
            return true
        }
}

package com.l2b.vendor.feature.onboarding.presentation.state



import com.l2b.vendor.feature.onboarding.domain.model.CompanyType

import com.l2b.vendor.feature.onboarding.domain.model.VendorRegistrationType



enum class RentalBasicInfoStep {

    ProfilePhoto,

    Name,

    Email,

    RegistrationType,

    CompanyType,

    MachineCount,

}



data class RentalVendorBasicInfoUiState(

    val currentStep: RentalBasicInfoStep = RentalBasicInfoStep.Name,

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



    /** Profile photo deferred — will be appended as the last step later. */

    val visibleSteps: List<RentalBasicInfoStep>

        get() = buildList {

            add(RentalBasicInfoStep.Name)

            add(RentalBasicInfoStep.Email)

            add(RentalBasicInfoStep.RegistrationType)

            if (isCompany) add(RentalBasicInfoStep.CompanyType)

            add(RentalBasicInfoStep.MachineCount)

        }



    val totalSteps: Int

        get() = visibleSteps.size



    val currentStepIndex: Int

        get() = visibleSteps.indexOf(currentStep).let { if (it < 0) 1 else it + 1 }



    val stepProgress: Float

        get() = currentStepIndex.toFloat() / totalSteps



    val isLastStep: Boolean

        get() = currentStep == visibleSteps.lastOrNull()



    val canAdvance: Boolean

        get() = when (currentStep) {

            RentalBasicInfoStep.ProfilePhoto -> hasProfilePhoto

            RentalBasicInfoStep.Name -> name.isNotBlank()

            RentalBasicInfoStep.Email -> email.isNotBlank()

            RentalBasicInfoStep.RegistrationType -> registrationType != null

            RentalBasicInfoStep.CompanyType -> companyType != null

            RentalBasicInfoStep.MachineCount -> machineCount != null

        }



    val canContinue: Boolean

        get() {

            if (name.isBlank() || email.isBlank()) return false

            if (registrationType == null || machineCount == null) return false

            if (isCompany && companyType == null) return false

            return true

        }



    fun withValidCurrentStep(): RentalVendorBasicInfoUiState {

        if (currentStep in visibleSteps) return this

        val fallback = when {

            !isCompany && currentStep == RentalBasicInfoStep.CompanyType ->

                RentalBasicInfoStep.MachineCount

            currentStep == RentalBasicInfoStep.ProfilePhoto ->

                visibleSteps.lastOrNull() ?: RentalBasicInfoStep.Name

            else -> visibleSteps.firstOrNull() ?: RentalBasicInfoStep.Name

        }

        return copy(currentStep = fallback)

    }

}



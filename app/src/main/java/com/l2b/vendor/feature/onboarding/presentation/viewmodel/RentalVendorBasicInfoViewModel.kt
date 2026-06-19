package com.l2b.vendor.feature.onboarding.presentation.viewmodel



import androidx.lifecycle.ViewModel

import com.l2b.vendor.feature.onboarding.domain.model.CompanyType

import com.l2b.vendor.feature.onboarding.domain.model.VendorRegistrationType

import com.l2b.vendor.feature.onboarding.presentation.state.RentalBasicInfoStep

import com.l2b.vendor.feature.onboarding.presentation.state.RentalVendorBasicInfoUiState

import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow

import kotlinx.coroutines.flow.StateFlow

import kotlinx.coroutines.flow.asStateFlow

import kotlinx.coroutines.flow.update

import javax.inject.Inject



@HiltViewModel

class RentalVendorBasicInfoViewModel @Inject constructor() : ViewModel() {



    private val _uiState = MutableStateFlow(RentalVendorBasicInfoUiState())

    val uiState: StateFlow<RentalVendorBasicInfoUiState> = _uiState.asStateFlow()



    fun onProfilePhotoCaptured() {

        _uiState.update { it.copy(hasProfilePhoto = true) }

    }



    fun onNameChange(value: String) {

        _uiState.update { it.copy(name = value) }

    }



    fun onEmailChange(value: String) {

        _uiState.update { it.copy(email = value) }

    }



    fun onRegistrationTypeMenuExpandedChange(expanded: Boolean) {

        _uiState.update {

            it.copy(

                registrationTypeMenuExpanded = expanded,

                companyTypeMenuExpanded = false,

                machineCountMenuExpanded = false,

            )

        }

    }



    fun onRegistrationTypeSelected(type: VendorRegistrationType) {

        _uiState.update {

            it.copy(

                registrationType = type,

                registrationTypeMenuExpanded = false,

                companyType = if (type == VendorRegistrationType.YesCompany) it.companyType else null,

                machineCount = it.machineCount?.coerceIn(

                    1,

                    if (type == VendorRegistrationType.YesCompany) 50 else 5,

                ),

            ).withValidCurrentStep()

        }

    }



    fun onCompanyTypeMenuExpandedChange(expanded: Boolean) {

        _uiState.update {

            it.copy(

                companyTypeMenuExpanded = expanded,

                registrationTypeMenuExpanded = false,

                machineCountMenuExpanded = false,

            )

        }

    }



    fun onCompanyTypeSelected(type: CompanyType) {

        _uiState.update {

            it.copy(companyType = type, companyTypeMenuExpanded = false)

        }

    }



    fun onMachineCountMenuExpandedChange(expanded: Boolean) {

        _uiState.update {

            it.copy(

                machineCountMenuExpanded = expanded,

                registrationTypeMenuExpanded = false,

                companyTypeMenuExpanded = false,

            )

        }

    }



    fun onMachineCountSelected(count: Int) {

        _uiState.update {

            it.copy(machineCount = count, machineCountMenuExpanded = false)

        }

    }



    fun onNext(onContinue: (Int, Boolean) -> Unit) {
        val state = _uiState.value
        if (!state.canAdvance) return

        if (state.isLastStep) {
            if (!state.canContinue) return
            val machineCount = state.machineCount ?: return
            onContinue(machineCount, state.isCompany)
            return
        }



        val steps = state.visibleSteps

        val nextStep = steps[steps.indexOf(state.currentStep) + 1]

        _uiState.update {

            it.copy(

                currentStep = nextStep,

                registrationTypeMenuExpanded = false,

                companyTypeMenuExpanded = false,

                machineCountMenuExpanded = false,

            )

        }

    }



    fun onWizardBack(onNavigateBack: () -> Unit) {

        val state = _uiState.value

        val steps = state.visibleSteps

        val currentIndex = steps.indexOf(state.currentStep)



        if (currentIndex <= 0) {

            onNavigateBack()

            return

        }



        _uiState.update {

            it.copy(

                currentStep = steps[currentIndex - 1],

                registrationTypeMenuExpanded = false,

                companyTypeMenuExpanded = false,

                machineCountMenuExpanded = false,

            )

        }

    }



    fun onContinue(onSuccess: (Int, Boolean) -> Unit) {
        onNext(onSuccess)
    }

}



package com.l2b.vendor.feature.onboarding.data.session

import com.l2b.vendor.feature.onboarding.domain.model.CompanyType
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MaterialsOnboardingSession @Inject constructor() {

    var name: String = ""
        private set

    var email: String = ""
        private set

    var hasProfilePhoto: Boolean = false
        private set

    var companyType: CompanyType? = null
        private set

    fun saveTellUsAboutYourself(
        name: String,
        email: String,
        hasProfilePhoto: Boolean,
        companyType: CompanyType,
    ) {
        this.name = name.trim()
        this.email = email.trim()
        this.hasProfilePhoto = hasProfilePhoto
        this.companyType = companyType
    }

    fun saveKyc(
        aadharNumber: String,
        panNumber: String,
        companyGstNumber: String,
        bankName: String,
        bankBranchName: String,
        ifscCode: String,
        bankLinkedMobile: String,
        upiId: String,
    ) {
        this.aadharNumber = aadharNumber
        this.panNumber = panNumber
        this.companyGstNumber = companyGstNumber
        this.bankName = bankName
        this.bankBranchName = bankBranchName
        this.ifscCode = ifscCode
        this.bankLinkedMobile = bankLinkedMobile
        this.upiId = upiId
    }

    var aadharNumber: String = ""
        private set

    var panNumber: String = ""
        private set

    var companyGstNumber: String = ""
        private set

    var bankName: String = ""
        private set

    var bankBranchName: String = ""
        private set

    var ifscCode: String = ""
        private set

    var bankLinkedMobile: String = ""
        private set

    var upiId: String = ""
        private set

    var isOnboardingComplete: Boolean = false
        private set

    var isKycSkipped: Boolean = false
        private set

    fun markKycSkipped() {
        isKycSkipped = true
    }

    fun markKycCompleted() {
        isKycSkipped = false
    }

    fun markOnboardingComplete() {
        isOnboardingComplete = true
    }

    fun clear() {
        name = ""
        email = ""
        hasProfilePhoto = false
        companyType = null
        aadharNumber = ""
        panNumber = ""
        companyGstNumber = ""
        bankName = ""
        bankBranchName = ""
        ifscCode = ""
        bankLinkedMobile = ""
        upiId = ""
        isOnboardingComplete = false
        isKycSkipped = false
    }
}

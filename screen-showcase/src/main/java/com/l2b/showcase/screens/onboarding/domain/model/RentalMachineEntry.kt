package com.l2b.showcase.screens.onboarding.domain.model

data class RentalMachineEntry(
    val machineryName: String? = null,
    val machineryCapacity: String? = null,
    val machineryVariant: String? = null,
    val registrationSerialNo: String = "",
    val hasRcDocument: Boolean = false,
    val hasInsuranceDocument: Boolean = false,
    val hasTpiCertificate: Boolean = false,
) {
    val isComplete: Boolean
        get() = !machineryName.isNullOrBlank() &&
            !machineryCapacity.isNullOrBlank() &&
            !machineryVariant.isNullOrBlank() &&
            registrationSerialNo.isNotBlank() &&
            hasRcDocument &&
            hasInsuranceDocument &&
            hasTpiCertificate
}

object MachineryCatalog {
    val machineryNames = listOf(
        "Excavator",
        "Tipper",
        "Truck",
        "Bulldozer",
        "Crane",
    )

    val capacities = listOf(
        "10 Tonnes",
        "20 Tonnes",
        "40 Tonnes",
        "6 Wheel",
        "10-12 FT",
    )

    val variants = listOf(
        "14-16 ft",
        "Small",
        "Medium",
        "Large",
        "Standard",
    )
}

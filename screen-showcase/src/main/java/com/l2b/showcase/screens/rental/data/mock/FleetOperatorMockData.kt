package com.l2b.showcase.screens.rental.data.mock

import com.l2b.showcase.R
import com.l2b.showcase.screens.rental.presentation.state.FleetOperatorMachineQualification
import com.l2b.showcase.screens.rental.presentation.state.FleetVendorOperator

object FleetOperatorMockData {
    private val sharedQualifications = listOf(
        FleetOperatorMachineQualification(
            machineName = "Bulldozer",
            capacity = "10 tone",
            assignmentTag = "Secondary Machine",
        ),
        FleetOperatorMachineQualification(
            machineName = "Bulldozer",
            capacity = "30 tone",
        ),
        FleetOperatorMachineQualification(
            machineName = "Bulldozer",
            capacity = "45 tone",
        ),
        FleetOperatorMachineQualification(
            machineName = "Low Bed Trailers",
            capacity = "20 Ft",
        ),
        FleetOperatorMachineQualification(
            machineName = "Mobile Crane",
            capacity = "Up to 12 Tones",
        ),
    )

    fun vendorOperators(): List<FleetVendorOperator> = listOf(
        FleetVendorOperator(
            id = "op-adesh",
            index = 1,
            name = "Adesh Mendekar (Me)",
            completedOrders = 10,
            photoRes = R.drawable.ic_vendor_profile_photo,
            qualifications = sharedQualifications,
        ),
        FleetVendorOperator(
            id = "op-samadhan",
            index = 2,
            name = "Samadhan K",
            phoneNumber = "+91 9898989898",
            completedOrders = 10,
            photoRes = R.drawable.ic_vendor_profile_photo,
            qualifications = listOf(
                FleetOperatorMachineQualification(
                    machineName = "Bulldozer",
                    capacity = "10 tone",
                    assignmentTag = "Primary Machine",
                ),
                FleetOperatorMachineQualification(
                    machineName = "Bulldozer",
                    capacity = "30 tone",
                    assignmentTag = "Secondary Machine",
                ),
                FleetOperatorMachineQualification(
                    machineName = "Bulldozer",
                    capacity = "45 tone",
                    assignmentTag = "Tertiary Machine",
                ),
                FleetOperatorMachineQualification(
                    machineName = "Low Bed Trailers",
                    capacity = "20 Ft",
                ),
                FleetOperatorMachineQualification(
                    machineName = "Mobile Crane",
                    capacity = "Up to 12 Tones",
                ),
            ),
        ),
        FleetVendorOperator(
            id = "op-shruti",
            index = 3,
            name = "Shruti Sheel",
            phoneNumber = "+91 9876543210",
            completedOrders = 8,
            photoRes = R.drawable.ic_vendor_profile_photo,
            qualifications = sharedQualifications,
        ),
    )
}

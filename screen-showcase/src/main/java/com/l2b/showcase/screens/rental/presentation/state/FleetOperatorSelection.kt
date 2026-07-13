package com.l2b.showcase.screens.rental.presentation.state

import androidx.annotation.DrawableRes

data class FleetOperatorMachineQualification(
    val machineName: String,
    val capacity: String,
    val assignmentTag: String? = null,
)

data class FleetVendorOperator(
    val id: String,
    val index: Int,
    val name: String,
    val phoneNumber: String? = null,
    val completedOrders: Int,
    @DrawableRes val photoRes: Int,
    val qualifications: List<FleetOperatorMachineQualification>,
)

data class FleetOperatorSelectionSheetState(
    val machineId: String,
    val rowLabel: String,
    val operators: List<FleetVendorOperator>,
    val selectedOperatorId: String? = null,
)

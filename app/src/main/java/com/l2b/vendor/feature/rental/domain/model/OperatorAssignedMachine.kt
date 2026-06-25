package com.l2b.vendor.feature.rental.domain.model

data class OperatorAssignedMachine(
    val id: String,
    val contactId: String,
    val machineType: String,
    val priority: TeamMachinePriority?,
    val capacity: String,
    val dlNumber: String,
)

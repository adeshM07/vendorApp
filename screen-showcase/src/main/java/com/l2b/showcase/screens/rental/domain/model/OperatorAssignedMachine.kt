package com.l2b.showcase.screens.rental.domain.model

data class OperatorAssignedMachine(
    val id: String,
    val contactId: String,
    val machineType: String,
    val priority: TeamMachinePriority?,
    val capacity: String,
    val dlNumber: String,
)

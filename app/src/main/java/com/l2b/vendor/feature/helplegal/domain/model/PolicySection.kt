package com.l2b.vendor.feature.helplegal.domain.model

data class PolicySubsection(
    val title: String,
    val bullets: List<String>,
)

data class PolicySection(
    val title: String,
    val paragraphs: List<String> = emptyList(),
    val subsections: List<PolicySubsection> = emptyList(),
)

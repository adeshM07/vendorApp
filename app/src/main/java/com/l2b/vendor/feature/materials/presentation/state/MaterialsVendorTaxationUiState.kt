package com.l2b.vendor.feature.materials.presentation.state

enum class MaterialsTaxationReportAction {
    DownloadReport,
    RequestReport,
}

data class MaterialsTaxationInfoCard(
    val id: String,
    val title: String,
    val description: String,
    val action: MaterialsTaxationReportAction,
    val actionLabel: String,
)

enum class MaterialsTaxationHistoryStatus {
    DownloadAvailable,
    RequestPending,
}

data class MaterialsTaxationHistoryItem(
    val id: String,
    val documentName: String,
    val dateRangeLabel: String,
    val status: MaterialsTaxationHistoryStatus,
)

data class MaterialsVendorTaxationUiState(
    val infoCards: List<MaterialsTaxationInfoCard> = emptyList(),
    val historyItems: List<MaterialsTaxationHistoryItem> = emptyList(),
)

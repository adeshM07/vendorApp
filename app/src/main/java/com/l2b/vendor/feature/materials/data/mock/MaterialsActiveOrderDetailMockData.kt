package com.l2b.vendor.feature.materials.data.mock

import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.ui.details.BillLineItem
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDeliveryStep
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderDetailUiState
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderLineItem
import com.l2b.vendor.feature.materials.presentation.screen.lifecycle.MATERIALS_ACTIVE_ORDER_CANCELLATION_WINDOW_SECONDS

object MaterialsActiveOrderDetailMockData {

    private val materialProductThumbnails = listOf(
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
        R.drawable.ic_material_rebar,
        R.drawable.ic_material_cement,
        R.drawable.ic_material_wire_coil,
    )

    private val deliveryAddress =
        "4-158/9 5th Cross Road Sainikpuri Secunderabad 500094, TS IND"

    private val lineItems = listOf(
        MaterialsOrderLineItem(
            name = "GVD PVC & FR Insulated 3 Core Flexible Copper Wires",
            quantityLabel = "Units :- 100 bags",
        ),
        MaterialsOrderLineItem(
            name = "Ambuja Cement",
            quantityLabel = "Units :- 100 bags",
        ),
        MaterialsOrderLineItem(
            name = "Birla Cement",
            quantityLabel = "Units :- 100 bags",
        ),
    )

    private val billSummary = listOf(
        BillLineItem("Materials Item Total", "₹ 6,600"),
        BillLineItem("Delivery Fee", "₹ 100"),
        BillLineItem("Applied Offer", "- ₹ 500", amountColor = L2BColors.Success1),
    )

    private const val totalBill = "₹ 7,200"

    fun detail(orderId: String): MaterialsActiveOrderDetailUiState {
        val now = System.currentTimeMillis()
        // Demo: full 5-second cancel window from the moment the detail screen opens.
        val cancellationStartedAt = now

        return when (orderId) {
            "act-2" -> baseDetail(
                orderId = orderId,
                displayOrderId = "#ORD-12346",
                customerName = "Ravi Sharma",
                itemCount = 8,
                amountLabel = "Amount · Online Mode ₹2,00,000",
                thumbnailRes = listOf(
                    R.drawable.ic_material_cement,
                    R.drawable.ic_material_wire_coil,
                ),
                overflowCount = 6,
                lineItems = lineItems.take(2),
                deliveryAddress = "Plot 22 HITEC City Madhapur Hyderabad 500081 TS IND",
                currentStep = MaterialsActiveOrderDeliveryStep.Confirmed,
                statusMessage = "A delivery partner will be assigned shortly.",
                cancellationStartedAt = cancellationStartedAt,
            )
            else -> baseDetail(
                orderId = orderId.ifBlank { "act-1" },
                displayOrderId = "#ORD-12345",
                customerName = "Amit kumar",
                itemCount = 10,
                amountLabel = "Amount · Online Mode ₹2,00,000",
                thumbnailRes = materialProductThumbnails,
                overflowCount = 7,
                lineItems = lineItems,
                deliveryAddress = deliveryAddress,
                currentStep = MaterialsActiveOrderDeliveryStep.Confirmed,
                statusMessage = "A delivery partner will be assigned shortly.",
                cancellationStartedAt = cancellationStartedAt,
            )
        }
    }

    private fun baseDetail(
        orderId: String,
        displayOrderId: String,
        customerName: String,
        itemCount: Int,
        amountLabel: String,
        thumbnailRes: List<Int>,
        overflowCount: Int,
        lineItems: List<MaterialsOrderLineItem>,
        deliveryAddress: String,
        currentStep: MaterialsActiveOrderDeliveryStep,
        statusMessage: String,
        cancellationStartedAt: Long,
    ): MaterialsActiveOrderDetailUiState = MaterialsActiveOrderDetailUiState(
        orderId = orderId,
        displayOrderId = displayOrderId,
        customerName = customerName,
        itemCount = itemCount,
        amountLabel = amountLabel,
        thumbnailRes = thumbnailRes,
        overflowCount = overflowCount,
        deliveryAddress = deliveryAddress,
        lineItems = lineItems,
        billSummary = billSummary,
        totalBill = totalBill,
        currentDeliveryStep = currentStep,
        deliveryStatusMessage = statusMessage,
        cancellationWindowStartedAtEpochMs = cancellationStartedAt,
        pickupOtp = "9999",
    )

    fun isCancellationWindowOpen(startedAtEpochMs: Long, nowEpochMs: Long = System.currentTimeMillis()): Boolean {
        val elapsedSeconds = ((nowEpochMs - startedAtEpochMs) / 1_000L).toInt()
        return elapsedSeconds < MATERIALS_ACTIVE_ORDER_CANCELLATION_WINDOW_SECONDS
    }
}

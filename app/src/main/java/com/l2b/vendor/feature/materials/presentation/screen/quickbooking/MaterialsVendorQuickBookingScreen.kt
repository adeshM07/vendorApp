package com.l2b.vendor.feature.materials.presentation.screen.quickbooking

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import com.l2b.vendor.core.ui.dialog.DeclineBookingDialogHost
import com.l2b.vendor.core.ui.dialog.MATERIALS_DECLINE_BOOKING_OTHER_REASON
import com.l2b.vendor.core.ui.dialog.MATERIALS_DECLINE_BOOKING_REASONS
import com.l2b.vendor.feature.materials.data.mock.MaterialsQuickOrderMockData
import com.l2b.vendor.feature.materials.presentation.screen.home.MaterialsOrderPlacedCard
import com.l2b.vendor.feature.materials.presentation.state.MaterialsHomeOrderPlaced
import com.l2b.vendor.feature.materials.presentation.state.MaterialsOrderCardDisplayMode

@Composable
fun MaterialsVendorQuickBookingScreen(
    orders: List<MaterialsHomeOrderPlaced>,
    onCloseClick: () -> Unit,
    onDeclineConfirmed: (orderId: String, reason: String) -> Unit = { _, _ -> },
    onAccept: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val expandedOrderIds = remember { mutableStateMapOf<String, Boolean>() }
    var decliningOrderId by remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            MaterialsQuickBookingTopBar(onCloseClick = onCloseClick)
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                horizontal = L2BDimens.screenPadding,
                vertical = L2BDimens.spacingMd,
            ),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
        ) {
            items(orders, key = { it.id }) { order ->
                val expanded = expandedOrderIds[order.id] == true
                MaterialsOrderPlacedCard(
                    order = order,
                    expanded = expanded,
                    onToggleDetails = {
                        expandedOrderIds[order.id] = !expanded
                    },
                    onDecline = { decliningOrderId = order.id },
                    onAccept = { onAccept(order.id) },
                    displayMode = MaterialsOrderCardDisplayMode.QuickBookingTakeover,
                )
            }
        }
    }

    DeclineBookingDialogHost(
        requestId = decliningOrderId,
        onDismiss = { decliningOrderId = null },
        onDeclineConfirmed = { orderId, reason ->
            onDeclineConfirmed(orderId, reason)
            decliningOrderId = null
        },
        reasons = MATERIALS_DECLINE_BOOKING_REASONS,
        otherReasonLabel = MATERIALS_DECLINE_BOOKING_OTHER_REASON,
    )
}

@Composable
private fun MaterialsQuickBookingTopBar(
    onCloseClick: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BIconButton(
            icon = Icons.Default.Close,
            onClick = onCloseClick,
            contentDescription = "Close",
        )
        Text(
            text = "Quick Booking",
            style = L2BTheme.typography.title.copy(fontSize = 20.sp),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.Center,
            modifier = Modifier.weight(1f),
        )
        Box(modifier = Modifier.size(L2BDimens.topBarBackIconSize))
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorQuickBookingScreenPreview() {
    AppTheme {
        MaterialsVendorQuickBookingScreen(
            orders = MaterialsQuickOrderMockData.pendingOrders(),
            onCloseClick = {},
            onDeclineConfirmed = { _, _ -> },
            onAccept = {},
        )
    }
}

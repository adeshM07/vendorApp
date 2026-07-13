package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.zIndex
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.navigation.L2BOrderDetailTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.data.mock.MaterialsActiveOrderTrackMockData
import com.l2b.vendor.feature.materials.presentation.screen.shared.MaterialsOrderLocationRow
import com.l2b.vendor.feature.materials.presentation.state.MaterialsActiveOrderTrackUiState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsActiveOrderTrackViewModel

private object MaterialsActiveOrderTrackLayout {
    /** Map block height — partner card sits on the bottom edge of this area. */
    val mapSectionHeight = 360.dp
    val partnerCardBottomInset = 12.dp
}

@Composable
fun MaterialsVendorActiveOrderTrackScreen(
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit = {},
    onCallDriverClick: () -> Unit = {},
    onOrderPromoClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: MaterialsActiveOrderTrackViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorActiveOrderTrackContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onHelpClick = onHelpClick,
        onCallDriverClick = onCallDriverClick,
        onOrderPromoClick = onOrderPromoClick,
        modifier = modifier,
    )
}

@Composable
private fun MaterialsVendorActiveOrderTrackContent(
    uiState: MaterialsActiveOrderTrackUiState,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    onCallDriverClick: () -> Unit,
    onOrderPromoClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BOrderDetailTopBar(
                title = uiState.headerTitle,
                subtitle = uiState.orderSubtitle,
                onBackClick = onBackClick,
                onHelpClick = onHelpClick,
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = L2BDimens.spacingLg),
        ) {
            item {
                MaterialsActiveOrderTrackMapSection(
                    etaLabel = uiState.etaLabel,
                    deliveryPartnerName = uiState.deliveryPartnerName,
                    assignmentMessage = uiState.assignmentMessage,
                    vehicleType = uiState.vehicleType,
                    vehicleDriverLine = uiState.vehicleDriverLine,
                    onCallDriverClick = onCallDriverClick,
                )
            }
            item {
                Text(
                    text = "Delivery details",
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                    modifier = Modifier.padding(
                        start = L2BDimens.screenPadding,
                        end = L2BDimens.screenPadding,
                        top = L2BDimens.spacingMd,
                        bottom = L2BDimens.spacingSm,
                    ),
                )
                L2BElevatedListCard(
                    modifier = Modifier.padding(horizontal = L2BDimens.screenPadding),
                ) {
                    MaterialsOrderLocationRow(
                        address = uiState.deliveryAddress,
                        onGetDirectionClick = { /* TODO: maps intent */ },
                    )
                }
            }
            item {
                MaterialsActiveOrderTrackPromoCard(
                    title = uiState.promoTitle,
                    bullets = uiState.promoBullets,
                    imageRes = R.drawable.ic_material_cement,
                    onOrderNowClick = onOrderPromoClick,
                    modifier = Modifier.padding(
                        horizontal = L2BDimens.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
                )
            }
        }
    }
}

@Composable
private fun MaterialsActiveOrderTrackMapSection(
    etaLabel: String,
    deliveryPartnerName: String,
    assignmentMessage: String,
    vehicleType: String,
    vehicleDriverLine: String,
    onCallDriverClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(MaterialsActiveOrderTrackLayout.mapSectionHeight),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_booking_map_preview),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
        if (etaLabel.isNotBlank()) {
            Surface(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = L2BDimens.screenPadding)
                    .zIndex(1f),
                shape = RoundedCornerShape(L2BDimens.spacingSm),
                color = L2BColors.Success1,
            ) {
                Text(
                    text = etaLabel,
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.White,
                    modifier = Modifier.padding(
                        horizontal = L2BDimens.spacingSm,
                        vertical = 6.dp,
                    ),
                )
            }
        }
        MaterialsActiveOrderDeliveryPartnerCard(
            deliveryPartnerName = deliveryPartnerName,
            assignmentMessage = assignmentMessage,
            vehicleType = vehicleType,
            vehicleDriverLine = vehicleDriverLine,
            onCallDriverClick = onCallDriverClick,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = L2BDimens.screenPadding)
                .padding(bottom = MaterialsActiveOrderTrackLayout.partnerCardBottomInset)
                .zIndex(2f),
        )
    }
}

@Composable
private fun MaterialsActiveOrderDeliveryPartnerCard(
    deliveryPartnerName: String,
    assignmentMessage: String,
    vehicleType: String,
    vehicleDriverLine: String,
    onCallDriverClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Delivery Partner Assigned",
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        Text(
            text = assignmentMessage.ifBlank { "$deliveryPartnerName has been assigned." },
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = 4.dp),
        )
        HorizontalDivider(
            modifier = Modifier.padding(vertical = L2BDimens.spacingMd),
            color = L2BColors.Neutral6,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = vehicleType,
                    style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
                Text(
                    text = vehicleDriverLine,
                    style = L2BTheme.typography.subHeading,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
            IconButton(
                onClick = onCallDriverClick,
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(L2BColors.Neutral6),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Phone,
                    contentDescription = "Call driver",
                    tint = L2BColors.Neutral1,
                )
            }
        }
    }
}

@Composable
private fun MaterialsActiveOrderTrackPromoCard(
    title: String,
    bullets: List<String>,
    @DrawableRes imageRes: Int,
    onOrderNowClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
            ) {
                Text(
                    text = title,
                    style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                    color = L2BColors.Neutral1,
                )
                bullets.forEach { bullet ->
                    Text(
                        text = "• $bullet",
                        style = L2BTheme.typography.subHeading,
                        color = L2BColors.Neutral3,
                    )
                }
                L2BPrimaryButton(
                    text = "Order Now",
                    onClick = onOrderNowClick,
                    modifier = Modifier.padding(top = L2BDimens.spacingSm),
                )
            }
            Image(
                painter = painterResource(imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(96.dp)
                    .padding(start = L2BDimens.spacingSm),
                contentScale = ContentScale.Fit,
            )
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorActiveOrderTrackPreview() {
    AppTheme {
        MaterialsVendorActiveOrderTrackContent(
            uiState = MaterialsActiveOrderTrackMockData.track("act-1"),
            onBackClick = {},
            onHelpClick = {},
            onCallDriverClick = {},
            onOrderPromoClick = {},
        )
    }
}

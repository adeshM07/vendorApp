package com.l2b.vendor.feature.materials.presentation.screen.lifecycle

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.materials.data.mock.MaterialsSelectVehicleMockData
import com.l2b.vendor.feature.materials.presentation.state.MaterialsDeliveryVehicleOption
import com.l2b.vendor.feature.materials.presentation.state.MaterialsSelectVehicleUiState
import com.l2b.vendor.feature.materials.presentation.viewmodel.MaterialsSelectVehicleViewModel

@Composable
fun MaterialsVendorSelectVehicleScreen(
    onBackClick: () -> Unit,
    onVehicleConfirmed: (orderId: String, vehicleId: String) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier,
    viewModel: MaterialsSelectVehicleViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MaterialsVendorSelectVehicleContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onVehicleSelected = viewModel::onVehicleSelected,
        onConfirmClick = viewModel::onConfirmClick,
        modifier = modifier,
    )

    if (uiState.showSendDeliveryRequestDialog) {
        MaterialsSendDeliveryRequestDialog(
            onDismiss = viewModel::onDismissSendDeliveryRequestDialog,
            onSendRequest = { viewModel.onSendDeliveryRequest(onVehicleConfirmed) },
        )
    }
}

@Composable
private fun MaterialsVendorSelectVehicleContent(
    uiState: MaterialsSelectVehicleUiState,
    onBackClick: () -> Unit,
    onVehicleSelected: (String) -> Unit,
    onConfirmClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Select Vehicle",
                onBackClick = onBackClick,
                containerColor = L2BColors.White,
            )
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .padding(
                        horizontal = L2BDimens.screenPadding,
                        vertical = L2BDimens.spacingMd,
                    ),
            ) {
                L2BPrimaryButton(
                    text = "Confirm",
                    onClick = onConfirmClick,
                    enabled = uiState.canConfirm,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral1,
                )
            }
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = L2BDimens.screenPadding),
            contentPadding = PaddingValues(vertical = L2BDimens.spacingMd),
            verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingMd),
        ) {
            items(uiState.vehicles, key = { it.id }) { vehicle ->
                MaterialsDeliveryVehicleCard(
                    vehicle = vehicle,
                    selected = vehicle.id == uiState.selectedVehicleId,
                    onClick = { onVehicleSelected(vehicle.id) },
                )
            }
        }
    }
}

@Composable
private fun MaterialsDeliveryVehicleCard(
    vehicle: MaterialsDeliveryVehicleOption,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cardShape = RoundedCornerShape(L2BDimens.spacingMd)
    val borderColor = if (selected) L2BColors.Primary2 else L2BColors.Neutral5
    val backgroundColor = L2BColors.White

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioNoBouncy,
                    stiffness = Spring.StiffnessMedium,
                ),
            )
            .clickable(onClick = onClick),
        shape = cardShape,
        color = backgroundColor,
        border = BorderStroke(L2BDimens.inputFieldBorder, borderColor),
        shadowElevation = 0.dp,
    ) {
        if (selected) {
            MaterialsDeliveryVehicleSelectedContent(vehicle = vehicle)
        } else {
            MaterialsDeliveryVehicleCompactContent(vehicle = vehicle)
        }
    }
}

@Composable
private fun MaterialsDeliveryVehicleCompactContent(
    vehicle: MaterialsDeliveryVehicleOption,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(L2BDimens.spacingMd),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(
            painter = painterResource(vehicle.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(width = 72.dp, height = 56.dp),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = L2BDimens.spacingMd),
        ) {
            Text(
                text = vehicle.name,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
            Text(
                text = vehicle.specLabel,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 4.dp),
            )
        }
        Text(
            text = vehicle.price,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
    }
}

@Composable
private fun MaterialsDeliveryVehicleSelectedContent(
    vehicle: MaterialsDeliveryVehicleOption,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                horizontal = L2BDimens.spacingMd,
                vertical = L2BDimens.spacingLg,
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        MaterialsDeliveryVehicleSelectedHero(vehicle = vehicle)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = L2BDimens.spacingMd),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = vehicle.name,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
            Text(
                text = vehicle.price,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
        }

        Text(
            text = vehicle.specLabel,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
        )
    }
}

@Composable
private fun MaterialsDeliveryVehicleSelectedHero(
    vehicle: MaterialsDeliveryVehicleOption,
    modifier: Modifier = Modifier,
) {
    val dimensionStyle = L2BTheme.typography.subHeading.copy(
        fontSize = 10.sp,
        fontWeight = FontWeight.Medium,
    )

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        vehicle.lengthDimensionLabel?.let { lengthLabel ->
            Text(
                text = lengthLabel,
                style = dimensionStyle,
                color = L2BColors.Neutral3,
            )
            Box(
                modifier = Modifier
                    .padding(top = 2.dp)
                    .width(132.dp)
                    .height(1.dp)
                    .background(L2BColors.Neutral4),
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Image(
                painter = painterResource(vehicle.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .padding(top = if (vehicle.lengthDimensionLabel != null) 6.dp else 0.dp)
                    .size(width = 156.dp, height = 96.dp),
            )
            vehicle.heightDimensionLabel?.let { heightLabel ->
                Column(
                    modifier = Modifier.padding(start = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .width(1.dp)
                            .height(56.dp)
                            .background(L2BColors.Neutral4),
                    )
                    Text(
                        text = heightLabel,
                        style = dimensionStyle,
                        color = L2BColors.Neutral3,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun MaterialsVendorSelectVehiclePreview() {
    AppTheme {
        MaterialsVendorSelectVehicleContent(
            uiState = MaterialsSelectVehicleMockData.uiState("act-1").copy(
                selectedVehicleId = "14ft-truck",
            ),
            onBackClick = {},
            onVehicleSelected = {},
            onConfirmClick = {},
        )
    }
}

@Preview(showBackground = true, widthDp = 411)
@Composable
private fun MaterialsDeliveryVehicleSelectedCardPreview() {
    AppTheme {
        MaterialsDeliveryVehicleCard(
            vehicle = MaterialsSelectVehicleMockData.uiState("act-1").vehicles[4],
            selected = true,
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

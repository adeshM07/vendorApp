package com.l2b.vendor.core.ui.sheet

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.components.sheet.L2BBottomSheetHeader
import com.l2b.vendor.core.designsystem.components.sheet.L2BModalBottomSheet
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.data.mock.FleetOperatorMockData
import com.l2b.vendor.feature.rental.presentation.state.FleetOperatorMachineQualification
import com.l2b.vendor.feature.rental.presentation.state.FleetOperatorSelectionSheetState
import com.l2b.vendor.feature.rental.presentation.state.FleetVendorOperator

private object SelectDriverOperatorLayout {
    val avatarSize = 48.dp
    val indexBadgeSize = 18.dp
    val cardGap = 12.dp
}

@Composable
fun SelectDriverOperatorBottomSheet(
    visible: Boolean,
    sheetState: FleetOperatorSelectionSheetState?,
    onDismiss: () -> Unit,
    onOperatorSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BModalBottomSheet(
        visible = visible && sheetState != null,
        onDismiss = onDismiss,
        modifier = modifier,
        skipPartiallyExpanded = false,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
        ) {
            L2BBottomSheetHeader(title = "Select Driver/operator")
            Column(
                modifier = Modifier.padding(
                    start = L2BDimens.screenPadding,
                    end = L2BDimens.screenPadding,
                    bottom = L2BDimens.spacingXl,
                ),
                verticalArrangement = Arrangement.spacedBy(SelectDriverOperatorLayout.cardGap),
            ) {
                sheetState?.operators.orEmpty().forEach { operator ->
                    FleetOperatorCard(
                        operator = operator,
                        onClick = { onOperatorSelected(operator.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun FleetOperatorCard(
    operator: FleetVendorOperator,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(
        modifier = modifier,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Box(modifier = Modifier.size(SelectDriverOperatorLayout.avatarSize)) {
                Image(
                    painter = painterResource(operator.photoRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(SelectDriverOperatorLayout.avatarSize)
                        .clip(CircleShape),
                    contentScale = ContentScale.Crop,
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .offset(x = (-4).dp, y = (-4).dp)
                        .size(SelectDriverOperatorLayout.indexBadgeSize)
                        .clip(RoundedCornerShape(4.dp))
                        .background(L2BColors.Success1),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = operator.index.toString(),
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.White,
                    )
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = L2BDimens.spacingMd),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                ) {
                    Text(
                        text = operator.name,
                        style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                        color = L2BColors.Neutral1,
                        modifier = Modifier.weight(1f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    operator.phoneNumber?.let { phone ->
                        Text(
                            text = phone,
                            style = L2BTheme.typography.subTitle,
                            color = L2BColors.Neutral3,
                            modifier = Modifier.padding(start = L2BDimens.spacingSm),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }
                Text(
                    text = "Completed order ${operator.completedOrders}",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    modifier = Modifier.padding(top = L2BDimens.spacingXs),
                )
            }
        }
        OperatorQualificationTable(
            qualifications = operator.qualifications,
            modifier = Modifier.padding(top = L2BDimens.spacingMd),
        )
    }
}

@Composable
private fun OperatorQualificationTable(
    qualifications: List<FleetOperatorMachineQualification>,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Machines",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = "Capacity",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
            )
        }
        qualifications.forEach { qualification ->
            OperatorQualificationRow(
                qualification = qualification,
                modifier = Modifier.padding(top = L2BDimens.spacingSm),
            )
        }
    }
}

@Composable
private fun OperatorQualificationRow(
    qualification: FleetOperatorMachineQualification,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = qualification.machineName,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral3,
            )
            qualification.assignmentTag?.let { tag ->
                Text(
                    text = " ($tag)",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Success1,
                )
            }
        }
        Text(
            text = qualification.capacity,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(start = L2BDimens.spacingMd),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectDriverOperatorBottomSheetPreview() {
    AppTheme {
        FleetOperatorCard(
            operator = FleetOperatorMockData.vendorOperators().first(),
            onClick = {},
        )
    }
}

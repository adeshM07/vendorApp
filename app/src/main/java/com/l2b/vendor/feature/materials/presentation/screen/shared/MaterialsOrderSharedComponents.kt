package com.l2b.vendor.feature.materials.presentation.screen.shared

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun MaterialsOrderLocationRow(
    address: String,
    onGetDirectionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
    ) {
        Icon(
            imageVector = Icons.Outlined.LocationOn,
            contentDescription = null,
            tint = L2BColors.Neutral3,
            modifier = Modifier
                .size(L2BDimens.iconSizeSmall)
                .padding(top = 2.dp),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = L2BDimens.spacingSm),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Booking for",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral1,
                    modifier = Modifier.weight(1f),
                )
                Text(
                    text = "Get Direction",
                    style = L2BTheme.typography.subTitle.copy(
                        fontWeight = FontWeight.Medium,
                        textDecoration = TextDecoration.Underline,
                    ),
                    color = L2BColors.Success1,
                    modifier = Modifier.clickable(onClick = onGetDirectionClick),
                )
            }
            Text(
                text = address,
                style = L2BTheme.typography.subHeading,
                color = L2BColors.Neutral3,
                modifier = Modifier.padding(top = 8.dp),
                maxLines = 4,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun MaterialsDisputeStatusLabel(modifier: Modifier = Modifier) {
    Row(modifier = modifier) {
        Text(
            text = "Disputed :",
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
        )
        Text(
            text = " Open",
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
            color = L2BColors.Success1,
        )
    }
}

package com.l2b.vendor.feature.helplegal.presentation.screen

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.helplegal.domain.model.SupportTicketConcern

private object SupportTicketConcernSelectorLayout {
    val dropdownMenuGap = L2BDimens.spacingSm
    const val dropdownMotionDurationMs = 120
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupportTicketConcernSelector(
    selectedConcern: SupportTicketConcern?,
    concerns: List<SupportTicketConcern>,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onConcernSelected: (SupportTicketConcern) -> Unit,
    modifier: Modifier = Modifier,
    showFieldLabel: Boolean = true,
) {
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        animationSpec = tween(
            durationMillis = SupportTicketConcernSelectorLayout.dropdownMotionDurationMs,
            easing = FastOutSlowInEasing,
        ),
        label = "ticketConcernChevron",
    )

    Column(modifier = modifier.fillMaxWidth()) {
        if (showFieldLabel) {
            Text(
                text = "Ticket Concern",
                style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.Medium),
                color = L2BColors.Neutral2,
            )
        }
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = onExpandedChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = if (showFieldLabel) L2BDimens.spacingXs else 0.dp),
        ) {
            Row(
                modifier = Modifier
                    .menuAnchor(MenuAnchorType.PrimaryNotEditable, enabled = true)
                    .fillMaxWidth()
                    .height(L2BDimens.inputFieldHeight)
                    .clip(L2BShapes.inputField)
                    .border(
                        width = L2BDimens.inputFieldBorder,
                        color = L2BColors.Neutral5,
                        shape = L2BShapes.inputField,
                    )
                    .background(L2BColors.White)
                    .padding(horizontal = L2BDimens.inputFieldPadding),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = selectedConcern?.label ?: "Select ticket concern",
                    style = L2BTheme.typography.subTitle,
                    color = if (selectedConcern != null) L2BColors.Neutral1 else L2BColors.Neutral4,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = L2BColors.Neutral3,
                    modifier = Modifier
                        .size(L2BDimens.iconSizeSmall)
                        .rotate(chevronRotation),
                )
            }
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { onExpandedChange(false) },
                modifier = Modifier.offset(y = SupportTicketConcernSelectorLayout.dropdownMenuGap),
                containerColor = L2BColors.White,
                tonalElevation = 0.dp,
                shadowElevation = 4.dp,
                shape = L2BShapes.inputField,
            ) {
                concerns.forEach { concern ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = concern.label,
                                style = L2BTheme.typography.subTitle.copy(
                                    fontWeight = if (selectedConcern == concern) {
                                        FontWeight.Medium
                                    } else {
                                        FontWeight.Normal
                                    },
                                ),
                                color = if (selectedConcern == concern) {
                                    L2BColors.Neutral1
                                } else {
                                    L2BColors.Neutral3
                                },
                            )
                        },
                        onClick = { onConcernSelected(concern) },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                    )
                }
            }
        }
    }
}

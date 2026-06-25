package com.l2b.vendor.feature.rental.presentation.screen.pausetask

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.presentation.state.PauseTaskReason

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PauseTaskReasonDialog(
    selectedReason: PauseTaskReason,
    reasonDropdownExpanded: Boolean,
    pleaseSpecify: String,
    pauseNowEnabled: Boolean,
    onReasonDropdownExpandedChange: (Boolean) -> Unit,
    onReasonSelected: (PauseTaskReason) -> Unit,
    onPleaseSpecifyChange: (String) -> Unit,
    onPauseNowClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
        ),
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(L2BColors.Black.copy(alpha = 0.45f)),
            contentAlignment = Alignment.Center,
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = L2BDimens.screenPadding),
                shape = RoundedCornerShape(L2BDimens.spacingMd),
                colors = CardDefaults.cardColors(containerColor = L2BColors.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = L2BDimens.spacingXl,
                            vertical = L2BDimens.spacingXl,
                        ),
                ) {
                    Text(
                        text = "Reason why pause",
                        style = L2BTheme.typography.title,
                        color = L2BColors.Neutral1,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        text = "Please specify the reason to pause.",
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingSm),
                    )

                    val chevronRotation by animateFloatAsState(
                        targetValue = if (reasonDropdownExpanded) 180f else 0f,
                        label = "pauseReasonChevron",
                    )

                    ExposedDropdownMenuBox(
                        expanded = reasonDropdownExpanded,
                        onExpandedChange = onReasonDropdownExpandedChange,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = L2BDimens.spacingLg),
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
                                .clickable { onReasonDropdownExpandedChange(!reasonDropdownExpanded) }
                                .padding(horizontal = L2BDimens.inputFieldPadding),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = selectedReason.label,
                                style = L2BTheme.typography.subTitle,
                                color = L2BColors.Neutral1,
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
                            expanded = reasonDropdownExpanded,
                            onDismissRequest = { onReasonDropdownExpandedChange(false) },
                            modifier = Modifier.offset(y = 4.dp),
                            containerColor = L2BColors.White,
                            tonalElevation = 0.dp,
                        ) {
                            PauseTaskReason.entries.forEach { reason ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = reason.label,
                                            style = L2BTheme.typography.subTitle,
                                            color = if (reason == selectedReason) {
                                                L2BColors.Neutral2
                                            } else {
                                                L2BColors.Neutral3
                                            },
                                        )
                                    },
                                    onClick = { onReasonSelected(reason) },
                                )
                            }
                        }
                    }

                    if (selectedReason.requiresPleaseSpecify) {
                        L2BOutlinedTextField(
                            value = pleaseSpecify,
                            onValueChange = onPleaseSpecifyChange,
                            placeholder = "Please Specify",
                            modifier = Modifier.padding(top = L2BDimens.spacingMd),
                        )
                    }

                    L2BPrimaryButton(
                        text = "Pause now",
                        onClick = onPauseNowClick,
                        enabled = pauseNowEnabled,
                        containerColor = L2BColors.Primary2,
                        contentColor = L2BColors.Neutral2,
                        modifier = Modifier.padding(top = L2BDimens.spacingLg),
                    )
                }
            }
        }
    }
}

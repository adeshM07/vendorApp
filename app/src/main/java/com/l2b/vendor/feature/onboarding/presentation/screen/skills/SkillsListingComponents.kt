package com.l2b.vendor.feature.onboarding.presentation.screen.skills

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBarBackButton
import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes

internal object SkillsListingLayout {
    val screenPaddingHorizontal = 24.dp
    val headerPaddingStart = 12.dp
    val headerIconWidth = 30.dp
    val headerIconHeight = 30.dp
    val headerIconToTitle = 12.dp
    val progressHeight = 4.dp
    val gapHeaderToProgress = 8.dp
    val gapProgressToContent = 24.dp
    val dropdownLabelToChevron = 12.dp
    val dropdownMenuGap = 1.dp
    val gapBetweenFields = L2BInputFieldGap
    val gapBetweenSkillSections = 24.dp
    val gapSkillTitleToFields = 16.dp
    val gapLastSkillToAddSkills = 24.dp
    val addSkillsButtonHeight = L2BDimens.buttonHeight
    val addSkillsButtonContentPaddingHorizontal = 16.dp
    val addSkillsButtonContentPaddingVertical = 12.dp
    val gapAddSkillsToBottom = 24.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingBottom = 24.dp
    val uploadIconSize = 22.dp
}

internal object SkillsListingTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val skillSectionTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    val removeAction = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val dropdownValue = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
    val dropdownOption = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val dropdownOptionSelected = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val uploadTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp,
    )
    val addSkillsButton = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
    )
}

@Composable
internal fun SkillsListingShell(
    config: SkillsListingConfig,
    canContinue: Boolean,
    onBack: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier,
    onAddSkill: () -> Unit = {},
    content: @Composable ColumnScope.() -> Unit,
) {
    val scrollState = rememberScrollState()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(L2BColors.White)
                    .navigationBarsPadding()
                    .padding(
                        start = SkillsListingLayout.bottomBarPaddingHorizontal,
                        end = SkillsListingLayout.bottomBarPaddingHorizontal,
                        bottom = SkillsListingLayout.bottomBarPaddingBottom,
                    ),
            ) {
                L2BPrimaryButton(
                    text = config.continueButtonText,
                    onClick = onContinue,
                    enabled = canContinue,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral2,
                )
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(L2BColors.White),
        ) {
            SkillsListingTopBar(onBack = onBack)

            if (config.showProgress) {
                SkillsListingProgressBar(
                    progress = config.progress,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = SkillsListingLayout.gapHeaderToProgress),
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = SkillsListingLayout.screenPaddingHorizontal)
                    .padding(
                        top = if (config.showProgress) {
                            SkillsListingLayout.gapProgressToContent
                        } else {
                            SkillsListingLayout.gapHeaderToProgress
                        },
                    ),
            ) {
                content()

                if (config.showAddSkills) {
                    AddSkillsButton(
                        onClick = onAddSkill,
                        modifier = Modifier.padding(top = SkillsListingLayout.gapLastSkillToAddSkills),
                    )
                }

                Spacer(modifier = Modifier.height(SkillsListingLayout.gapAddSkillsToBottom))
            }
        }
    }
}

@Composable
internal fun SkillSectionHeader(
    title: String,
    showRemove: Boolean,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = SkillsListingTypography.skillSectionTitle,
            color = L2BColors.Neutral1,
        )
        if (showRemove) {
            TextButton(
                onClick = onRemove,
                contentPadding = PaddingValues(0.dp),
            ) {
                Text(
                    text = "Remove",
                    style = SkillsListingTypography.removeAction,
                    color = L2BColors.Danger1,
                )
            }
        }
    }
}

@Composable
internal fun AddSkillsButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(SkillsListingLayout.addSkillsButtonHeight),
        shape = L2BShapes.button,
        border = BorderStroke(1.dp, L2BColors.Primary1),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = L2BColors.White,
            contentColor = L2BColors.Neutral2,
        ),
        contentPadding = PaddingValues(
            horizontal = SkillsListingLayout.addSkillsButtonContentPaddingHorizontal,
            vertical = SkillsListingLayout.addSkillsButtonContentPaddingVertical,
        ),
    ) {
        Text(
            text = "Add Skills",
            style = SkillsListingTypography.addSkillsButton,
            color = L2BColors.Neutral2,
        )
    }
}

@Composable
private fun SkillsListingTopBar(
    onBack: () -> Unit,
) {
    L2BTopBarLayout(containerColor = L2BColors.White) {
        L2BTopBarBackButton(onClick = onBack)
        Text(
            text = "List all your skills",
            style = SkillsListingTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = L2BDimens.topBarBackTitleGap),
        )
    }
}

@Composable
private fun SkillsListingProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.height(SkillsListingLayout.progressHeight)) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(L2BColors.Neutral5),
        )
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .background(L2BColors.Success1),
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SkillExposedDropdown(
    value: String?,
    placeholder: String,
    options: List<String>,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onOptionSelected: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val displayText = value?.takeIf { it.isNotBlank() }
    val isPlaceholder = displayText == null
    val chevronRotation by animateFloatAsState(
        targetValue = if (expanded) 180f else 0f,
        label = "skillDropdownChevron",
    )

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = onExpandedChange,
        modifier = modifier.fillMaxWidth(),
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
                .clickable { onExpandedChange(!expanded) }
                .padding(horizontal = L2BDimens.inputFieldPadding),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = displayText ?: placeholder,
                style = SkillsListingTypography.dropdownValue,
                color = if (isPlaceholder) L2BColors.Neutral4 else L2BColors.Neutral1,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f),
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                tint = L2BColors.Neutral3,
                modifier = Modifier
                    .padding(start = SkillsListingLayout.dropdownLabelToChevron)
                    .size(L2BDimens.iconSizeSmall)
                    .rotate(chevronRotation),
            )
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            modifier = Modifier.offset(y = SkillsListingLayout.dropdownMenuGap),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            style = if (value == option) {
                                SkillsListingTypography.dropdownOptionSelected
                            } else {
                                SkillsListingTypography.dropdownOption
                            },
                            color = if (value == option) L2BColors.Neutral2 else L2BColors.Neutral3,
                        )
                    },
                    onClick = { onOptionSelected(option) },
                    contentPadding = PaddingValues(
                        horizontal = L2BDimens.inputFieldPadding,
                        vertical = 10.dp,
                    ),
                )
            }
        }
    }
}

@Composable
internal fun DlDocumentUploadField(
    uploaded: Boolean,
    onClick: () -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    uploadedLabel: String = "File name .pdf",
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(L2BDimens.inputFieldHeight)
            .clip(L2BShapes.inputField)
            .border(
                width = L2BDimens.inputFieldBorder,
                color = if (uploaded) L2BColors.Success1 else L2BColors.Neutral5,
                shape = L2BShapes.inputField,
            )
            .background(L2BColors.White)
            .clickable(onClick = onClick)
            .padding(L2BDimens.inputFieldPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = if (uploaded) uploadedLabel else placeholder,
                style = SkillsListingTypography.uploadTitle,
                color = if (uploaded) L2BColors.Success1 else L2BColors.Neutral4,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            imageVector = Icons.Outlined.FileUpload,
            contentDescription = placeholder,
            tint = if (uploaded) L2BColors.Success1 else L2BColors.Neutral3,
            modifier = Modifier.size(SkillsListingLayout.uploadIconSize),
        )
    }
}

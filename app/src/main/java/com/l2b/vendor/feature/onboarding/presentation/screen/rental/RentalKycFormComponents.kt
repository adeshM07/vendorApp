package com.l2b.vendor.feature.onboarding.presentation.screen.rental

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.FileUpload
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes

internal object RentalKycLayout {
    val screenPaddingHorizontal = 24.dp
    val headerPaddingStart = 12.dp
    val headerIconWidth = 30.dp
    val headerIconHeight = 30.dp
    val headerIconToTitle = 12.dp
    val progressHeight = 4.dp
    val gapHeaderToProgress = 8.dp
    val gapProgressToContent = 24.dp
    val gapBetweenFields = L2BInputFieldGap
    val gapSectionTitleToFields = 16.dp
    val gapBeforeBankSection = 8.dp
    val gapFormToBottom = 24.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingTop = 16.dp
    val bottomBarPaddingBottom = 24.dp
    val dropdownLabelToChevron = 12.dp
    val dropdownMenuGap = 1.dp
    val uploadHintTop = 2.dp
    val uploadIconSize = 22.dp
    val onboardingProgress = 0.85f
}

internal object RentalKycTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val sectionTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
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
    val uploadHint = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp,
        lineHeight = 14.sp,
    )
}

@Composable
internal fun RentalKycTopBar(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(48.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
            contentDescription = "Back",
            tint = L2BColors.Neutral2,
            modifier = Modifier
                .size(
                    width = RentalKycLayout.headerIconWidth,
                    height = RentalKycLayout.headerIconHeight,
                )
                .clickable(onClick = onBack),
        )
        Text(
            text = "Kyc",
            style = RentalKycTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = RentalKycLayout.headerIconToTitle),
        )
    }
}

@Composable
internal fun RentalKycProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.height(RentalKycLayout.progressHeight)) {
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

@Composable
internal fun RentalKycBankSectionTitle(modifier: Modifier = Modifier) {
    Text(
        text = "Bank Account Details",
        style = RentalKycTypography.sectionTitle,
        color = L2BColors.Neutral2,
        modifier = modifier.padding(
            top = RentalKycLayout.gapBetweenFields + RentalKycLayout.gapBeforeBankSection,
            bottom = RentalKycLayout.gapSectionTitleToFields,
        ),
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun KycExposedDropdown(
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
        label = "kycDropdownChevron",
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
                style = RentalKycTypography.dropdownValue,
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
                    .padding(start = RentalKycLayout.dropdownLabelToChevron)
                    .size(L2BDimens.iconSizeSmall)
                    .rotate(chevronRotation),
            )
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            modifier = Modifier.offset(y = RentalKycLayout.dropdownMenuGap),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            style = if (value == option) {
                                RentalKycTypography.dropdownOptionSelected
                            } else {
                                RentalKycTypography.dropdownOption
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
internal fun KycDocumentUploadField(
    title: String,
    uploaded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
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
                text = title,
                style = RentalKycTypography.uploadTitle,
                color = if (uploaded) L2BColors.Success1 else L2BColors.Neutral4,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (!uploaded) {
                Text(
                    text = "( upto 6mb jpeg, pdf )",
                    style = RentalKycTypography.uploadHint,
                    color = L2BColors.Neutral4,
                    modifier = Modifier.padding(top = RentalKycLayout.uploadHintTop),
                )
            }
        }
        Icon(
            imageVector = Icons.Outlined.FileUpload,
            contentDescription = "Upload document",
            tint = if (uploaded) L2BColors.Success1 else L2BColors.Neutral3,
            modifier = Modifier.size(RentalKycLayout.uploadIconSize),
        )
    }
}

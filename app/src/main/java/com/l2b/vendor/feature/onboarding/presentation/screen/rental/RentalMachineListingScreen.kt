package com.l2b.vendor.feature.onboarding.presentation.screen.rental

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.outlined.FileUpload
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.button.L2BPrimaryButton
import com.l2b.vendor.core.designsystem.components.input.L2BInputFieldGap
import com.l2b.vendor.core.designsystem.components.input.L2BOutlinedTextField
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.ExoFontFamily
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.feature.onboarding.domain.model.MachineryCatalog
import com.l2b.vendor.feature.onboarding.domain.model.RentalMachineEntry
import com.l2b.vendor.feature.onboarding.presentation.state.RentalMachineDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.RentalMachineListingUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.RentalMachineListingViewModel

private object RentalMachineListingLayout {
    val screenPaddingHorizontal = 24.dp
    val headerPaddingStart = 12.dp
    val headerIconWidth = 30.dp
    val headerIconHeight = 30.dp
    val headerIconToTitle = 12.dp
    val progressHeight = 4.dp
    val gapHeaderToProgress = 8.dp
    val gapProgressToContent = 24.dp
    val dropdownLabelToChevron = 12.dp
    /** Hairline gap between dropdown field and floating menu */
    val dropdownMenuGap = 1.dp
    val gapBetweenFields = L2BInputFieldGap
    val gapBetweenMachineSections = 24.dp
    val gapMachineTitleToFields = 16.dp
    val gapFormToContactUs = 24.dp
    val gapContactUsToBottom = 8.dp
    val bottomBarPaddingHorizontal = 24.dp
    val bottomBarPaddingBottom = 24.dp
    val uploadHintTop = 2.dp
    val uploadIconSize = 22.dp
    /** SSOT: step 2 of rental onboarding (after Tell us about yourself) */
    val onboardingProgress = 2f / 3f
}

private object RentalMachineListingTypography {
    val screenTitle = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 24.sp,
    )
    val machineSectionTitle = TextStyle(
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
    val contactUs = TextStyle(
        fontFamily = ExoFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        textAlign = TextAlign.Center,
    )
}

@Composable
fun RentalMachineListingScreen(
    onBack: () -> Unit,
    onSkipKyc: () -> Unit,
    onCompleteKyc: () -> Unit,
    onNavigateToSkillsListing: () -> Unit,
    onContactUsToRegister: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RentalMachineListingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    RentalMachineListingContent(
        uiState = uiState,
        onBack = onBack,
        onDropdownExpandedChange = viewModel::onDropdownExpandedChange,
        onMachineryNameSelected = viewModel::onMachineryNameSelected,
        onMachineryCapacitySelected = viewModel::onMachineryCapacitySelected,
        onMachineryVariantSelected = viewModel::onMachineryVariantSelected,
        onRegistrationSerialChange = viewModel::onRegistrationSerialChange,
        onRcDocumentUploaded = viewModel::onRcDocumentUploaded,
        onInsuranceDocumentUploaded = viewModel::onInsuranceDocumentUploaded,
        onTpiCertificateUploaded = viewModel::onTpiCertificateUploaded,
        onContactUsToRegister = {
            onContactUsToRegister()
            openSupportContact(context)
        },
        onContinue = viewModel::onContinue,
        onSelfOperatorNoSkill = viewModel::onSelfOperatorNoSkill,
        onSelfOperatorHasSkill = { viewModel.onSelfOperatorHasSkill(onNavigateToSkillsListing) },
        onSkipKyc = { viewModel.onSkipKyc(onSkipKyc) },
        onCompleteKyc = { viewModel.onCompleteKyc(onCompleteKyc) },
        modifier = modifier,
    )
}

@Composable
private fun RentalMachineListingContent(
    uiState: RentalMachineListingUiState,
    onBack: () -> Unit,
    onDropdownExpandedChange: (Int, RentalMachineDropdownField, Boolean) -> Unit,
    onMachineryNameSelected: (Int, String) -> Unit,
    onMachineryCapacitySelected: (Int, String) -> Unit,
    onMachineryVariantSelected: (Int, String) -> Unit,
    onRegistrationSerialChange: (Int, String) -> Unit,
    onRcDocumentUploaded: (Int) -> Unit,
    onInsuranceDocumentUploaded: (Int) -> Unit,
    onTpiCertificateUploaded: (Int) -> Unit,
    onContactUsToRegister: () -> Unit,
    onContinue: () -> Unit,
    onSelfOperatorNoSkill: () -> Unit,
    onSelfOperatorHasSkill: () -> Unit,
    onSkipKyc: () -> Unit,
    onCompleteKyc: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()

    Box(modifier = modifier.fillMaxSize()) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(L2BColors.White)
                    .navigationBarsPadding()
                    .padding(
                        start = RentalMachineListingLayout.bottomBarPaddingHorizontal,
                        end = RentalMachineListingLayout.bottomBarPaddingHorizontal,
                        bottom = RentalMachineListingLayout.bottomBarPaddingBottom,
                    ),
            ) {
                Text(
                    text = "Contact us to register",
                    style = RentalMachineListingTypography.contactUs,
                    color = L2BColors.Neutral3,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onContactUsToRegister)
                        .padding(vertical = RentalMachineListingLayout.gapContactUsToBottom),
                )
                L2BPrimaryButton(
                    text = "Continue",
                    onClick = onContinue,
                    enabled = uiState.canContinue,
                    containerColor = L2BColors.Primary2,
                    contentColor = L2BColors.Neutral2,
                    modifier = Modifier.padding(top = RentalMachineListingLayout.gapContactUsToBottom),
                )
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .statusBarsPadding()
                .background(L2BColors.White),
        ) {
            RentalMachineListingTopBar(
                onBack = onBack,
                modifier = Modifier.padding(start = RentalMachineListingLayout.headerPaddingStart),
            )

            RentalMachineListingProgressBar(
                progress = RentalMachineListingLayout.onboardingProgress,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = RentalMachineListingLayout.gapHeaderToProgress),
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = RentalMachineListingLayout.screenPaddingHorizontal)
                    .padding(top = RentalMachineListingLayout.gapProgressToContent),
            ) {
                uiState.machines.forEachIndexed { index, machine ->
                    if (index > 0) {
                        Spacer(modifier = Modifier.height(RentalMachineListingLayout.gapBetweenMachineSections))
                    }
                    MachineEntrySection(
                        index = index,
                        machine = machine,
                        uiState = uiState,
                        onDropdownExpandedChange = onDropdownExpandedChange,
                        onMachineryNameSelected = onMachineryNameSelected,
                        onMachineryCapacitySelected = onMachineryCapacitySelected,
                        onMachineryVariantSelected = onMachineryVariantSelected,
                        onRegistrationSerialChange = onRegistrationSerialChange,
                        onRcDocumentUploaded = onRcDocumentUploaded,
                        onInsuranceDocumentUploaded = onInsuranceDocumentUploaded,
                        onTpiCertificateUploaded = onTpiCertificateUploaded,
                    )
                }

                Spacer(modifier = Modifier.height(RentalMachineListingLayout.gapFormToContactUs))
            }
        }
    }

        if (uiState.showSelfOperatorDialog) {
            VendorSelfOperatorSkillDialog(
                onNoSkill = onSelfOperatorNoSkill,
                onHasSkill = onSelfOperatorHasSkill,
            )
        }

        if (uiState.showSuccessDialog) {
            MachineSuccessfullyAddedDialog(
                onSkip = onSkipKyc,
                onCompleteKyc = onCompleteKyc,
            )
        }
    }
}

@Composable
private fun MachineEntrySection(
    index: Int,
    machine: RentalMachineEntry,
    uiState: RentalMachineListingUiState,
    onDropdownExpandedChange: (Int, RentalMachineDropdownField, Boolean) -> Unit,
    onMachineryNameSelected: (Int, String) -> Unit,
    onMachineryCapacitySelected: (Int, String) -> Unit,
    onMachineryVariantSelected: (Int, String) -> Unit,
    onRegistrationSerialChange: (Int, String) -> Unit,
    onRcDocumentUploaded: (Int) -> Unit,
    onInsuranceDocumentUploaded: (Int) -> Unit,
    onTpiCertificateUploaded: (Int) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "${index + 1} Machine",
            style = RentalMachineListingTypography.machineSectionTitle,
            color = L2BColors.Neutral1,
        )

        MachineExposedDropdown(
            value = machine.machineryName,
            placeholder = "Name of machinery *",
            options = MachineryCatalog.machineryNames,
            expanded = uiState.expandedMachineIndex == index &&
                uiState.expandedField == RentalMachineDropdownField.MachineryName,
            onExpandedChange = { onDropdownExpandedChange(index, RentalMachineDropdownField.MachineryName, it) },
            onOptionSelected = { onMachineryNameSelected(index, it) },
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapMachineTitleToFields),
        )

        MachineExposedDropdown(
            value = machine.machineryCapacity,
            placeholder = "Capacity of machinery *",
            options = MachineryCatalog.capacities,
            expanded = uiState.expandedMachineIndex == index &&
                uiState.expandedField == RentalMachineDropdownField.MachineryCapacity,
            onExpandedChange = { onDropdownExpandedChange(index, RentalMachineDropdownField.MachineryCapacity, it) },
            onOptionSelected = { onMachineryCapacitySelected(index, it) },
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapBetweenFields),
        )

        MachineExposedDropdown(
            value = machine.machineryVariant,
            placeholder = "Name of machinery *",
            options = MachineryCatalog.variants,
            expanded = uiState.expandedMachineIndex == index &&
                uiState.expandedField == RentalMachineDropdownField.MachineryVariant,
            onExpandedChange = { onDropdownExpandedChange(index, RentalMachineDropdownField.MachineryVariant, it) },
            onOptionSelected = { onMachineryVariantSelected(index, it) },
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapBetweenFields),
        )

        L2BOutlinedTextField(
            value = machine.registrationSerialNo,
            onValueChange = { onRegistrationSerialChange(index, it) },
            placeholder = "Registration / Serial no. *",
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapBetweenFields),
        )

        DocumentUploadField(
            title = if (machine.hasRcDocument) "RC document uploaded" else "Upload RC document *",
            uploaded = machine.hasRcDocument,
            onClick = { onRcDocumentUploaded(index) },
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapBetweenFields),
        )

        DocumentUploadField(
            title = if (machine.hasInsuranceDocument) {
                "Insurance document uploaded"
            } else {
                "Upload Insurance document *"
            },
            uploaded = machine.hasInsuranceDocument,
            onClick = { onInsuranceDocumentUploaded(index) },
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapBetweenFields),
        )

        DocumentUploadField(
            title = if (machine.hasTpiCertificate) {
                "TPI certificate document uploaded"
            } else {
                "Upload TPI certificate document *"
            },
            uploaded = machine.hasTpiCertificate,
            onClick = { onTpiCertificateUploaded(index) },
            modifier = Modifier.padding(top = RentalMachineListingLayout.gapBetweenFields),
        )
    }
}

@Composable
private fun RentalMachineListingTopBar(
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
                    width = RentalMachineListingLayout.headerIconWidth,
                    height = RentalMachineListingLayout.headerIconHeight,
                )
                .clickable(onClick = onBack),
        )
        Text(
            text = "List all your machineries",
            style = RentalMachineListingTypography.screenTitle,
            color = L2BColors.Neutral1,
            modifier = Modifier.padding(start = RentalMachineListingLayout.headerIconToTitle),
        )
    }
}

@Composable
private fun RentalMachineListingProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Box(modifier = modifier.height(RentalMachineListingLayout.progressHeight)) {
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
private fun MachineExposedDropdown(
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
        label = "machineDropdownChevron",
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
                style = RentalMachineListingTypography.dropdownValue,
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
                    .padding(start = RentalMachineListingLayout.dropdownLabelToChevron)
                    .size(L2BDimens.iconSizeSmall)
                    .rotate(chevronRotation),
            )
        }
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            modifier = Modifier.offset(y = RentalMachineListingLayout.dropdownMenuGap),
            containerColor = L2BColors.White,
            tonalElevation = 0.dp,
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = option,
                            style = if (value == option) {
                                RentalMachineListingTypography.dropdownOptionSelected
                            } else {
                                RentalMachineListingTypography.dropdownOption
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
private fun DocumentUploadField(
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
                style = RentalMachineListingTypography.uploadTitle,
                color = if (uploaded) L2BColors.Success1 else L2BColors.Neutral4,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (!uploaded) {
                Text(
                    text = "( upto 6mb jpeg, pdf )",
                    style = RentalMachineListingTypography.uploadHint,
                    color = L2BColors.Neutral4,
                    modifier = Modifier.padding(top = RentalMachineListingLayout.uploadHintTop),
                )
            }
        }
        Icon(
            imageVector = Icons.Outlined.FileUpload,
            contentDescription = "Upload document",
            tint = if (uploaded) L2BColors.Success1 else L2BColors.Neutral3,
            modifier = Modifier.size(RentalMachineListingLayout.uploadIconSize),
        )
    }
}

private fun openSupportContact(context: android.content.Context) {
    val supportUri = Uri.parse("tel:+911800000000")
    context.startActivity(Intent(Intent.ACTION_DIAL, supportUri))
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalMachineListingScreenPreview() {
    AppTheme {
        RentalMachineListingContent(
            uiState = RentalMachineListingUiState(
                machines = listOf(
                    RentalMachineEntry(
                        machineryName = "Excavator",
                        machineryCapacity = "10 Tonnes",
                        machineryVariant = "14-16 ft",
                        registrationSerialNo = "KA03AP4555",
                        hasRcDocument = true,
                    ),
                    RentalMachineEntry(),
                ),
            ),
            onBack = {},
            onDropdownExpandedChange = { _, _, _ -> },
            onMachineryNameSelected = { _, _ -> },
            onMachineryCapacitySelected = { _, _ -> },
            onMachineryVariantSelected = { _, _ -> },
            onRegistrationSerialChange = { _, _ -> },
            onRcDocumentUploaded = {},
            onInsuranceDocumentUploaded = {},
            onTpiCertificateUploaded = {},
            onContactUsToRegister = {},
            onContinue = {},
            onSelfOperatorNoSkill = {},
            onSelfOperatorHasSkill = {},
            onSkipKyc = {},
            onCompleteKyc = {},
        )
    }
}

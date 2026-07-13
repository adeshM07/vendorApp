package com.l2b.showcase.screens.onboarding.presentation.screen.rental

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.l2b.showcase.foundation.theme.AppTheme
import com.l2b.showcase.screens.onboarding.domain.model.RentalSkillEntry
import com.l2b.showcase.screens.onboarding.domain.model.SkillCatalog
import com.l2b.showcase.foundation.components.input.L2BDocumentUploadField
import com.l2b.showcase.screens.onboarding.presentation.screen.skills.SkillExposedDropdown
import com.l2b.showcase.screens.onboarding.presentation.screen.skills.SkillSectionHeader
import com.l2b.showcase.screens.onboarding.presentation.screen.skills.SkillsListingConfig
import com.l2b.showcase.screens.onboarding.presentation.screen.skills.SkillsListingLayout
import com.l2b.showcase.screens.onboarding.presentation.screen.skills.SkillsListingShell
import com.l2b.showcase.screens.onboarding.presentation.state.RentalSkillDropdownField
import com.l2b.showcase.screens.onboarding.presentation.state.RentalVendorSkillsListingForm

@Composable
fun RentalVendorSkillsListingScreen(
    onBack: () -> Unit = {},
    onSkipKyc: () -> Unit = {},
    onCompleteKyc: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    RentalVendorSkillsListingContent(
        uiState = RentalVendorSkillsListingForm(
                skills = listOf(
                    RentalSkillEntry(
                        skillName = "Excavator",
                        capacity = "10 Tonnes - 40 Tonnes",
                        hasDlDocument = true,
                    ),
                    RentalSkillEntry(
                        skillName = "Crane",
                        capacity = "10 Tonnes",
                        hasDlDocument = true,
                    ),
                ),
            ),
        onBack = onBack,
        onDropdownExpandedChange = { _, _, _ -> },
        onSkillNameSelected = { _, _ -> },
        onCapacitySelected = { _, _ -> },
        onDlDocumentUploaded = { _ -> },
        onAddSkill = {},
        onRemoveSkill = { _ -> },
        onContinue = {},
        onSkipKyc = {},
        onCompleteKyc = {},
    )
}


@Composable
private fun RentalVendorSkillsListingContent(
    uiState: RentalVendorSkillsListingForm,
    onBack: () -> Unit,
    onDropdownExpandedChange: (Int, RentalSkillDropdownField, Boolean) -> Unit,
    onSkillNameSelected: (Int, String) -> Unit,
    onCapacitySelected: (Int, String) -> Unit,
    onDlDocumentUploaded: (Int) -> Unit,
    onAddSkill: () -> Unit,
    onRemoveSkill: (Int) -> Unit,
    onContinue: () -> Unit,
    onSkipKyc: () -> Unit,
    onCompleteKyc: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val config = SkillsListingConfig.Vendor

    Box(modifier = modifier.fillMaxSize()) {
        SkillsListingShell(
            config = config,
            canContinue = uiState.canContinue,
            onBack = onBack,
            onContinue = onContinue,
            onAddSkill = onAddSkill,
        ) {
            uiState.skills.forEachIndexed { index, skill ->
                if (index > 0) {
                    Spacer(modifier = Modifier.height(SkillsListingLayout.gapBetweenSkillSections))
                }
                RentalSkillEntrySection(
                    index = index,
                    skill = skill,
                    uiState = uiState,
                    config = config,
                    onDropdownExpandedChange = onDropdownExpandedChange,
                    onSkillNameSelected = onSkillNameSelected,
                    onCapacitySelected = onCapacitySelected,
                    onDlDocumentUploaded = onDlDocumentUploaded,
                    onRemoveSkill = onRemoveSkill,
                )
            }
        }

        if (uiState.showSuccessDialog) {
            MachineSuccessfullyAddedDialog(
                title = OnboardingSuccessDialogTitles.SKILLS,
                onSkip = onSkipKyc,
                onCompleteKyc = onCompleteKyc,
            )
        }
    }
}

@Composable
private fun RentalSkillEntrySection(
    index: Int,
    skill: RentalSkillEntry,
    uiState: RentalVendorSkillsListingForm,
    config: SkillsListingConfig,
    onDropdownExpandedChange: (Int, RentalSkillDropdownField, Boolean) -> Unit,
    onSkillNameSelected: (Int, String) -> Unit,
    onCapacitySelected: (Int, String) -> Unit,
    onDlDocumentUploaded: (Int) -> Unit,
    onRemoveSkill: (Int) -> Unit,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        SkillSectionHeader(
            title = config.skillSectionTitle(index),
            showRemove = uiState.canRemoveSkill,
            onRemove = { onRemoveSkill(index) },
        )

        SkillExposedDropdown(
            value = skill.skillName,
            placeholder = "Select Skills *",
            options = SkillCatalog.skillNames,
            expanded = uiState.expandedSkillIndex == index &&
                uiState.expandedField == RentalSkillDropdownField.SkillName,
            onExpandedChange = {
                onDropdownExpandedChange(index, RentalSkillDropdownField.SkillName, it)
            },
            onOptionSelected = { onSkillNameSelected(index, it) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapSkillTitleToFields),
        )

        SkillExposedDropdown(
            value = skill.capacity,
            placeholder = "Capacity of machinery *",
            options = SkillCatalog.capacities,
            expanded = uiState.expandedSkillIndex == index &&
                uiState.expandedField == RentalSkillDropdownField.Capacity,
            onExpandedChange = {
                onDropdownExpandedChange(index, RentalSkillDropdownField.Capacity, it)
            },
            onOptionSelected = { onCapacitySelected(index, it) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapBetweenFields),
        )

        L2BDocumentUploadField(
            label = "Upload DL document *",
            uploaded = skill.hasDlDocument,
            uploadedLabel = if (skill.hasDlDocument) "File name .pdf" else null,
            onClick = { onDlDocumentUploaded(index) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapBetweenFields),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun RentalVendorSkillsListingScreenPreview() {
    AppTheme {
        RentalVendorSkillsListingContent(
            uiState = RentalVendorSkillsListingForm(
                skills = listOf(
                    RentalSkillEntry(
                        skillName = "Excavator",
                        capacity = "10 Tonnes - 40 Tonnes",
                        hasDlDocument = true,
                    ),
                    RentalSkillEntry(
                        skillName = "Crane",
                        capacity = "10 Tonnes",
                        hasDlDocument = true,
                    ),
                ),
            ),
            onBack = {},
            onDropdownExpandedChange = { _, _, _ -> },
            onSkillNameSelected = { _, _ -> },
            onCapacitySelected = { _, _ -> },
            onDlDocumentUploaded = {},
            onAddSkill = {},
            onRemoveSkill = {},
            onContinue = {},
            onSkipKyc = {},
            onCompleteKyc = {},
        )
    }
}

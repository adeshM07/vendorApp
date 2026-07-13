package com.l2b.vendor.feature.onboarding.presentation.screen.operator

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
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.feature.onboarding.domain.model.ExperienceCatalog
import com.l2b.vendor.feature.onboarding.domain.model.OperatorSkillEntry
import com.l2b.vendor.feature.onboarding.domain.model.SkillCatalog
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.MachineSuccessfullyAddedDialog
import com.l2b.vendor.feature.onboarding.presentation.screen.rental.OnboardingSuccessDialogTitles
import com.l2b.vendor.core.designsystem.components.input.L2BDocumentUploadField
import com.l2b.vendor.feature.onboarding.presentation.screen.skills.SkillExposedDropdown
import com.l2b.vendor.feature.onboarding.presentation.screen.skills.SkillSectionHeader
import com.l2b.vendor.feature.onboarding.presentation.screen.skills.SkillsListingConfig
import com.l2b.vendor.feature.onboarding.presentation.screen.skills.SkillsListingLayout
import com.l2b.vendor.feature.onboarding.presentation.screen.skills.SkillsListingShell
import com.l2b.vendor.feature.onboarding.presentation.state.OperatorSkillDropdownField
import com.l2b.vendor.feature.onboarding.presentation.state.OperatorSkillsListingUiState
import com.l2b.vendor.feature.onboarding.presentation.viewmodel.OperatorSkillsListingViewModel

@Composable
fun OperatorSkillsListingScreen(
    onBack: () -> Unit,
    onSkipKyc: () -> Unit,
    onCompleteKyc: () -> Unit,
    onProfileSkillsSaved: () -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: OperatorSkillsListingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OperatorSkillsListingContent(
        uiState = uiState,
        fromProfile = viewModel.fromProfile,
        onBack = onBack,
        onDropdownExpandedChange = viewModel::onDropdownExpandedChange,
        onSkillNameSelected = viewModel::onSkillNameSelected,
        onCapacitySelected = viewModel::onCapacitySelected,
        onExperienceSelected = viewModel::onExperienceSelected,
        onDlFrontDocumentUploaded = viewModel::onDlFrontDocumentUploaded,
        onDlBackDocumentUploaded = viewModel::onDlBackDocumentUploaded,
        onAddSkill = viewModel::onAddSkill,
        onRemoveSkill = viewModel::onRemoveSkill,
        onContinue = { viewModel.onContinue(onProfileSkillsSaved) },
        onSkipKyc = { viewModel.onSkipKyc(onSkipKyc) },
        onCompleteKyc = { viewModel.onCompleteKyc(onCompleteKyc) },
        modifier = modifier,
    )
}

@Composable
private fun OperatorSkillsListingContent(
    uiState: OperatorSkillsListingUiState,
    fromProfile: Boolean,
    onBack: () -> Unit,
    onDropdownExpandedChange: (Int, OperatorSkillDropdownField, Boolean) -> Unit,
    onSkillNameSelected: (Int, String) -> Unit,
    onCapacitySelected: (Int, String) -> Unit,
    onExperienceSelected: (Int, String) -> Unit,
    onDlFrontDocumentUploaded: (Int) -> Unit,
    onDlBackDocumentUploaded: (Int) -> Unit,
    onAddSkill: () -> Unit,
    onRemoveSkill: (Int) -> Unit,
    onContinue: () -> Unit,
    onSkipKyc: () -> Unit,
    onCompleteKyc: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val config = if (fromProfile) {
        SkillsListingConfig.OperatorProfile
    } else {
        SkillsListingConfig.Operator
    }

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
                OperatorSkillEntrySection(
                    index = index,
                    skill = skill,
                    uiState = uiState,
                    config = config,
                    onDropdownExpandedChange = onDropdownExpandedChange,
                    onSkillNameSelected = onSkillNameSelected,
                    onCapacitySelected = onCapacitySelected,
                    onExperienceSelected = onExperienceSelected,
                    onDlFrontDocumentUploaded = onDlFrontDocumentUploaded,
                    onDlBackDocumentUploaded = onDlBackDocumentUploaded,
                    onRemoveSkill = onRemoveSkill,
                )
            }
        }

        if (!fromProfile && uiState.showSuccessDialog) {
            MachineSuccessfullyAddedDialog(
                title = OnboardingSuccessDialogTitles.SKILLS,
                onSkip = onSkipKyc,
                onCompleteKyc = onCompleteKyc,
            )
        }
    }
}

@Composable
private fun OperatorSkillEntrySection(
    index: Int,
    skill: OperatorSkillEntry,
    uiState: OperatorSkillsListingUiState,
    config: SkillsListingConfig,
    onDropdownExpandedChange: (Int, OperatorSkillDropdownField, Boolean) -> Unit,
    onSkillNameSelected: (Int, String) -> Unit,
    onCapacitySelected: (Int, String) -> Unit,
    onExperienceSelected: (Int, String) -> Unit,
    onDlFrontDocumentUploaded: (Int) -> Unit,
    onDlBackDocumentUploaded: (Int) -> Unit,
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
                uiState.expandedField == OperatorSkillDropdownField.SkillName,
            onExpandedChange = {
                onDropdownExpandedChange(index, OperatorSkillDropdownField.SkillName, it)
            },
            onOptionSelected = { onSkillNameSelected(index, it) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapSkillTitleToFields),
        )

        SkillExposedDropdown(
            value = skill.capacity,
            placeholder = "Capacity of machinery *",
            options = SkillCatalog.capacities,
            expanded = uiState.expandedSkillIndex == index &&
                uiState.expandedField == OperatorSkillDropdownField.Capacity,
            onExpandedChange = {
                onDropdownExpandedChange(index, OperatorSkillDropdownField.Capacity, it)
            },
            onOptionSelected = { onCapacitySelected(index, it) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapBetweenFields),
        )

        SkillExposedDropdown(
            value = skill.experience,
            placeholder = "Experience *",
            options = ExperienceCatalog.options,
            expanded = uiState.expandedSkillIndex == index &&
                uiState.expandedField == OperatorSkillDropdownField.Experience,
            onExpandedChange = {
                onDropdownExpandedChange(index, OperatorSkillDropdownField.Experience, it)
            },
            onOptionSelected = { onExperienceSelected(index, it) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapBetweenFields),
        )

        L2BDocumentUploadField(
            label = "Upload front side DL document *",
            uploaded = skill.hasDlFrontDocument,
            uploadedLabel = if (skill.hasDlFrontDocument) "File name .pdf" else null,
            onClick = { onDlFrontDocumentUploaded(index) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapBetweenFields),
        )

        L2BDocumentUploadField(
            label = "Upload back side DL document *",
            uploaded = skill.hasDlBackDocument,
            uploadedLabel = if (skill.hasDlBackDocument) "File name .pdf" else null,
            onClick = { onDlBackDocumentUploaded(index) },
            modifier = Modifier.padding(top = SkillsListingLayout.gapBetweenFields),
        )
    }
}

@Preview(showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
private fun OperatorSkillsListingScreenPreview() {
    AppTheme {
        OperatorSkillsListingContent(
            uiState = OperatorSkillsListingUiState(
                skills = listOf(
                    OperatorSkillEntry(
                        skillName = "Excavator",
                        capacity = "10 Tonnes - 40 Tonnes",
                        experience = "3 - 5 years",
                        hasDlFrontDocument = true,
                        hasDlBackDocument = true,
                    ),
                ),
            ),
            fromProfile = false,
            onBack = {},
            onDropdownExpandedChange = { _, _, _ -> },
            onSkillNameSelected = { _, _ -> },
            onCapacitySelected = { _, _ -> },
            onExperienceSelected = { _, _ -> },
            onDlFrontDocumentUploaded = {},
            onDlBackDocumentUploaded = {},
            onAddSkill = {},
            onRemoveSkill = {},
            onContinue = {},
            onSkipKyc = {},
            onCompleteKyc = {},
        )
    }
}

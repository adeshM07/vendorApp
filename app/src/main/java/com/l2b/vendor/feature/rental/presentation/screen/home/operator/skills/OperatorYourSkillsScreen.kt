package com.l2b.vendor.feature.rental.presentation.screen.home.operator.skills

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.data.mock.OperatorYourSkillsMockData
import com.l2b.vendor.feature.rental.presentation.state.OperatorListedSkill
import com.l2b.vendor.feature.rental.presentation.state.OperatorYourSkillsUiState
import com.l2b.vendor.feature.rental.presentation.viewmodel.OperatorYourSkillsViewModel

private val cardGap = 12.dp

@Composable
fun OperatorYourSkillsScreen(
    onBackClick: () -> Unit,
    onAddSkillsClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OperatorYourSkillsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OperatorYourSkillsContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onAddSkillsClick = onAddSkillsClick,
        onSkillRevealed = viewModel::onSkillRevealed,
        onSkillActionsHidden = viewModel::onSkillActionsHidden,
        onDeleteSkill = viewModel::onDeleteSkill,
        modifier = modifier,
    )
}

@Composable
private fun OperatorYourSkillsContent(
    uiState: OperatorYourSkillsUiState,
    onBackClick: () -> Unit,
    onAddSkillsClick: () -> Unit,
    onSkillRevealed: (String) -> Unit,
    onSkillActionsHidden: () -> Unit,
    onDeleteSkill: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(
                title = "Your Skills",
                onBackClick = onBackClick,
                outlinedActionText = "Add Skills",
                onOutlinedActionClick = onAddSkillsClick,
            )
        },
    ) { innerPadding ->
        if (uiState.skills.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "No skills added yet",
                    style = L2BTheme.typography.subTitle,
                    color = L2BColors.Neutral3,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = L2BDimens.screenPadding),
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(
                    horizontal = L2BDimens.screenPadding,
                    vertical = L2BDimens.spacingMd,
                ),
                verticalArrangement = Arrangement.spacedBy(cardGap),
            ) {
                items(
                    items = uiState.skills,
                    key = { it.id },
                ) { skill ->
                    OperatorSkillSwipeableCard(
                        revealed = uiState.revealedSkillId == skill.id,
                        onRevealRequest = { onSkillRevealed(skill.id) },
                        onHideRequest = onSkillActionsHidden,
                        onDeleteClick = { onDeleteSkill(skill.id) },
                    ) {
                        OperatorSkillCardContent(skill = skill)
                    }
                }
            }
        }
    }
}

@Composable
private fun OperatorSkillCardContent(
    skill: OperatorListedSkill,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(L2BDimens.cardPadding),
        verticalArrangement = Arrangement.spacedBy(L2BDimens.spacingSm),
    ) {
        OperatorSkillDetailRow(label = "Machine", value = skill.machine)
        OperatorSkillDetailRow(label = skill.capacityLabel, value = skill.capacityValue)
        OperatorSkillDetailRow(label = "Experience", value = skill.experience)
        OperatorSkillDetailRow(label = "DL No", value = skill.dlNumber)
    }
}

@Composable
private fun OperatorSkillDetailRow(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top,
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = value,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
            textAlign = TextAlign.End,
            modifier = Modifier.padding(start = L2BDimens.spacingMd),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun OperatorYourSkillsScreenPreview() {
    AppTheme {
        OperatorYourSkillsContent(
            uiState = OperatorYourSkillsUiState(
                skills = OperatorYourSkillsMockData.listedSkills(),
            ),
            onBackClick = {},
            onAddSkillsClick = {},
            onSkillRevealed = {},
            onSkillActionsHidden = {},
            onDeleteSkill = {},
        )
    }
}

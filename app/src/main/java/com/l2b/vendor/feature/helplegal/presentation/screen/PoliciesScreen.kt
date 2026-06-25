package com.l2b.vendor.feature.helplegal.presentation.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.components.card.L2BElevatedListCard
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.ui.scaffold.L2BScreenScaffold
import com.l2b.vendor.feature.helplegal.data.mock.PoliciesMockData
import com.l2b.vendor.feature.helplegal.domain.model.PolicySection
import com.l2b.vendor.feature.helplegal.domain.model.PolicySubsection

private object PoliciesLayout {
    val screenPadding = 16.dp
    val cardGap = 12.dp
    val sectionTitleBottomSpacing = 8.dp
    val paragraphSpacing = 8.dp
    val subsectionTopSpacing = 12.dp
    val bulletSpacing = 6.dp
}

@Composable
fun PoliciesScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    sections: List<PolicySection> = PoliciesMockData.sections(),
) {
    L2BScreenScaffold(
        title = "Policies",
        onBackClick = onBackClick,
        modifier = modifier,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = PoliciesLayout.screenPadding,
                end = PoliciesLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(PoliciesLayout.cardGap),
        ) {
            items(sections, key = { it.title }) { section ->
                PolicySectionCard(section = section)
            }
        }
    }
}

@Composable
private fun PolicySectionCard(
    section: PolicySection,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(modifier = modifier) {
        Text(
            text = section.title,
            style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        section.paragraphs.forEachIndexed { index, paragraph ->
            Text(
                text = paragraph,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(
                    top = if (index == 0) {
                        PoliciesLayout.sectionTitleBottomSpacing
                    } else {
                        PoliciesLayout.paragraphSpacing
                    },
                ),
            )
        }
        section.subsections.forEachIndexed { index, subsection ->
            PolicySubsectionBlock(
                subsection = subsection,
                modifier = Modifier.padding(
                    top = if (section.paragraphs.isEmpty() && index == 0) {
                        PoliciesLayout.sectionTitleBottomSpacing
                    } else {
                        PoliciesLayout.subsectionTopSpacing
                    },
                ),
            )
        }
    }
}

@Composable
private fun PolicySubsectionBlock(
    subsection: PolicySubsection,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = subsection.title,
            style = L2BTheme.typography.subTitle.copy(fontWeight = FontWeight.SemiBold),
            color = L2BColors.Neutral1,
        )
        subsection.bullets.forEachIndexed { index, bullet ->
            Text(
                text = "• $bullet",
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(
                    top = if (index == 0) {
                        PoliciesLayout.sectionTitleBottomSpacing
                    } else {
                        PoliciesLayout.bulletSpacing
                    },
                ),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PoliciesScreenPreview() {
    AppTheme {
        PoliciesScreen(onBackClick = {})
    }
}

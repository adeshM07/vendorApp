package com.l2b.vendor.feature.helplegal.presentation.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import com.l2b.vendor.feature.helplegal.data.mock.FaqMockData
import com.l2b.vendor.feature.helplegal.domain.model.FaqItem

private object FaqLayout {
    val screenPadding = 16.dp
    val cardGap = 12.dp
    val answerTopSpacing = 8.dp
}

@Composable
fun FaqScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    items: List<FaqItem> = FaqMockData.items(),
) {
    var expandedItemId by rememberSaveable { mutableStateOf(items.firstOrNull()?.id) }

    L2BScreenScaffold(
        title = "FAQs",
        onBackClick = onBackClick,
        containerColor = L2BColors.White,
        modifier = modifier,
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = FaqLayout.screenPadding,
                end = FaqLayout.screenPadding,
                top = L2BDimens.spacingMd,
                bottom = L2BDimens.spacingXl,
            ),
            verticalArrangement = Arrangement.spacedBy(FaqLayout.cardGap),
        ) {
            items(items, key = { it.id }) { item ->
                FaqAccordionCard(
                    item = item,
                    expanded = expandedItemId == item.id,
                    onToggle = {
                        expandedItemId = if (expandedItemId == item.id) null else item.id
                    },
                )
            }
        }
    }
}

@Composable
private fun FaqAccordionCard(
    item: FaqItem,
    expanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    L2BElevatedListCard(
        modifier = modifier
            .fillMaxWidth()
            .animateContentSize(),
        onClick = onToggle,
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = item.question,
                style = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),
                color = L2BColors.Neutral1,
                modifier = Modifier
                    .weight(1f)
                    .padding(end = L2BDimens.spacingSm),
            )
            Icon(
                imageVector = if (expanded) {
                    Icons.Default.KeyboardArrowUp
                } else {
                    Icons.Default.KeyboardArrowDown
                },
                contentDescription = if (expanded) "Collapse" else "Expand",
                tint = L2BColors.Neutral2,
                modifier = Modifier.size(L2BDimens.iconSize),
            )
        }
        if (expanded) {
            Text(
                text = item.answer,
                style = L2BTheme.typography.subTitle,
                color = L2BColors.Neutral2,
                modifier = Modifier.padding(top = FaqLayout.answerTopSpacing),
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FaqScreenPreview() {
    AppTheme {
        FaqScreen(onBackClick = {})
    }
}

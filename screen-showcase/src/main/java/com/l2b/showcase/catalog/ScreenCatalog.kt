package com.l2b.showcase.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.l2b.showcase.foundation.components.navigation.L2BTopBar
import com.l2b.showcase.foundation.theme.L2BColors
import com.l2b.showcase.foundation.theme.L2BTheme

@Composable
fun ScreenCatalog(onOpenScreen: (String) -> Unit, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = L2BColors.White,
        topBar = {
            L2BTopBar(title = "Screen Showcase", onBackClick = null, containerColor = L2BColors.White)
        },
    ) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding)) {
            ScreenRegistry.grouped.forEach { (group, entries) ->
                item {
                    Text(
                        group.replaceFirstChar { it.uppercase() },
                        style = L2BTheme.typography.title.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    )
                }
                items(entries) { entry ->
                    Column(
                        Modifier.fillMaxWidth().clickable { onOpenScreen(entry.route) }
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                    ) { Text(entry.title, style = L2BTheme.typography.subTitle) }
                    HorizontalDivider()
                }
            }
        }
    }
}

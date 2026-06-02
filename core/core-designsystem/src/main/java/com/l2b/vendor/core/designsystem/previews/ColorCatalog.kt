package com.l2b.vendor.core.designsystem.previews

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors

@Composable
fun ColorCatalog(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Text("L2B Color System", style = MaterialTheme.typography.headlineSmall)
        colorSection("Base", listOf("Black" to L2BColors.Black, "White" to L2BColors.White))
        colorSection(
            "Neutral",
            listOf(
                "Neutral 1" to L2BColors.Neutral1,
                "Neutral 2" to L2BColors.Neutral2,
                "Neutral 3" to L2BColors.Neutral3,
                "Neutral 4" to L2BColors.Neutral4,
                "Neutral 5" to L2BColors.Neutral5,
                "Neutral 6" to L2BColors.Neutral6,
                "Neutral 7" to L2BColors.Neutral7,
                "Neutral 8" to L2BColors.Neutral8,
            ),
        )
        colorSection(
            "Primary",
            listOf(
                "Primary 1" to L2BColors.Primary1,
                "Primary 2" to L2BColors.Primary2,
                "Primary 3" to L2BColors.Primary3,
                "Primary 4" to L2BColors.Primary4,
                "Primary 5" to L2BColors.Primary5,
            ),
        )
        colorSection(
            "Auxiliary",
            listOf(
                "Auxiliary 1" to L2BColors.Auxiliary1,
                "Auxiliary 2" to L2BColors.Auxiliary2,
                "Auxiliary 3" to L2BColors.Auxiliary3,
                "Auxiliary 4" to L2BColors.Auxiliary4,
                "Auxiliary 5" to L2BColors.Auxiliary5,
            ),
        )
        colorSection(
            "Danger",
            listOf(
                "Danger 1" to L2BColors.Danger1,
                "Danger 2" to L2BColors.Danger2,
                "Danger 3" to L2BColors.Danger3,
                "Danger 4" to L2BColors.Danger4,
            ),
        )
        colorSection(
            "Success",
            listOf(
                "Success 1" to L2BColors.Success1,
                "Success 2" to L2BColors.Success2,
                "Success 3" to L2BColors.Success3,
                "Success 4" to L2BColors.Success4,
            ),
        )
    }
}

@Composable
private fun colorSection(title: String, swatches: List<Pair<String, Color>>) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        swatches.forEach { (label, color) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(color),
                )
                Text(label, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ColorCatalogPreview() {
    AppTheme { ColorCatalog() }
}
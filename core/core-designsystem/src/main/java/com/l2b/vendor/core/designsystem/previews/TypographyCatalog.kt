package com.l2b.vendor.core.designsystem.previews

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun TypographyCatalog(modifier: Modifier = Modifier) {
    val typography = L2BTheme.typography
    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = "L2B Typography (Exo)",
            style = typography.pageTitle,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text(
            text = "Font: Exo",
            style = typography.subTitle,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 12.dp),
        )
        typographyRow("Page Title", "Page title", typography.pageTitle)
        typographyRow("Title", "Title", typography.title)
        typographyRow("Sub Title", "Sub title", typography.subTitle)
        typographyRow("Heading", "Heading", typography.heading)
        typographyRow("Sub Heading", "Sub heading", typography.subHeading)
        typographyRow("Body 1", "Body 1", typography.body1)
        typographyRow("Body", "Body", typography.body)
        typographyRow("Switcher Text", "Switcher Text", typography.switcher)
        typographyRow("Heading Tab", "Heading tab", typography.headingTab)
        typographyRow("Sub Heading Tab", "Sub heading Tab", typography.subHeadingTab)
    }
}

@Composable
private fun typographyRow(
    label: String,
    sample: String,
    style: TextStyle,
) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(
            text = "$label · ${style.fontSize.value.toInt()}sp",
            style = L2BTheme.typography.subHeading,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = sample,
            style = style,
            color = MaterialTheme.colorScheme.onBackground,
        )
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun TypographyCatalogPreview() {
    AppTheme {
        TypographyCatalog()
    }
}

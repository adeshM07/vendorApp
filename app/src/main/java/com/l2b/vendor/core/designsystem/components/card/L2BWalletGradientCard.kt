package com.l2b.vendor.core.designsystem.components.card

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BShapes
import com.l2b.vendor.core.designsystem.theme.L2BTheme

@Composable
fun L2BWalletGradientCard(
    label: String,
    amount: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(L2BColors.Primary2, L2BColors.Primary1),
                ),
                shape = L2BShapes.card,
            )
            .padding(L2BDimens.cardPadding),
    ) {
        Text(
            text = label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.White,
        )
        Text(
            text = amount,
            style = L2BTheme.typography.pageTitle,
            color = L2BColors.White,
            modifier = Modifier.padding(top = L2BDimens.spacingXs),
        )
    }
}

package com.l2b.vendor.core.designsystem.components.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowLeft
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import com.l2b.vendor.core.designsystem.components.button.L2BIconButton
import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** Order / booking detail top bar with optional subtitle (machine spec line). */
@Composable
fun L2BOrderDetailTopBar(
    title: String,
    onBackClick: () -> Unit,
    onHelpClick: () -> Unit,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = L2BColors.White,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = L2BDimens.topBarHeight)
                .padding(horizontal = L2BDimens.spacingSm, vertical = L2BDimens.spacingXs),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            L2BIconButton(
                icon = Icons.AutoMirrored.Outlined.KeyboardArrowLeft,
                onClick = onBackClick,
                contentDescription = "Back",
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = L2BDimens.spacingXs),
            ) {
                Text(
                    text = title,
                    style = L2BTheme.typography.title.copy(fontSize = 20.sp),
                    color = L2BColors.Neutral1,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle,
                        style = L2BTheme.typography.subTitle,
                        color = L2BColors.Neutral3,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            L2BOutlinedButton(
                text = "Help",
                onClick = onHelpClick,
                modifier = Modifier.height(L2BDimens.buttonHeightSmall),
            )
        }
    }
}

package com.l2b.vendor.core.designsystem.components.navigation



import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.padding

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.unit.sp

import com.l2b.vendor.core.designsystem.theme.L2BColors

import com.l2b.vendor.core.designsystem.theme.L2BDimens

import com.l2b.vendor.core.designsystem.theme.L2BTheme

import com.l2b.vendor.core.ui.components.button.L2BHelpButton

import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout



/** Order / booking detail top bar with optional subtitle (machine spec line). */

@Composable

fun L2BOrderDetailTopBar(

    title: String,

    onBackClick: () -> Unit,

    onHelpClick: () -> Unit,

    modifier: Modifier = Modifier,

    subtitle: String? = null,

) {

    L2BTopBarLayout(

        modifier = modifier,

        containerColor = L2BColors.White,

    ) {

        L2BTopBarBackButton(onClick = onBackClick)

        Column(

            modifier = Modifier

                .weight(1f)

                .padding(start = L2BDimens.topBarBackTitleGap),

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

        L2BHelpButton(

            onClick = onHelpClick,

            compact = true,

        )

    }

}



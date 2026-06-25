package com.l2b.vendor.core.designsystem.components.navigation



import androidx.compose.foundation.layout.Row

import androidx.compose.foundation.layout.Spacer

import androidx.compose.foundation.layout.height

import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.width

import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Text

import androidx.compose.runtime.Composable

import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.text.TextStyle

import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.text.style.TextOverflow

import androidx.compose.ui.unit.sp

import com.l2b.vendor.core.designsystem.components.button.L2BOutlinedButton

import com.l2b.vendor.core.designsystem.theme.L2BColors

import com.l2b.vendor.core.designsystem.theme.L2BDimens

import com.l2b.vendor.core.designsystem.theme.L2BTheme

import com.l2b.vendor.core.ui.components.button.L2BHelpButton

import com.l2b.vendor.core.ui.components.navigation.L2BTopBarLayout



/**

 * App top bar with status-bar inset handling for edge-to-edge layouts.

 *

 * Apply on [androidx.compose.material3.Scaffold] `topBar` or inside screen headers.

 * Do not add extra [statusBarsPadding] when using this component.

 */

@Composable

fun L2BTopBar(

    title: String,

    modifier: Modifier = Modifier,

    onBackClick: (() -> Unit)? = null,

    onHelpClick: (() -> Unit)? = null,

    outlinedActionText: String? = null,

    onOutlinedActionClick: (() -> Unit)? = null,

    containerColor: Color = MaterialTheme.colorScheme.surface,

    titleStyle: TextStyle? = null,

    titleColor: Color = MaterialTheme.colorScheme.onBackground,

    reserveLeadingSpaceWhenNoBack: Boolean = false,

) {

    val resolvedTitleStyle = titleStyle ?: L2BTheme.typography.title.copy(

        fontSize = 20.sp,

        fontWeight = FontWeight.SemiBold,

    )

    val hasLeadingSlot = onBackClick != null || reserveLeadingSpaceWhenNoBack



    L2BTopBarLayout(

        modifier = modifier,

        containerColor = containerColor,

    ) {

        when {

            onBackClick != null -> L2BTopBarBackButton(onClick = onBackClick)

            reserveLeadingSpaceWhenNoBack -> {

                Spacer(modifier = Modifier.width(L2BDimens.topBarBackIconSize))

            }

        }

        Text(

            text = title,

            style = resolvedTitleStyle,

            color = titleColor,

            maxLines = 1,

            overflow = TextOverflow.Ellipsis,

            modifier = Modifier

                .weight(1f)

                .padding(

                    start = if (hasLeadingSlot) {

                        L2BDimens.topBarBackTitleGap

                    } else {

                        L2BDimens.spacingLg

                    },

                ),

        )

        if (outlinedActionText != null && onOutlinedActionClick != null) {

            L2BOutlinedButton(

                text = outlinedActionText,

                onClick = onOutlinedActionClick,

                modifier = Modifier.height(L2BDimens.buttonHeightSmall),

                contentColor = L2BColors.Neutral1,

                textStyle = L2BTheme.typography.title.copy(fontWeight = FontWeight.SemiBold),

            )

        } else if (onHelpClick != null) {

            L2BHelpButton(

                onClick = onHelpClick,

                compact = true,

            )

        }

    }

}



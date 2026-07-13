package com.l2b.vendor.core.ui.details

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BDimens
import com.l2b.vendor.core.designsystem.theme.L2BTheme

/** Customer experience rating and review text on completed order/booking detail. */
@Composable
fun L2BCustomerReviewBlock(
    rating: Float,
    reviewText: String,
    modifier: Modifier = Modifier,
    title: String = "How was your experience ?",
    @DrawableRes deliveryProofImageRes: Int? = null,
    onDeliveryProofViewClick: (() -> Unit)? = null,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = title,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral1,
        )
        L2BStarRatingDisplay(
            rating = rating,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        Text(
            text = reviewText,
            style = L2BTheme.typography.subHeading,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(top = L2BDimens.spacingSm),
        )
        if (deliveryProofImageRes != null && onDeliveryProofViewClick != null) {
            L2BDeliveryProofImageSection(
                imageRes = deliveryProofImageRes,
                onViewClick = onDeliveryProofViewClick,
                modifier = Modifier.padding(top = L2BDimens.spacingLg),
            )
        }
    }
}

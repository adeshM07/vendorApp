package com.l2b.vendor.feature.rental.presentation.screen.team

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.feature.rental.domain.model.TeamMemberStatus

private val statusDotSize = 8.dp

@Composable
internal fun TeamMemberStatusBadge(
    status: TeamMemberStatus,
    modifier: Modifier = Modifier,
) {
    val dotColor = when (status) {
        TeamMemberStatus.Active -> L2BColors.Success1
        TeamMemberStatus.TemporarilyDisabled -> L2BColors.Danger1
        TeamMemberStatus.Suspended -> L2BColors.Primary1
    }
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(statusDotSize)
                .clip(CircleShape)
                .background(dotColor),
        )
        Text(
            text = status.label,
            style = L2BTheme.typography.subTitle,
            color = L2BColors.Neutral3,
            modifier = Modifier.padding(start = 4.dp),
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun TeamMemberStatusBadgePreview() {
    AppTheme {
        TeamMemberStatusBadge(
            status = TeamMemberStatus.Active,
            modifier = Modifier.padding(8.dp),
        )
    }
}

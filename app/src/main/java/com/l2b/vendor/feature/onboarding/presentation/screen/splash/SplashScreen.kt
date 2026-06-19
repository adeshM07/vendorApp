package com.l2b.vendor.feature.onboarding.presentation.screen.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.l2b.vendor.app.MainActivity
import com.l2b.vendor.app.R
import com.l2b.vendor.core.designsystem.theme.AppTheme
import com.l2b.vendor.core.designsystem.theme.L2BColors
import kotlinx.coroutines.delay

private const val SPLASH_MIN_DISPLAY_MS = 2_000L

@Composable
fun SplashScreen(
    onFinished: () -> Unit,
    modifier: Modifier = Modifier,
    minDisplayMillis: Long = SPLASH_MIN_DISPLAY_MS,
) {
    val painter = painterResource(R.drawable.ic_splash_logo)
    val activity = LocalContext.current as? MainActivity

    LaunchedEffect(minDisplayMillis) {
        delay(minDisplayMillis)
        onFinished()
    }

    LaunchedEffect(activity) {
        activity?.onComposeSplashReady()
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(L2BColors.Primary1),
        contentAlignment = Alignment.Center,
    ) {
        val logoSize = (maxWidth * 0.72f).coerceAtMost(320.dp)

        Image(
            painter = painter,
            contentDescription = "L2B Partner App",
            modifier = Modifier
                .size(logoSize)
                .padding(horizontal = 32.dp),
            contentScale = ContentScale.Fit,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFEA405)
@Composable
private fun SplashScreenPreview() {
    AppTheme {
        SplashScreen(onFinished = {})
    }
}

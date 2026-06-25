package com.l2b.vendor.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.l2b.vendor.core.designsystem.theme.AppTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * Edge-to-edge is enabled once at the Activity level (Google's recommended setup).
 * Individual screens consume system-bar insets via [com.l2b.vendor.core.designsystem.components.navigation.L2BTopBar]
 * and [com.l2b.vendor.core.ui.scaffold.L2BScreenScaffold] — not via global padding here.
 */
@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private var keepSystemSplashScreen = true

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen().setKeepOnScreenCondition { keepSystemSplashScreen }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                RootSessionRouter()
            }
        }
    }

    /** Dismiss system splash once Compose splash is on screen (avoids launcher icon flash). */
    fun onComposeSplashReady() {
        keepSystemSplashScreen = false
    }
}

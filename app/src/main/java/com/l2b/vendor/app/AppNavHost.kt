package com.l2b.vendor.app

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.l2b.vendor.core.designsystem.previews.ColorCatalog
import com.l2b.vendor.core.designsystem.previews.TypographyCatalog
import com.l2b.vendor.core.ui.catalog.ComponentCatalog
import com.l2b.vendor.core.designsystem.theme.L2BTheme
import com.l2b.vendor.core.navigation.routes.AppRoutes

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = AppRoutes.ROOT,
    ) {
        composable(AppRoutes.ROOT) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Text(
                    text = "L2B Vendor",
                    style = L2BTheme.typography.pageTitle,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                )
                TextButton(
                    onClick = { navController.navigate(AppRoutes.DESIGN_COLORS) },
                    modifier = Modifier.padding(top = 8.dp),
                ) {
                    Text("Design system colors")
                }
                TextButton(
                    onClick = { navController.navigate(AppRoutes.DESIGN_TYPOGRAPHY) },
                ) {
                    Text("Design system typography")
                }
                TextButton(
                    onClick = { navController.navigate(AppRoutes.DESIGN_COMPONENTS) },
                ) {
                    Text("Component catalog")
                }
            }
        }
        composable(AppRoutes.DESIGN_COLORS) {
            ColorCatalog()
        }
        composable(AppRoutes.DESIGN_TYPOGRAPHY) {
            TypographyCatalog()
        }
        composable(AppRoutes.DESIGN_COMPONENTS) {
            ComponentCatalog()
        }
    }
}

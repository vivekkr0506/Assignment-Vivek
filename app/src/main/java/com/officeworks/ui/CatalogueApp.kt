package com.officeworks.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.officeworks.ui.components.BrandHeader
import com.officeworks.ui.navigation.CatalogueDestinations
import com.officeworks.ui.navigation.CatalogueNavHost

@Composable
fun CatalogueApp(viewModel: CatalogueViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val topLevelRoutes = setOf(CatalogueDestinations.HOME, CatalogueDestinations.CATEGORIES, CatalogueDestinations.SEARCH)

    LaunchedEffect(Unit) { viewModel.loadHome() }

    Scaffold(
        containerColor = Color(0xFFF8F7F4),
        bottomBar = {
            if (currentRoute != null && currentRoute in topLevelRoutes) {
                NavigationBar(containerColor = Color.White) {
                    listOf(
                        CatalogueDestinations.HOME to ("Discover" to "⌂"),
                        CatalogueDestinations.CATEGORIES to ("Categories" to "▦"),
                        CatalogueDestinations.SEARCH to ("Search" to "⌕")
                    ).forEach { (route, item) ->
                        NavigationBarItem(
                            selected = currentRoute == route,
                            onClick = {
                                navController.navigate(route) {
                                    popUpTo(CatalogueDestinations.HOME) { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Text(item.second, fontSize = 22.sp) },
                            label = { Text(item.first) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier.fillMaxSize().padding(padding)) {
            if (currentRoute != null && currentRoute in topLevelRoutes) BrandHeader()
            CatalogueNavHost(navController, viewModel, Modifier.weight(1f))
        }
    }
}

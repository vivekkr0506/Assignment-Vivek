package com.officeworks.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.officeworks.R
import com.officeworks.ui.components.BrandHeader
import com.officeworks.ui.navigation.CatalogueDestinations
import com.officeworks.ui.navigation.CatalogueNavHost
import com.officeworks.ui.theme.CatalogueColors
import com.officeworks.ui.theme.CatalogueTextStyles

@Composable
fun CatalogueApp(viewModel: CatalogueViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val topLevelRoutes = setOf(
        CatalogueDestinations.HOME,
        CatalogueDestinations.CATEGORIES,
        CatalogueDestinations.SEARCH
    )

    LaunchedEffect(Unit) { viewModel.loadHome() }

    Scaffold(
        containerColor = CatalogueColors.background,
        bottomBar = {
            if (currentRoute in topLevelRoutes) {
                NavigationBar(containerColor = CatalogueColors.surface) {
                    listOf(
                        CatalogueDestinations.HOME to (R.string.navigation_discover to R.string.navigation_discover_icon),
                        CatalogueDestinations.CATEGORIES to (R.string.navigation_categories to R.string.navigation_categories_icon),
                        CatalogueDestinations.SEARCH to (R.string.navigation_search to R.string.navigation_search_icon)
                    ).forEach { (route, item) ->
                        NavigationBarItem(
                            selected = currentRoute == route,
                            onClick = { navController.navigateTopLevel(route) },
                            icon = { Text(stringResource(item.second), style = CatalogueTextStyles.navIcon) },
                            label = { Text(stringResource(item.first), style = CatalogueTextStyles.navLabel) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        Column(Modifier
            .fillMaxSize()
            .padding(padding)) {
            if (currentRoute in topLevelRoutes) BrandHeader()
            CatalogueNavHost(navController, viewModel, Modifier.weight(1f))
        }
    }
}

private fun NavHostController.navigateTopLevel(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = false }
        launchSingleTop = true
        restoreState = false
    }
}

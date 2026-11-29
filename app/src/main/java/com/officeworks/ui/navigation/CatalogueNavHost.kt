package com.officeworks.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.officeworks.ui.CatalogueViewModel
import com.officeworks.ui.screens.AllProductsScreen
import com.officeworks.ui.screens.CategoriesScreen
import com.officeworks.ui.screens.CategoryScreen
import com.officeworks.ui.screens.EnquiryScreen
import com.officeworks.ui.screens.HomeScreen
import com.officeworks.ui.screens.ProductDetailScreen
import com.officeworks.ui.screens.SearchScreen
import com.officeworks.ui.screens.ThanksScreen

@Composable
fun CatalogueNavHost(
    navController: NavHostController,
    viewModel: CatalogueViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = CatalogueDestinations.HOME,
        modifier = modifier,
        enterTransition = {
            slideInHorizontally(
                initialOffsetX = { width -> width },
                animationSpec = tween(220)
            )
        },
        exitTransition = {
            slideOutHorizontally(
                targetOffsetX = { width -> -width },
                animationSpec = tween(220)
            )
        },
        popEnterTransition = {
            slideInHorizontally(
                initialOffsetX = { width -> -width },
                animationSpec = tween(220)
            )
        },
        popExitTransition = {
            slideOutHorizontally(
                targetOffsetX = { width -> width },
                animationSpec = tween(220)
            )
        }
    ) {
        composable(CatalogueDestinations.HOME) {
            HomeScreen(
                state = viewModel,
                onRetry = viewModel::loadHome,
                onOpenCategory = { navController.navigate(CatalogueDestinations.category(it)) },
                onBrowseProducts = { navController.navigate(CatalogueDestinations.ALL_PRODUCTS) },
                onOpenProduct = { product ->
                    viewModel.openProduct(product)
                    navController.navigate(CatalogueDestinations.product(product.id))
                }
            )
        }
        composable(CatalogueDestinations.CATEGORIES) {
            CategoriesScreen(
                categories = viewModel.categories,
                loading = viewModel.loading,
                error = viewModel.error,
                onRetry = viewModel::loadHome,
                onClick = { navController.navigate(CatalogueDestinations.category(it)) }
            )
        }
        composable(CatalogueDestinations.SEARCH) {
            SearchScreen(
                state = viewModel,
                onSearch = viewModel::search,
                onOpenProduct = { id ->
                    viewModel.loadProduct(id)
                    navController.navigate(CatalogueDestinations.product(id))
                }
            )
        }
        composable(CatalogueDestinations.ALL_PRODUCTS) {
            AllProductsScreen(
                products = viewModel.products,
                loading = viewModel.loading,
                error = viewModel.error,
                onBack = { navController.popBackStack() },
                onSearch = { navController.navigate(CatalogueDestinations.SEARCH) },
                onRetry = viewModel::loadHome,
                onOpenProduct = { product ->
                    viewModel.openProduct(product)
                    navController.navigate(CatalogueDestinations.product(product.id))
                }
            )
        }
        composable(
            route = CatalogueDestinations.CATEGORY,
            arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
        ) { entry ->
            val categoryName = entry.arguments?.getString("categoryName").orEmpty()
            LaunchedEffect(categoryName) { viewModel.openCategory(categoryName) }
            CategoryScreen(
                state = viewModel,
                onBack = { navController.popBackStack() },
                onOpenProduct = { id ->
                    viewModel.loadProduct(id)
                    navController.navigate(CatalogueDestinations.product(id))
                },
                onRetry = { viewModel.openCategory(categoryName) }
            )
        }
        composable(
            route = CatalogueDestinations.PRODUCT,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { entry ->
            val productId = entry.arguments?.getInt("productId") ?: return@composable
            LaunchedEffect(productId) {
                if (viewModel.selected?.id != productId) viewModel.loadProduct(productId)
            }
            ProductDetailScreen(
                state = viewModel,
                onBack = { navController.popBackStack() },
                onEnquire = { navController.navigate(CatalogueDestinations.ENQUIRY) },
                onRetry = { viewModel.loadProduct(productId) }
            )
        }
        composable(CatalogueDestinations.ENQUIRY) {
            LaunchedEffect(viewModel.submissionComplete) {
                if (viewModel.submissionComplete) {
                    viewModel.consumeSubmissionComplete()
                    navController.navigate(CatalogueDestinations.THANKS) {
                        popUpTo(CatalogueDestinations.ENQUIRY) { inclusive = true }
                    }
                }
            }
            EnquiryScreen(
                state = viewModel,
                onBack = { navController.popBackStack() },
                onSubmit = viewModel::submit
            )
        }
        composable(CatalogueDestinations.THANKS) {
            ThanksScreen(
                product = viewModel.selected,
                onDone = {
                    navController.navigate(CatalogueDestinations.HOME) {
                        popUpTo(CatalogueDestinations.HOME) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}

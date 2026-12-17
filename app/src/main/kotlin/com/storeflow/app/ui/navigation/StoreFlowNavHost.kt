package com.storeflow.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.storeflow.app.data.repository.StoreRepository
import com.storeflow.app.ui.screens.details.ProductDetailsScreen
import com.storeflow.app.ui.screens.details.ProductDetailsViewModel
import com.storeflow.app.ui.screens.products.ProductListScreen
import com.storeflow.app.ui.screens.products.ProductListViewModel
import com.storeflow.app.ui.screens.stores.StoreListScreen
import com.storeflow.app.ui.screens.stores.StoreListViewModel

/**
 * Single navigation graph for the app:
 *
 * stores -> stores/{storeId}/products -> products/{productId}
 *
 * Each destination receives only IDs from the route. Its ViewModel is scoped
 * to the destination's back stack entry, so every Product List entry keeps
 * its own store and survives configuration changes.
 */
@Composable
fun StoreFlowNavHost(
    navController: NavHostController,
    repository: StoreRepository,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = StoreFlowDestination.STORE_LIST_ROUTE,
        modifier = modifier,
    ) {
        composable(route = StoreFlowDestination.STORE_LIST_ROUTE) {
            val viewModel: StoreListViewModel = viewModel(
                factory = StoreListViewModel.factory(repository),
            )
            StoreListScreen(
                viewModel = viewModel,
                onStoreClick = { storeId ->
                    navController.navigate(
                        route = StoreFlowDestination.productListRoute(storeId),
                    ) {
                        launchSingleTop = true
                    }
                },
            )
        }

        composable(
            route = StoreFlowDestination.PRODUCT_LIST_ROUTE,
            arguments = listOf(
                navArgument(StoreFlowDestination.STORE_ID_ARGUMENT) {
                    type = NavType.StringType
                },
            ),
        ) { backStackEntry ->
            val storeId = backStackEntry.arguments
                ?.getString(StoreFlowDestination.STORE_ID_ARGUMENT)
                .orEmpty()
            val viewModel: ProductListViewModel = viewModel(
                factory = ProductListViewModel.factory(storeId, repository),
            )
            ProductListScreen(
                viewModel = viewModel,
                onBackClick = { navController.navigateUp() },
                onProductClick = { productId ->
                    navController.navigate(
                        route = StoreFlowDestination.productDetailsRoute(productId),
                    ) {
                        launchSingleTop = true
                    }
                },
            )
        }

        composable(
            route = StoreFlowDestination.PRODUCT_DETAILS_ROUTE,
            arguments = listOf(
                navArgument(StoreFlowDestination.PRODUCT_ID_ARGUMENT) {
                    type = NavType.StringType
                },
            ),
        ) { backStackEntry ->
            val productId = backStackEntry.arguments
                ?.getString(StoreFlowDestination.PRODUCT_ID_ARGUMENT)
                .orEmpty()
            val viewModel: ProductDetailsViewModel = viewModel(
                factory = ProductDetailsViewModel.factory(productId, repository),
            )
            ProductDetailsScreen(
                viewModel = viewModel,
                onBackClick = { navController.navigateUp() },
            )
        }
    }
}

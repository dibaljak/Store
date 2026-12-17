package com.storeflow.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.storeflow.app.data.repository.StoreRepository

/**
 * Root composable. It owns the navigation controller and connects the graph to
 * a repository supplied by the application container.
 */
@Composable
fun StoreFlowApp(
    repository: StoreRepository,
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    StoreFlowNavHost(
        navController = navController,
        repository = repository,
        modifier = modifier,
    )
}

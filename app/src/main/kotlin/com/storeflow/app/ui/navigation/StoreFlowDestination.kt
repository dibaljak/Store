package com.storeflow.app.ui.navigation

import android.net.Uri

/**
 * Navigation routes used by StoreFlow.
 *
 * IDs are URI-encoded when a route is built so that an ID containing spaces,
 * slashes, or other reserved characters cannot break route matching. The
 * Navigation library decodes the argument before it reaches the ViewModel.
 * These are plain strings rather than type-safe routes to keep the MVP build
 * free of serialization plugins; the route builders are the single place that
 * knows how each destination is assembled.
 */
object StoreFlowDestination {

    const val STORE_ID_ARGUMENT = "storeId"
    const val PRODUCT_ID_ARGUMENT = "productId"

    const val STORE_LIST_ROUTE = "stores"
    const val PRODUCT_LIST_ROUTE = "stores/{$STORE_ID_ARGUMENT}/products"
    const val PRODUCT_DETAILS_ROUTE = "products/{$PRODUCT_ID_ARGUMENT}"

    /** Route for the Product List of the store with [storeId]. */
    fun productListRoute(storeId: String): String = "stores/${Uri.encode(storeId)}/products"

    /** Route for the Product Details of the product with [productId]. */
    fun productDetailsRoute(productId: String): String = "products/${Uri.encode(productId)}"
}

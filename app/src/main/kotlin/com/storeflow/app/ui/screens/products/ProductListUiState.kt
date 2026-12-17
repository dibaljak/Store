package com.storeflow.app.ui.screens.products

import com.storeflow.app.data.model.Product
import com.storeflow.app.data.model.Store

/**
 * State rendered by the Product List screen.
 *
 * A `null` [store] means the ID passed through navigation does not resolve to
 * an assigned store; a non-null store with an empty [products] list means the
 * store exists but currently has no assigned products.
 */
data class ProductListUiState(
    val store: Store? = null,
    val products: List<Product> = emptyList(),
)

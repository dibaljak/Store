package com.storeflow.app.ui.screens.details

import com.storeflow.app.data.model.Product

/**
 * State rendered by the Product Details screen.
 *
 * A `null` [product] means the product ID from navigation could not be
 * resolved; the screen then shows a safe "not found" message.
 */
data class ProductDetailsUiState(
    val product: Product? = null,
)

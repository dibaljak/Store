package com.storeflow.app.data.model

import java.math.BigDecimal

/**
 * A product assigned to a store.
 *
 * [price] is a [BigDecimal] in EUR so that monetary values are never rounded
 * through binary floating point. Formatting happens in the UI layer.
 */
data class Product(
    val id: String,
    val storeId: String,
    val name: String,
    val sku: String,
    val description: String,
    val price: BigDecimal,
    val status: ProductStatus,
)

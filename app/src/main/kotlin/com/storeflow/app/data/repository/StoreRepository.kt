package com.storeflow.app.data.repository

import com.storeflow.app.data.model.Product
import com.storeflow.app.data.model.Store

/**
 * Read-only source of stores and products for the MVP.
 *
 * The interface returns plain values today. A future authenticated/network
 * implementation can expose suspending functions or Flows and the ViewModels
 * can adopt loading and error states without changing the navigation contract.
 */
interface StoreRepository {

    /** All stores currently assigned to the signed-in promoter. */
    fun getStores(): List<Store>

    /** The store with [storeId], or `null` when it does not exist. */
    fun getStoreById(storeId: String): Store?

    /** Products assigned to [storeId], or an empty list when none exist. */
    fun getProductsByStoreId(storeId: String): List<Product>

    /** The product with [productId], or `null` when it does not exist. */
    fun getProductById(productId: String): Product?
}

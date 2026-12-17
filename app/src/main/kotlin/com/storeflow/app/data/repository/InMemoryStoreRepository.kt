package com.storeflow.app.data.repository

import com.storeflow.app.data.model.Product
import com.storeflow.app.data.model.Store

/**
 * In-memory [StoreRepository] backed by sample data.
 *
 * The constructor accepts explicit lists so tests can supply empty or partial
 * data without touching the production samples. The repository keeps
 * immutable snapshots and lookup indexes, which makes every read safe and O(1)
 * for ID lookups.
 */
class InMemoryStoreRepository(
    stores: List<Store> = SampleStoreData.stores,
    products: List<Product> = SampleStoreData.products,
) : StoreRepository {

    private val stores: List<Store> = stores.toList()
    private val storesById: Map<String, Store> = stores.associateBy(Store::id)
    private val productsByStoreId: Map<String, List<Product>> =
        products.groupBy(Product::storeId).mapValues { (_, items) -> items.toList() }
    private val productsById: Map<String, Product> = products.associateBy(Product::id)

    override fun getStores(): List<Store> = stores

    override fun getStoreById(storeId: String): Store? = storesById[storeId]

    override fun getProductsByStoreId(storeId: String): List<Product> =
        productsByStoreId[storeId].orEmpty()

    override fun getProductById(productId: String): Product? = productsById[productId]
}

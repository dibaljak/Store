package com.storeflow.app.data.repository

import com.storeflow.app.data.model.ProductStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class InMemoryStoreRepositoryTest {

    private val repository = InMemoryStoreRepository()

    @Test
    fun sampleDataHasAtLeastThreeStoresWithUniqueIds() {
        val stores = repository.getStores()

        assertTrue("Expected at least 3 stores", stores.size >= 3)
        assertEquals(stores.size, stores.map { it.id }.toSet().size)
        assertTrue(stores.all { it.name.isNotBlank() && it.city.isNotBlank() })
    }

    @Test
    fun everyStoreHasAtLeastFourProductsThatBelongToIt() {
        repository.getStores().forEach { store ->
            val products = repository.getProductsByStoreId(store.id)

            assertTrue("${store.name} needs at least 4 products", products.size >= 4)
            assertTrue(products.all { it.storeId == store.id })
            assertTrue(products.all { it.id.isNotBlank() && it.name.isNotBlank() && it.sku.isNotBlank() })
            assertTrue(products.all { it.price.signum() > 0 })
        }
    }

    @Test
    fun sampleDataCoversEveryStatusAndVariesPrices() {
        val products = SampleStoreData.products

        assertEquals(
            ProductStatus.entries.toSet(),
            products.map { it.status }.toSet(),
        )
        assertTrue(products.map { it.price }.distinct().size > 1)
        assertEquals(products.size, products.map { it.id }.toSet().size)
    }

    @Test
    fun everySampleProductReferencesAnExistingStore() {
        val storeIds = SampleStoreData.stores.map { it.id }.toSet()

        assertTrue(SampleStoreData.products.all { it.storeId in storeIds })
        assertEquals(storeIds, SampleStoreData.products.map { it.storeId }.toSet())
    }

    @Test
    fun lookupsReturnTheRequestedStoreAndProduct() {
        val store = repository.getStores().first()
        val products = repository.getProductsByStoreId(store.id)
        val product = products.first()

        assertEquals(store, repository.getStoreById(store.id))
        assertEquals(products, repository.getProductsByStoreId(store.id))
        assertEquals(product, repository.getProductById(product.id))
    }

    @Test
    fun lookupMethodsHandleMissingDataSafely() {
        assertNull(repository.getStoreById("missing-store"))
        assertTrue(repository.getProductsByStoreId("missing-store").isEmpty())
        assertNull(repository.getProductById("missing-product"))
    }

    @Test
    fun emptyRepositoryReturnsEmptyResults() {
        val emptyRepository = InMemoryStoreRepository(
            stores = emptyList(),
            products = emptyList(),
        )

        assertTrue(emptyRepository.getStores().isEmpty())
        assertNull(emptyRepository.getStoreById("store-001"))
        assertTrue(emptyRepository.getProductsByStoreId("store-001").isEmpty())
        assertNull(emptyRepository.getProductById("prod-001"))
    }
}

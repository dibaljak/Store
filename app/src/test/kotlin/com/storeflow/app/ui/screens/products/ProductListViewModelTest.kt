package com.storeflow.app.ui.screens.products

import com.storeflow.app.data.model.Store
import com.storeflow.app.data.repository.InMemoryStoreRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProductListViewModelTest {

    @Test
    fun loadsTheSelectedStoreAndOnlyItsProducts() {
        val repository = InMemoryStoreRepository()
        val selectedStore = repository.getStores()[1]

        val state = ProductListViewModel(selectedStore.id, repository).uiState.value

        assertEquals(selectedStore, state.store)
        assertEquals(repository.getProductsByStoreId(selectedStore.id), state.products)
        assertTrue(state.products.isNotEmpty())
        assertTrue(state.products.all { it.storeId == selectedStore.id })
    }

    @Test
    fun differentStoreIdsProduceDifferentProductLists() {
        val repository = InMemoryStoreRepository()
        val firstStore = repository.getStores().first()
        val lastStore = repository.getStores().last()

        val firstState = ProductListViewModel(firstStore.id, repository).uiState.value
        val lastState = ProductListViewModel(lastStore.id, repository).uiState.value

        assertEquals(firstStore, firstState.store)
        assertEquals(lastStore, lastState.store)
        assertTrue(firstState.products.none { product ->
            lastState.products.any { it.id == product.id }
        })
    }

    @Test
    fun unknownStoreIdProducesMissingStoreState() {
        val repository = InMemoryStoreRepository()

        val state = ProductListViewModel("missing-store", repository).uiState.value

        assertNull(state.store)
        assertTrue(state.products.isEmpty())
    }

    @Test
    fun storeWithoutProductsProducesEmptyProductListWithStorePresent() {
        val store = Store(
            id = "store-empty",
            name = "New Store",
            address = "Main Street 1",
            city = "Zagreb",
        )
        val repository = InMemoryStoreRepository(
            stores = listOf(store),
            products = emptyList(),
        )

        val state = ProductListViewModel(store.id, repository).uiState.value

        assertEquals(store, state.store)
        assertTrue(state.products.isEmpty())
    }
}

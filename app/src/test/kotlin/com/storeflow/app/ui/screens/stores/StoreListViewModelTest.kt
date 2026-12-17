package com.storeflow.app.ui.screens.stores

import com.storeflow.app.data.repository.InMemoryStoreRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class StoreListViewModelTest {

    @Test
    fun exposesEveryStoreWithItsProductCount() {
        val repository = InMemoryStoreRepository()

        val state = StoreListViewModel(repository).uiState.value

        assertEquals(repository.getStores(), state.stores.map { it.store })
        state.stores.forEach { item ->
            assertEquals(
                repository.getProductsByStoreId(item.store.id).size,
                item.productCount,
            )
        }
    }

    @Test
    fun emptyRepositoryProducesEmptyStoreListState() {
        val repository = InMemoryStoreRepository(
            stores = emptyList(),
            products = emptyList(),
        )

        val state = StoreListViewModel(repository).uiState.value

        assertTrue(state.stores.isEmpty())
    }
}

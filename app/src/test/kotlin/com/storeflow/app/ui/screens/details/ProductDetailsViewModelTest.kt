package com.storeflow.app.ui.screens.details

import com.storeflow.app.data.repository.InMemoryStoreRepository
import com.storeflow.app.data.repository.SampleStoreData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ProductDetailsViewModelTest {

    @Test
    fun loadsTheProductWithTheRequestedId() {
        val repository = InMemoryStoreRepository()
        val product = SampleStoreData.products.first { it.id == "prod-014" }

        val state = ProductDetailsViewModel(product.id, repository).uiState.value

        assertEquals(product, state.product)
    }

    @Test
    fun unknownProductIdProducesMissingProductState() {
        val repository = InMemoryStoreRepository()

        val state = ProductDetailsViewModel("missing-product", repository).uiState.value

        assertNull(state.product)
    }

    @Test
    fun emptyProductIdProducesMissingProductState() {
        val state = ProductDetailsViewModel("", InMemoryStoreRepository()).uiState.value

        assertNull(state.product)
    }
}

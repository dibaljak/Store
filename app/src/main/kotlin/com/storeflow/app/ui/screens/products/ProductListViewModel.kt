package com.storeflow.app.ui.screens.products

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.storeflow.app.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Loads the selected store and its products.
 *
 * [storeId] is the value received from the navigation route; this ViewModel
 * never reads a global "selected store", which keeps back-stack entries
 * independent from one another.
 */
class ProductListViewModel(
    storeId: String,
    repository: StoreRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductListUiState())
    val uiState: StateFlow<ProductListUiState> = _uiState.asStateFlow()

    init {
        val store = repository.getStoreById(storeId)
        _uiState.value = ProductListUiState(
            store = store,
            products = if (store == null) {
                emptyList()
            } else {
                repository.getProductsByStoreId(store.id)
            },
        )
    }

    companion object {
        /** Creates a factory bound to the store ID from the navigation route. */
        fun factory(
            storeId: String,
            repository: StoreRepository,
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer { ProductListViewModel(storeId, repository) }
        }
    }
}

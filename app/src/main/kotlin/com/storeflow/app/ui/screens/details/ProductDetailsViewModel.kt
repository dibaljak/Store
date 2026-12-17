package com.storeflow.app.ui.screens.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.storeflow.app.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Resolves the product selected on the Product List using the product ID from
 * the navigation route and exposes it as [StateFlow] UI state.
 */
class ProductDetailsViewModel(
    productId: String,
    repository: StoreRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductDetailsUiState())
    val uiState: StateFlow<ProductDetailsUiState> = _uiState.asStateFlow()

    init {
        _uiState.value = ProductDetailsUiState(
            product = repository.getProductById(productId),
        )
    }

    companion object {
        /** Creates a factory bound to the product ID from the navigation route. */
        fun factory(
            productId: String,
            repository: StoreRepository,
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer { ProductDetailsViewModel(productId, repository) }
        }
    }
}

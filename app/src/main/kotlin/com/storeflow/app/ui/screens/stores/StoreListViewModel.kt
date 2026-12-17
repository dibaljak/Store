package com.storeflow.app.ui.screens.stores

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.storeflow.app.data.repository.StoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Loads the stores assigned to the promoter and exposes them as immutable
 * [StateFlow] state for the Store List screen.
 */
class StoreListViewModel(
    repository: StoreRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(StoreListUiState())
    val uiState: StateFlow<StoreListUiState> = _uiState.asStateFlow()

    init {
        _uiState.value = StoreListUiState(
            stores = repository.getStores().map { store ->
                StoreListItem(
                    store = store,
                    productCount = repository.getProductsByStoreId(store.id).size,
                )
            },
        )
    }

    companion object {
        /** Creates a factory so the screen can supply the repository explicitly. */
        fun factory(repository: StoreRepository): ViewModelProvider.Factory = viewModelFactory {
            initializer { StoreListViewModel(repository) }
        }
    }
}

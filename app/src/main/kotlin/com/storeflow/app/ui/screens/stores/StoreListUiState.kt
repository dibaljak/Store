package com.storeflow.app.ui.screens.stores

import com.storeflow.app.data.model.Store

/** State rendered by the Store List screen. */
data class StoreListUiState(
    val stores: List<StoreListItem> = emptyList(),
)

/**
 * A store row plus the derived product count. Keeping the count in the UI
 * state avoids querying the repository from composables.
 */
data class StoreListItem(
    val store: Store,
    val productCount: Int,
)

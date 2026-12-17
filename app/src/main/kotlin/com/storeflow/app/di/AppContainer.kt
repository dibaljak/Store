package com.storeflow.app.di

import com.storeflow.app.data.repository.InMemoryStoreRepository
import com.storeflow.app.data.repository.StoreRepository

/**
 * Manual dependency container for the MVP.
 *
 * Keeping construction here makes it straightforward to swap the in-memory
 * repository for a network-backed implementation, or to add future auth,
 * campaign, and exhibition dependencies, without changing the screens.
 */
class AppContainer {

    val storeRepository: StoreRepository by lazy { InMemoryStoreRepository() }
}

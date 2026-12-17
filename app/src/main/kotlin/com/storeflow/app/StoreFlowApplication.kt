package com.storeflow.app

import android.app.Application
import com.storeflow.app.di.AppContainer

/**
 * Application entry point. It holds the single [AppContainer] used to inject
 * the repository into ViewModels through their factories.
 */
class StoreFlowApplication : Application() {

    val container: AppContainer by lazy { AppContainer() }
}

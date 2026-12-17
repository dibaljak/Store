package com.storeflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.storeflow.app.ui.navigation.StoreFlowApp
import com.storeflow.app.ui.theme.StoreFlowTheme

/**
 * The app's single Activity. Jetpack Compose renders every screen inside it.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val storeRepository = (application as StoreFlowApplication).container.storeRepository

        setContent {
            StoreFlowTheme {
                StoreFlowApp(repository = storeRepository)
            }
        }
    }
}

package com.storeflow.app.ui.screens.stores

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.storeflow.app.R
import com.storeflow.app.data.model.Store
import com.storeflow.app.data.repository.SampleStoreData
import com.storeflow.app.ui.components.EmptyState
import com.storeflow.app.ui.components.StoreFlowTopAppBar
import com.storeflow.app.ui.theme.StoreFlowTheme

/**
 * Store List route. Collects [StoreListViewModel.uiState] with lifecycle
 * awareness and forwards the selected store ID to the navigation layer.
 */
@Composable
fun StoreListScreen(
    viewModel: StoreListViewModel,
    onStoreClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    StoreListContent(
        uiState = uiState,
        onStoreClick = onStoreClick,
        modifier = modifier,
    )
}

@Composable
private fun StoreListContent(
    uiState: StoreListUiState,
    onStoreClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            StoreFlowTopAppBar(title = stringResource(R.string.stores_title))
        },
    ) { innerPadding ->
        if (uiState.stores.isEmpty()) {
            EmptyState(
                iconRes = R.drawable.ic_store,
                title = stringResource(R.string.stores_empty_title),
                message = stringResource(R.string.stores_empty_message),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = uiState.stores,
                    key = { item -> item.store.id },
                ) { item ->
                    StoreCard(
                        store = item.store,
                        productCount = item.productCount,
                        onClick = { onStoreClick(item.store.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun StoreCard(
    store: Store,
    productCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val storeName = store.name.ifBlank { stringResource(R.string.store_name_unknown) }
    val location = when {
        store.address.isBlank() && store.city.isBlank() ->
            stringResource(R.string.store_location_unknown)

        store.address.isBlank() -> store.city
        store.city.isBlank() -> store.address
        else -> stringResource(R.string.store_location_separator, store.address, store.city)
    }

    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(MaterialTheme.shapes.medium)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_store),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(26.dp),
                )
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = storeName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = location,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Spacer(Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(R.drawable.ic_inventory),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(14.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = pluralStringResource(
                            R.plurals.store_product_count,
                            productCount,
                            productCount,
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }

            Spacer(Modifier.width(8.dp))

            Icon(
                painter = painterResource(R.drawable.ic_chevron_right),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun StoreListPreview() {
    StoreFlowTheme {
        StoreListContent(
            uiState = StoreListUiState(
                stores = SampleStoreData.stores.map { store ->
                    StoreListItem(
                        store = store,
                        productCount = SampleStoreData.products.count { it.storeId == store.id },
                    )
                },
            ),
            onStoreClick = {},
        )
    }
}

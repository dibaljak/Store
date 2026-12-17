package com.storeflow.app.ui.screens.products

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.storeflow.app.R
import com.storeflow.app.data.model.Product
import com.storeflow.app.data.repository.SampleStoreData
import com.storeflow.app.ui.components.EmptyState
import com.storeflow.app.ui.components.ProductStatusBadge
import com.storeflow.app.ui.components.StoreFlowTopAppBar
import com.storeflow.app.ui.theme.StoreFlowTheme
import com.storeflow.app.ui.util.rememberPriceText

/**
 * Product List route for one store.
 *
 * The top app bar shows the selected store's name. The back action returns to
 * the Store List, and each product row passes its product ID back to the
 * navigation layer.
 */
@Composable
fun ProductListScreen(
    viewModel: ProductListViewModel,
    onBackClick: () -> Unit,
    onProductClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ProductListContent(
        uiState = uiState,
        onBackClick = onBackClick,
        onProductClick = onProductClick,
        modifier = modifier,
    )
}

@Composable
private fun ProductListContent(
    uiState: ProductListUiState,
    onBackClick: () -> Unit,
    onProductClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val store = uiState.store
    val title = store?.name?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.product_list_title_fallback)

    Scaffold(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            StoreFlowTopAppBar(
                title = title,
                onBackClick = onBackClick,
            )
        },
    ) { innerPadding ->
        when {
            store == null -> EmptyState(
                iconRes = R.drawable.ic_store,
                title = stringResource(R.string.store_not_found_title),
                message = stringResource(R.string.store_not_found_message),
                actionLabel = stringResource(R.string.action_go_back),
                onAction = onBackClick,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )

            uiState.products.isEmpty() -> EmptyState(
                iconRes = R.drawable.ic_inventory,
                title = stringResource(R.string.products_empty_title),
                message = stringResource(R.string.products_empty_message),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )

            else -> LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                items(
                    items = uiState.products,
                    key = { product -> product.id },
                ) { product ->
                    ProductCard(
                        product = product,
                        onClick = { onProductClick(product.id) },
                    )
                }
            }
        }
    }
}

@Composable
private fun ProductCard(
    product: Product,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val productName = product.name.ifBlank { stringResource(R.string.product_name_unknown) }
    val priceText = rememberPriceText(product.price)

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
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
        ) {
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = productName,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = priceText,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 1,
                )
            }

            if (product.sku.isNotBlank()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = product.sku,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                ProductStatusBadge(status = product.status)
                Spacer(Modifier.weight(1f))
                Icon(
                    painter = painterResource(R.drawable.ic_chevron_right),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ProductListPreview() {
    StoreFlowTheme {
        ProductListContent(
            uiState = ProductListUiState(
                store = SampleStoreData.stores.first(),
                products = SampleStoreData.products.filter { it.storeId == "store-001" },
            ),
            onBackClick = {},
            onProductClick = {},
        )
    }
}

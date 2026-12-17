package com.storeflow.app.ui.screens.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.storeflow.app.R
import com.storeflow.app.data.model.Product
import com.storeflow.app.data.repository.SampleStoreData
import com.storeflow.app.ui.components.EmptyState
import com.storeflow.app.ui.components.ProductImagePlaceholder
import com.storeflow.app.ui.components.ProductStatusBadge
import com.storeflow.app.ui.components.StoreFlowTopAppBar
import com.storeflow.app.ui.theme.StoreFlowTheme
import com.storeflow.app.ui.util.rememberPriceText

/**
 * Product Details route.
 *
 * Shows the product name, SKU, description, EUR price, and status, plus a
 * placeholder image area. The back action returns to the Product List.
 */
@Composable
fun ProductDetailsScreen(
    viewModel: ProductDetailsViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    ProductDetailsContent(
        uiState = uiState,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
private fun ProductDetailsContent(
    uiState: ProductDetailsUiState,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val product = uiState.product
    val title = product?.name?.takeIf { it.isNotBlank() }
        ?: stringResource(R.string.product_details_title_fallback)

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
        if (product == null) {
            EmptyState(
                iconRes = R.drawable.ic_inventory,
                title = stringResource(R.string.product_not_found_title),
                message = stringResource(R.string.product_not_found_message),
                actionLabel = stringResource(R.string.action_go_back),
                onAction = onBackClick,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        } else {
            ProductDetailsBody(
                product = product,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            )
        }
    }
}

@Composable
private fun ProductDetailsBody(
    product: Product,
    modifier: Modifier = Modifier,
) {
    val productName = product.name.ifBlank { stringResource(R.string.product_name_unknown) }
    val sku = product.sku.ifBlank { stringResource(R.string.product_sku_unknown) }
    val description = product.description.ifBlank {
        stringResource(R.string.product_description_missing)
    }
    val priceText = rememberPriceText(product.price)

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp)
            .padding(top = 8.dp, bottom = 28.dp),
    ) {
        ProductImagePlaceholder()

        Spacer(Modifier.height(24.dp))

        Text(
            text = productName,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
        )

        Spacer(Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.product_sku_label),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = sku,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }

        Spacer(Modifier.height(24.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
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
                    .padding(horizontal = 18.dp, vertical = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.product_price_label),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = priceText,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                    )
                }

                Spacer(Modifier.width(12.dp))

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = stringResource(R.string.product_status_label),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    ProductStatusBadge(status = product.status)
                }
            }
        }

        Spacer(Modifier.height(28.dp))

        Text(
            text = stringResource(R.string.product_description_label),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ProductDetailsPreview() {
    StoreFlowTheme {
        ProductDetailsContent(
            uiState = ProductDetailsUiState(
                product = SampleStoreData.products.first { it.id == "prod-003" },
            ),
            onBackClick = {},
        )
    }
}

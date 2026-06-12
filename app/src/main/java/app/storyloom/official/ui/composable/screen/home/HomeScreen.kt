package app.storyloom.official.ui.composable.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import app.storyloom.official.R
import app.storyloom.official.data.model.Product
import app.storyloom.official.data.model.ProductCategory
import app.storyloom.official.ui.composable.shared.STRYLContentWrapper
import app.storyloom.official.ui.composable.shared.STRYLEmptyView
import app.storyloom.official.ui.state.DataUiState
import app.storyloom.official.ui.theme.Accent
import app.storyloom.official.ui.theme.Background
import app.storyloom.official.ui.theme.Border
import app.storyloom.official.ui.theme.Muted
import app.storyloom.official.ui.theme.OnAccentContainer
import app.storyloom.official.ui.theme.AccentContainer
import app.storyloom.official.ui.theme.OnSurface
import app.storyloom.official.ui.theme.Primary
import app.storyloom.official.ui.theme.PrimaryContainer
import app.storyloom.official.ui.theme.OnPrimaryContainer
import app.storyloom.official.ui.theme.Surface
import app.storyloom.official.ui.viewmodel.ProductViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ProductViewModel = koinViewModel(),
    onNavigateToProductDetails: (productId: Int) -> Unit,
) {
    val productsState by viewModel.productsState.collectAsState()

    HomeContent(
        productsState = productsState,
        modifier = modifier,
        onNavigateToProductDetails = onNavigateToProductDetails,
        onAddProductToCart = viewModel::addToCart,
    )
}

@Composable
private fun HomeContent(
    productsState: DataUiState<List<Product>>,
    modifier: Modifier = Modifier,
    onNavigateToProductDetails: (productId: Int) -> Unit,
    onAddProductToCart: (productId: Int) -> Unit,
) {
    Column(modifier = modifier.background(Background)) {
        STRYLContentWrapper(
            dataState = productsState,
            dataPopulated = {
                val products = (productsState as DataUiState.Populated).data
                ProductsPopulated(
                    products = products,
                    onNavigateToProductDetails = onNavigateToProductDetails,
                    onAddProductToCart = onAddProductToCart,
                )
            },
            dataEmpty = {
                STRYLEmptyView(
                    primaryText = stringResource(R.string.fttzk_products_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun ProductsPopulated(
    products: List<Product>,
    modifier: Modifier = Modifier,
    onNavigateToProductDetails: (productId: Int) -> Unit,
    onAddProductToCart: (productId: Int) -> Unit,
) {
    var selectedCategory by remember { mutableStateOf<ProductCategory?>(null) }
    val categories = ProductCategory.entries
    val filteredProducts = if (selectedCategory != null) products.filter { it.category == selectedCategory } else products
    val heroProduct = filteredProducts.firstOrNull()
    val listProducts = filteredProducts.drop(1)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        // Category chips (filled pill style)
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                item {
                    CategoryChip(
                        label = "All Titles",
                        selected = selectedCategory == null,
                        onClick = { selectedCategory = null },
                    )
                }
                items(categories) { cat ->
                    CategoryChip(
                        label = stringResource(cat.titleRes),
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = if (selectedCategory == cat) null else cat },
                    )
                }
            }
        }

        // Hero / featured product banner
        heroProduct?.let { hero ->
            item {
                HeroCard(
                    product = hero,
                    modifier = Modifier.padding(horizontal = 16.dp),
                    onClick = { onNavigateToProductDetails(hero.id) },
                )
            }
        }

        item {
            HorizontalDivider(
                color = Border,
                thickness = 1.dp,
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }

        // Section header
        item {
            Text(
                stringResource(R.string.fttzk_home_section_header),
                style = MaterialTheme.typography.titleLarge,
                color = OnSurface,
                fontWeight = FontWeight.ExtraBold,
                fontSize = MaterialTheme.typography.titleLarge.fontSize.times(1.1f),
                modifier = Modifier.padding(horizontal = 16.dp),
            )
        }

        // Large cards, single column — prominent top image, details below
        items(listProducts) { product ->
            LargeProductCard(
                product = product,
                modifier = Modifier.padding(horizontal = 16.dp),
                onClick = { onNavigateToProductDetails(product.id) },
                onAddToCart = { onAddProductToCart(product.id) },
            )
        }
    }
}

@Composable
private fun HeroCard(product: Product, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(240.dp)
            .clip(RoundedCornerShape(32.dp))
            .clickable(onClick = onClick),
    ) {
        AsyncImage(
            model = product.imageUrl,
            contentDescription = product.title,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.75f)))),
        )
        // Accent badge overlay
        Surface(
            shape = RoundedCornerShape(100.dp),
            color = Accent,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(16.dp),
        ) {
            Text(
                "Featured",
                style = MaterialTheme.typography.labelSmall,
                color = OnAccentContainer,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp),
        ) {
            Text(
                stringResource(product.category.titleRes),
                style = MaterialTheme.typography.labelSmall,
                color = Color.White.copy(alpha = 0.85f),
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                product.title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Text(
                "£${"%.2f".format(product.price)}",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.9f),
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@Composable
private fun CategoryChip(label: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(100.dp),
        color = if (selected) Primary else PrimaryContainer,
        modifier = Modifier.clickable(onClick = onClick),
    ) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = if (selected) Color.White else OnPrimaryContainer,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 9.dp),
        )
    }
}

@Composable
private fun LargeProductCard(
    product: Product,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    onAddToCart: () -> Unit,
) {
    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Surface),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp),
    ) {
        Column {
            Box {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop,
                )
                // Accent category badge overlay
                Surface(
                    shape = RoundedCornerShape(100.dp),
                    color = AccentContainer,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(14.dp),
                ) {
                    Text(
                        stringResource(product.category.titleRes),
                        style = MaterialTheme.typography.labelSmall,
                        color = OnAccentContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }
            }
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    product.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = OnSurface,
                    fontWeight = FontWeight.Bold,
                    maxLines = 2,
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    product.description,
                    style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp),
                    color = Muted,
                    maxLines = 3,
                )
                Spacer(Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "£${"%.2f".format(product.price)}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Primary,
                        fontWeight = FontWeight.Bold,
                    )
                    FilledTonalButton(
                        onClick = onAddToCart,
                        shape = RoundedCornerShape(100.dp),
                    ) {
                        Icon(
                            Icons.Rounded.AddShoppingCart,
                            contentDescription = stringResource(R.string.fttzk_button_add_to_cart_label),
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            stringResource(R.string.fttzk_button_add_to_cart_label).uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                        )
                    }
                }
            }
        }
    }
}

package app.storyloom.official.ui.composable.screen.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.ShoppingBag
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import app.storyloom.official.R
import app.storyloom.official.ui.composable.shared.STRYLContentWrapper
import app.storyloom.official.ui.composable.shared.STRYLEmptyView
import app.storyloom.official.ui.state.CartItemUiState
import app.storyloom.official.ui.state.DataUiState
import app.storyloom.official.ui.theme.Accent
import app.storyloom.official.ui.theme.Background
import app.storyloom.official.ui.theme.Border
import app.storyloom.official.ui.theme.ErrorColor
import app.storyloom.official.ui.theme.Muted
import app.storyloom.official.ui.theme.OnSurface
import app.storyloom.official.ui.theme.Primary
import app.storyloom.official.ui.theme.PrimaryContainer
import app.storyloom.official.ui.theme.Surface
import app.storyloom.official.ui.viewmodel.CartViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CartScreen(
    modifier: Modifier = Modifier,
    viewModel: CartViewModel = koinViewModel(),
    onNavigateToCheckoutScreen: () -> Unit,
) {
    val cartItemsState by viewModel.cartItemsState.collectAsStateWithLifecycle()
    val totalPrice by viewModel.totalPrice.collectAsStateWithLifecycle()

    CartScreenContent(
        cartItemsState = cartItemsState,
        modifier = modifier,
        totalPrice = totalPrice,
        onPlusItemClick = { viewModel.incrementProductInCart(it) },
        onMinusItemClick = { itemId ->
            val item = (cartItemsState as? DataUiState.Populated)?.data?.find { it.productId == itemId }
            if (item != null && item.quantity <= 1) {
                viewModel.deleteFromCart(itemId)
            } else {
                viewModel.decrementItemInCart(itemId)
            }
        },
        onCompleteOrderButtonClick = onNavigateToCheckoutScreen,
    )
}

@Composable
private fun CartScreenContent(
    cartItemsState: DataUiState<List<CartItemUiState>>,
    modifier: Modifier = Modifier,
    totalPrice: Double,
    onPlusItemClick: (Int) -> Unit,
    onMinusItemClick: (Int) -> Unit,
    onCompleteOrderButtonClick: () -> Unit,
) {
    Column(modifier = modifier.background(Background)) {
        STRYLContentWrapper(
            dataState = cartItemsState,
            dataPopulated = {
                val items = (cartItemsState as DataUiState.Populated).data
                Column(modifier = Modifier.fillMaxSize()) {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        items(items) { item ->
                            CartItemCard(
                                item = item,
                                onPlus = { onPlusItemClick(item.productId) },
                                onMinus = { onMinusItemClick(item.productId) },
                            )
                        }
                        item {
                            Spacer(Modifier.height(8.dp))
                            HorizontalDivider(color = Border, thickness = 1.dp)
                            Spacer(Modifier.height(10.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(stringResource(R.string.fttzk_cart_subtotal_label), style = MaterialTheme.typography.bodyMedium.copy(fontSize = 13.sp), color = Muted)
                                Text("£${"%.2f".format(totalPrice)}", style = MaterialTheme.typography.bodyLarge, color = OnSurface, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(Modifier.height(6.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                            ) {
                                Text(stringResource(R.string.fttzk_cart_total_label), style = MaterialTheme.typography.titleLarge, color = OnSurface, fontWeight = FontWeight.ExtraBold)
                                Text("£${"%.2f".format(totalPrice)}", style = MaterialTheme.typography.titleLarge, color = Primary, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }
                    Button(
                        onClick = onCompleteOrderButtonClick,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .padding(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Primary),
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Icon(Icons.Rounded.ShoppingBag, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(
                            stringResource(R.string.fttzk_button_place_order_label, totalPrice),
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                        )
                    }
                }
            },
            dataEmpty = {
                STRYLEmptyView(
                    primaryText = stringResource(R.string.fttzk_cart_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun CartItemCard(item: CartItemUiState, onPlus: () -> Unit, onMinus: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(width = 1.dp, color = Border, shape = RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
    ) {
        Row(modifier = Modifier.fillMaxWidth()) {
            // Accent strip
            Spacer(
                modifier = Modifier
                    .width(4.dp)
                    .height(76.dp)
                    .background(Accent),
            )
            Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                // Quantity controls moved to the start
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onMinus, modifier = Modifier.size(32.dp)) {
                        Icon(
                            if (item.quantity <= 1) Icons.Rounded.DeleteOutline else Icons.Rounded.Remove,
                            contentDescription = stringResource(R.string.fttzk_decrease_quantity_icon_description),
                            tint = if (item.quantity <= 1) ErrorColor else OnSurface,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    Text("${item.quantity}", style = MaterialTheme.typography.bodyLarge, color = OnSurface, fontWeight = FontWeight.Bold)
                    IconButton(onClick = onPlus, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Rounded.Add, contentDescription = stringResource(R.string.fttzk_increase_quantity_icon_description), tint = Primary, modifier = Modifier.size(18.dp))
                    }
                }
                Spacer(Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(item.productTitle, style = MaterialTheme.typography.bodyMedium, color = OnSurface, fontWeight = FontWeight.SemiBold, maxLines = 2)
                    Text("£${"%.2f".format(item.productPrice)}", style = MaterialTheme.typography.bodyMedium, color = Primary, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.width(8.dp))
                AsyncImage(
                    model = item.productImageUrl,
                    contentDescription = item.productTitle,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(PrimaryContainer.copy(alpha = 0.3f)),
                    contentScale = ContentScale.Crop,
                )
            }
        }
    }
}

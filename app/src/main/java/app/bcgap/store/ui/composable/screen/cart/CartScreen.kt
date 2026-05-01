package app.bcgap.store.ui.composable.screen.cart

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import app.bcgap.store.R
import app.bcgap.store.ui.composable.shared.BottomButtonBox
import app.bcgap.store.ui.composable.shared.DataBasedContainer
import app.bcgap.store.ui.composable.shared.DataEmptyContent
import app.bcgap.store.ui.composable.shared.ItemsList
import app.bcgap.store.ui.state.CartItemUiState
import app.bcgap.store.ui.state.DataUiState
import app.bcgap.store.ui.viewmodel.CartViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun CartScreen(
    modifier: Modifier = Modifier,
    viewModel: CartViewModel = koinViewModel(),
    onNavigateToCheckoutScreen: () -> Unit,
) {
    val cartItemsState by viewModel.cartItemsState.collectAsStateWithLifecycle()
    val totalPrice by viewModel.totalPrice.collectAsStateWithLifecycle()

    val onPlusItemClick = { productId: Int, size: String ->
        viewModel.incrementProductInCart(productId, size)
    }

    val onMinusItemClick = { productId: Int, size: String ->
        viewModel.decrementItemInCart(productId, size)
    }

    CartScreenContent(
        cartItemsState = cartItemsState,
        modifier = modifier,
        totalPrice = totalPrice,
        onPlusItemClick = onPlusItemClick,
        onMinusItemClick = onMinusItemClick,
        onCompleteOrderButtonClick = onNavigateToCheckoutScreen,
    )
}

@Composable
private fun CartScreenContent(
    cartItemsState: DataUiState<List<CartItemUiState>>,
    modifier: Modifier = Modifier,
    totalPrice: Double,
    onPlusItemClick: (Int, String) -> Unit,
    onMinusItemClick: (Int, String) -> Unit,
    onCompleteOrderButtonClick: () -> Unit,
) {
    Column(modifier = modifier) {

        DataBasedContainer(
            dataState = cartItemsState,

            dataPopulated = {
                CartPopulated(
                    cartItems = (cartItemsState as DataUiState.Populated).data,
                    totalPrice = totalPrice,
                    onPlusItemClick = onPlusItemClick,
                    onMinusItemClick = onMinusItemClick,
                    onCompleteOrderButtonClick = onCompleteOrderButtonClick,
                )
            },

            dataEmpty = {
                DataEmptyContent(
                    primaryText = stringResource(R.string.cart_state_empty_primary_text),
                    modifier = Modifier.fillMaxSize(),
                )
            },
        )
    }
}

@Composable
private fun CartPopulated(
    cartItems: List<CartItemUiState>,
    modifier: Modifier = Modifier,
    totalPrice: Double,
    onPlusItemClick: (Int, String) -> Unit,
    onMinusItemClick: (Int, String) -> Unit,
    onCompleteOrderButtonClick: () -> Unit,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        ItemsList(
            items = cartItems,
            modifier = Modifier.weight(1f),
            itemCard = { cartItem ->
                CartItem(
                    cartItem = cartItem,
                    onPlusClick = { onPlusItemClick(cartItem.productId, cartItem.size) },
                    onMinusClick = { onMinusItemClick(cartItem.productId, cartItem.size) },
                )
            }
        )

        BottomButtonBox(
            onButtonClick = onCompleteOrderButtonClick,
            buttonText = stringResource(R.string.button_place_order_label, totalPrice),
        )
    }
}
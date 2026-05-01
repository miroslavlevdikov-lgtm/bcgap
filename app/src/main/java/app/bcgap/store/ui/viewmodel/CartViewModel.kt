package app.bcgap.store.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.bcgap.store.data.repository.CartRepository
import app.bcgap.store.data.repository.ProductRepository
import app.bcgap.store.ui.state.CartItemUiState
import app.bcgap.store.ui.state.DataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class CartViewModel(
    private val cartRepository: CartRepository,
    private val productRepository: ProductRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<DataUiState<List<CartItemUiState>>>(DataUiState.Initial)
    val cartItemsState: StateFlow<DataUiState<List<CartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    private val _totalPrice = MutableStateFlow<Double>(0.0)
    val totalPrice: StateFlow<Double>
        get() = _totalPrice.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                productRepository.observeAll()
            ) { cartItems, products ->

                val productsMap = products.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    productsMap[cartItem.productId]?.let { product ->
                        CartItemUiState(
                            productId = product.id,
                            productTitle = product.title,
                            productPrice = product.price,
                            size = cartItem.size,
                            quantity = cartItem.quantity,
                            productImageRes = product.imageRes,
                        )
                    }
                }

                if (uiItems.isEmpty()) DataUiState.Empty
                else {
                    _totalPrice.value = calculateTotalPrice(uiItems)
                    DataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementProductInCart(productId: Int, size: String) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId, size)
        }
    }

    fun deleteFromCart(productId: Int, size: String) {
        viewModelScope.launch {
            cartRepository.deleteByIdAndSize(productId, size)
        }
    }

    fun decrementItemInCart(productId: Int, size: String) {
        viewModelScope.launch {
            productRepository.getById(productId)?.let { product ->
                cartRepository.decrementProductQuantityOrRemove(product, size)
            }
        }
    }

    private fun calculateTotalPrice(items: List<CartItemUiState>): Double = items.sumOf { item ->
        item.productPrice * item.quantity
    }
}
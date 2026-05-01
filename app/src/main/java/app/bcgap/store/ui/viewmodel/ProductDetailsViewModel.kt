package app.bcgap.store.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import app.bcgap.store.data.model.Product
import app.bcgap.store.data.repository.CartRepository
import app.bcgap.store.data.repository.ProductRepository
import app.bcgap.store.ui.state.DataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductDetailsViewModel(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository,
) : ViewModel() {
    private val _productDetailState =
        MutableStateFlow<DataUiState<Product>>(DataUiState.Initial)
    val productDetailsState: StateFlow<DataUiState<Product>>
        get() = _productDetailState.asStateFlow()

    private val _selectedSize = MutableStateFlow<String?>(null)
    val selectedSize: StateFlow<String?> = _selectedSize.asStateFlow()

    fun selectSize(size: String) {
        _selectedSize.value = size
    }

    fun observeProductDetails(productId: Int) {
        viewModelScope.launch {
            productRepository.observeById(productId).collect { product ->
                _productDetailState.update {
                    DataUiState.from(product)
                }
                if (product != null && _selectedSize.value == null) {
                    _selectedSize.value = product.sizes.firstOrNull()
                }
            }
        }
    }

    fun addProductToCart() {
        viewModelScope.launch {
            val state = _productDetailState.value
            val size = _selectedSize.value
            if (state is DataUiState.Populated && size != null) {
                cartRepository.incrementProductQuantityOrAdd(state.data, size)
            }
        }
    }
}
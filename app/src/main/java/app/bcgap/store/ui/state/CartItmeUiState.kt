package app.bcgap.store.ui.state

import androidx.annotation.DrawableRes

data class CartItemUiState(
    val productId: Int,
    val productTitle: String,
    val productPrice: Double,
    val size: String,
    val quantity: Int,
    @field:DrawableRes val productImageRes: Int? = null,
)
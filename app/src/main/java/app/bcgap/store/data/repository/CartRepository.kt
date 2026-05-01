package app.bcgap.store.data.repository

import app.bcgap.store.data.dao.CartItemDao
import app.bcgap.store.data.entity.CartItemEntity
import app.bcgap.store.data.model.Product
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class CartRepository(
    private val cartItemDao: CartItemDao,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeAll(): Flow<List<CartItemEntity>> {
        return cartItemDao.observeAll()
    }

    suspend fun getAll(): List<CartItemEntity> {
        return cartItemDao.getAll()
    }

    suspend fun deleteByIdAndSize(id: Int, size: String) {
        withContext(coroutineDispatcher) {
            cartItemDao.deleteByIdAndSize(id, size)
        }
    }

    suspend fun deleteAll() {
        withContext(coroutineDispatcher) {
            cartItemDao.deleteAll()
        }
    }

    suspend fun incrementQuantity(productId: Int, size: String) {
        withContext(coroutineDispatcher) {
            cartItemDao.incrementQuantity(productId, size)
        }
    }

    suspend fun incrementProductQuantityOrAdd(product: Product, size: String) {
        withContext(coroutineDispatcher) {
            cartItemDao.incrementProductQuantityOrAdd(product, size)
        }
    }

    suspend fun decrementProductQuantityOrRemove(product: Product, size: String) {
        withContext(coroutineDispatcher) {
            cartItemDao.decrementProductQuantityOrRemove(product, size)
        }
    }
}
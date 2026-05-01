package app.bcgap.store.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow
import app.bcgap.store.data.entity.CartItemEntity
import app.bcgap.store.data.model.Product

@Dao
interface CartItemDao {

    @Query("SELECT * FROM cart_items")
    fun observeAll(): Flow<List<CartItemEntity>>

    @Query("SELECT * FROM cart_items WHERE productId = :productId AND size = :size")
    fun observeByIdAndSize(productId: Int, size: String): Flow<CartItemEntity?>

    @Query("SELECT * FROM cart_items")
    suspend fun getAll(): List<CartItemEntity>

    @Query("SELECT * FROM cart_items WHERE productId = :productId AND size = :size")
    suspend fun getByIdAndSize(productId: Int, size: String): CartItemEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun save(cartItemEntity: CartItemEntity)

    @Query("DELETE FROM cart_items WHERE productId = :productId AND size = :size")
    suspend fun deleteByIdAndSize(productId: Int, size: String)

    @Query("DELETE FROM cart_items")
    suspend fun deleteAll()

    @Query("UPDATE cart_items SET quantity = quantity + 1 WHERE productId = :productId AND size = :size")
    suspend fun incrementQuantity(productId: Int, size: String): Int

    @Transaction
    suspend fun incrementProductQuantityOrAdd(product: Product, size: String) {
        val updated = incrementQuantity(product.id, size)

        if (updated == 0) {
            save(
                CartItemEntity(
                    productId = product.id,
                    size = size,
                    quantity = 1,
                )
            )
        }
    }

    @Query("UPDATE cart_items SET quantity = quantity - 1 WHERE productId = :productId AND size = :size AND quantity > 1")
    suspend fun decrementQuantity(productId: Int, size: String): Int

    @Query("DELETE FROM cart_items WHERE productId = :productId AND size = :size AND quantity = 1")
    suspend fun deleteIfQuantityOne(productId: Int, size: String)

    @Transaction
    suspend fun decrementProductQuantityOrRemove(product: Product, size: String) {
        val updated = decrementQuantity(product.id, size)
        if (updated == 0) {
            deleteIfQuantityOne(product.id, size)
        }
    }
}
package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = :id")
    fun getUserByIdFlow(id: String): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: String): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email AND passwordHash = :password LIMIT 1")
    suspend fun loginWithEmail(email: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE phone = :phone AND passwordHash = :password LIMIT 1")
    suspend fun loginWithPhone(phone: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE role = 'driver'")
    fun getAllDriversFlow(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE role = 'driver' AND isVerified = 0")
    fun getPendingDriversFlow(): Flow<List<UserEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("SELECT * FROM users WHERE role = 'customer'")
    fun getAllCustomersFlow(): Flow<List<UserEntity>>
}

@Dao
interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY timestamp DESC")
    fun getAllOrdersFlow(): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE customerId = :customerId ORDER BY timestamp DESC")
    fun getOrdersForCustomerFlow(customerId: String): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE driverId = :driverId ORDER BY timestamp DESC")
    fun getOrdersForDriverFlow(driverId: String): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE status = 'pending' ORDER BY timestamp DESC")
    fun getPendingOrdersFlow(): Flow<List<OrderEntity>>

    @Query("SELECT * FROM orders WHERE id = :id")
    fun getOrderByIdFlow(id: Int): Flow<OrderEntity?>

    @Query("SELECT * FROM orders WHERE id = :id")
    suspend fun getOrderById(id: Int): OrderEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrder(order: OrderEntity): Long

    @Update
    suspend fun updateOrder(order: OrderEntity)
}

@Dao
interface FavoriteAddressDao {
    @Query("SELECT * FROM favorite_addresses WHERE userId = :userId")
    fun getFavoritesForUserFlow(userId: String): Flow<List<FavoriteAddressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(favorite: FavoriteAddressEntity)

    @Query("DELETE FROM favorite_addresses WHERE id = :id")
    suspend fun deleteFavoriteById(id: Int)
}

@Dao
interface NotificationDao {
    @Query("SELECT * FROM notifications WHERE userId = :userId ORDER BY timestamp DESC")
    fun getNotificationsForUserFlow(userId: String): Flow<List<NotificationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: NotificationEntity)
}

@Dao
interface PromoCodeDao {
    @Query("SELECT * FROM promo_codes")
    fun getAllPromoCodesFlow(): Flow<List<PromoCodeEntity>>

    @Query("SELECT * FROM promo_codes WHERE code = :code LIMIT 1")
    suspend fun getPromoCode(code: String): PromoCodeEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPromoCode(promoCode: PromoCodeEntity)
}

@Database(
    entities = [
        UserEntity::class,
        OrderEntity::class,
        FavoriteAddressEntity::class,
        NotificationEntity::class,
        PromoCodeEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun orderDao(): OrderDao
    abstract fun favoriteAddressDao(): FavoriteAddressDao
    abstract fun notificationDao(): NotificationDao
    abstract fun promoCodeDao(): PromoCodeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "harar_express_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

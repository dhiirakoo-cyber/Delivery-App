package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val role: String, // "customer", "driver", "admin"
    val name: String,
    val email: String,
    val phone: String,
    val passwordHash: String,
    val balance: Double = 1000.0,
    val isVerified: Boolean = false,
    val onlineStatus: Boolean = false,
    val vehicleInfo: String = "",
    val rating: Float = 4.7f,
    val licenseUrl: String = "",
    val nationalIdUrl: String = "",
    val vehicleImageUrl: String = "",
    val latitude: Double = 9.3111, // Default Harar Center
    val longitude: Double = 42.1278
)

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String, // "food", "parcel", "documents", "medicine", "shopping"
    val pickupName: String,
    val pickupLat: Double,
    val pickupLng: Double,
    val destName: String,
    val destLat: Double,
    val destLng: Double,
    val status: String, // "pending", "accepted", "arrived", "delivered", "cancelled"
    val customerId: String,
    val driverId: String? = null,
    val driverName: String? = null,
    val driverPhone: String? = null,
    val fare: Double,
    val distance: Double, // in km
    val rating: Float = 0f,
    val timestamp: Long = System.currentTimeMillis(),
    val otp: String = "1234"
)

@Entity(tableName = "favorite_addresses")
data class FavoriteAddressEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val name: String,
    val address: String,
    val lat: Double,
    val lng: Double
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: String,
    val title: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "promo_codes")
data class PromoCodeEntity(
    @PrimaryKey val code: String,
    val discountPercent: Int,
    val description: String,
    val isActive: Boolean = true
)

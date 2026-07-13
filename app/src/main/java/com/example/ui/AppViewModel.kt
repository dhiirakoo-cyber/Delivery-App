package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import kotlin.math.*

class AppViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val userDao = db.userDao()
    private val orderDao = db.orderDao()
    private val favoriteDao = db.favoriteAddressDao()
    private val notificationDao = db.notificationDao()
    private val promoDao = db.promoCodeDao()

    // --- State Flow variables ---
    private val _currentLanguage = MutableStateFlow("or") // "or" = Afaan Oromoo, "en" = English
    val currentLanguage: StateFlow<String> = _currentLanguage.asStateFlow()

    private val _isDarkMode = MutableStateFlow(true)
    val isDarkMode: StateFlow<Boolean> = _isDarkMode.asStateFlow()

    private val _currentScreen = MutableStateFlow("splash") // "splash", "onboarding", "login", "register", "home", "forgot"
    val currentScreen: StateFlow<String> = _currentScreen.asStateFlow()

    private val _currentUser = MutableStateFlow<UserEntity?>(null)
    val currentUser: StateFlow<UserEntity?> = _currentUser.asStateFlow()

    private val _activeOrder = MutableStateFlow<OrderEntity?>(null)
    val activeOrder: StateFlow<OrderEntity?> = _activeOrder.asStateFlow()

    private val _driverSimLocation = MutableStateFlow<Pair<Double, Double>?>(null) // (Lat, Lng)
    val driverSimLocation: StateFlow<Pair<Double, Double>?> = _driverSimLocation.asStateFlow()

    // Interactive Map State (Simulation)
    val pickupName = MutableStateFlow("")
    val pickupCoords = MutableStateFlow<Pair<Double, Double>>(Pair(9.3111, 42.1278))
    val destName = MutableStateFlow("")
    val destCoords = MutableStateFlow<Pair<Double, Double>>(Pair(9.3135, 42.1325))
    val selectedCategory = MutableStateFlow("food") // "food", "parcel", "documents", "medicine", "shopping"

    // Dynamic computations
    val estimatedDistance = combine(pickupCoords, destCoords) { pick, dest ->
        calculateDistance(pick.first, pick.second, dest.first, dest.second)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 1.2)

    val estimatedFare = estimatedDistance.map { dist ->
        val base = 50.0
        val perKm = 20.0
        base + (dist * perKm)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 74.0)

    // Room Flows
    val customerOrders: StateFlow<List<OrderEntity>> = _currentUser.flatMapLatest { user ->
        if (user != null) orderDao.getOrdersForCustomerFlow(user.id) else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val driverOrders: StateFlow<List<OrderEntity>> = _currentUser.flatMapLatest { user ->
        if (user != null && user.role == "driver") orderDao.getOrdersForDriverFlow(user.id) else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val pendingOrders: StateFlow<List<OrderEntity>> = orderDao.getPendingOrdersFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allOrders: StateFlow<List<OrderEntity>> = orderDao.getAllOrdersFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val favoriteAddresses: StateFlow<List<FavoriteAddressEntity>> = _currentUser.flatMapLatest { user ->
        if (user != null) favoriteDao.getFavoritesForUserFlow(user.id) else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notifications: StateFlow<List<NotificationEntity>> = _currentUser.flatMapLatest { user ->
        if (user != null) notificationDao.getNotificationsForUserFlow(user.id) else flowOf(emptyList())
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val promoCodes: StateFlow<List<PromoCodeEntity>> = promoDao.getAllPromoCodesFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allDrivers: StateFlow<List<UserEntity>> = userDao.getAllDriversFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allCustomers: StateFlow<List<UserEntity>> = userDao.getAllCustomersFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Chat with Driver or Chat with AI
    private val _chatMessages = MutableStateFlow<List<Pair<String, Boolean>>>(emptyList()) // text, isUser
    val chatMessages: StateFlow<List<Pair<String, Boolean>>> = _chatMessages.asStateFlow()

    private val _isAiLoading = MutableStateFlow(false)
    val isAiLoading: StateFlow<Boolean> = _isAiLoading.asStateFlow()

    // Simulation tracking jobs
    private var trackingJob: Job? = null

    init {
        initializeDefaultDatabaseIfNeeded()
    }

    private fun initializeDefaultDatabaseIfNeeded() {
        viewModelScope.launch {
            // Check if default customer exists, if not, pre-populate
            val customer = userDao.getUserById("customer_1")
            if (customer == null) {
                // Insert standard profiles
                userDao.insertUser(
                    UserEntity(
                        id = "customer_1",
                        role = "customer",
                        name = "Abebe Kebede",
                        email = "customer@harar.com",
                        phone = "+251911223344",
                        passwordHash = "customer123",
                        balance = 1200.0,
                        isVerified = true
                    )
                )
                userDao.insertUser(
                    UserEntity(
                        id = "driver_1",
                        role = "driver",
                        name = "Chala Gemechu",
                        email = "driver@harar.com",
                        phone = "+251922445566",
                        passwordHash = "driver123",
                        balance = 350.0,
                        isVerified = true,
                        onlineStatus = true,
                        vehicleInfo = "Bajaj Tricycle (Yellow/Black) - Plate A38491",
                        rating = 4.8f,
                        latitude = 9.3110,
                        longitude = 42.1220
                    )
                )
                userDao.insertUser(
                    UserEntity(
                        id = "driver_pending",
                        role = "driver",
                        name = "Kedir Ahmed",
                        email = "kedir@harar.com",
                        phone = "+251933556677",
                        passwordHash = "kedir123",
                        balance = 0.0,
                        isVerified = false,
                        vehicleInfo = "Suzuki Alto Sedan - Plate B99842",
                        rating = 5.0f,
                        licenseUrl = "https://harar.com/license.png",
                        nationalIdUrl = "https://harar.com/id.png",
                        vehicleImageUrl = "https://harar.com/car.png"
                    )
                )
                userDao.insertUser(
                    UserEntity(
                        id = "admin_1",
                        role = "admin",
                        name = "Harar Express Admin",
                        email = "admin@harar.com",
                        phone = "+251900000000",
                        passwordHash = "admin123",
                        isVerified = true
                    )
                )

                // Insert favorite addresses
                favoriteDao.insertFavorite(
                    FavoriteAddressEntity(
                        userId = "customer_1",
                        name = "Home (Jugol Gate)",
                        address = "Amir Abdullahi Road, Jugol",
                        lat = 9.3122,
                        lng = 42.1294
                    )
                )
                favoriteDao.insertFavorite(
                    FavoriteAddressEntity(
                        userId = "customer_1",
                        name = "Work (Arada Market)",
                        address = "Main Market Square, Harar",
                        lat = 9.3150,
                        lng = 42.1260
                    )
                )

                // Insert promo codes
                promoDao.insertPromoCode(PromoCodeEntity("HARAR15", 15, "15% off your next smart ride", true))
                promoDao.insertPromoCode(PromoCodeEntity("EXPRESS20", 20, "Special 20% off for documents", true))
                promoDao.insertPromoCode(PromoCodeEntity("TELEBIRR", 10, "10% discount on Telebirr checkout", true))
            }
        }
    }

    // --- Authentication Actions ---
    fun login(emailOrPhone: String, pass: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            val user = if (emailOrPhone.contains("@")) {
                userDao.loginWithEmail(emailOrPhone, pass)
            } else {
                userDao.loginWithPhone(emailOrPhone, pass)
            }

            if (user != null) {
                _currentUser.value = user
                _currentScreen.value = "home"
                logNotification(user.id, "Welcome Back", "Welcome to Harar Express, ${user.name}!")
                onResult(true, "Login Successful")
            } else {
                onResult(false, "Invalid credentials or user doesn't exist.")
            }
        }
    }

    fun register(name: String, email: String, phone: String, pass: String, role: String, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || pass.isEmpty()) {
                onResult(false, "All fields are required.")
                return@launch
            }
            val existing = userDao.getUserById(email)
            if (existing != null) {
                onResult(false, "Email already registered.")
                return@launch
            }
            val newUser = UserEntity(
                id = "user_${System.currentTimeMillis()}",
                role = role,
                name = name,
                email = email,
                phone = phone,
                passwordHash = pass,
                isVerified = role == "customer" // Auto verify customers, drivers need admin approval
            )
            userDao.insertUser(newUser)
            _currentUser.value = newUser
            _currentScreen.value = "home"
            logNotification(newUser.id, "Account Created", "Welcome to Harar Express! Your journey begins.")
            onResult(true, "Registration Successful")
        }
    }

    fun submitDriverDocuments(vehicleInfo: String, license: String, idCard: String, carPhoto: String) {
        viewModelScope.launch {
            val user = _currentUser.value ?: return@launch
            val updated = user.copy(
                vehicleInfo = vehicleInfo,
                licenseUrl = license,
                nationalIdUrl = idCard,
                vehicleImageUrl = carPhoto,
                isVerified = false // Needs admin approval again
            )
            userDao.updateUser(updated)
            _currentUser.value = updated
            logNotification(user.id, "Docs Uploaded", "Your verification documents have been submitted to admin.")
        }
    }

    fun toggleDriverOnline() {
        viewModelScope.launch {
            val user = _currentUser.value ?: return@launch
            val updated = user.copy(onlineStatus = !user.onlineStatus)
            userDao.updateUser(updated)
            _currentUser.value = updated
        }
    }

    fun logout() {
        _currentUser.value = null
        _activeOrder.value = null
        _chatMessages.value = emptyList()
        _currentScreen.value = "onboarding"
    }

    // --- Order Lifecycle Actions ---
    fun createDeliveryOrder(onComplete: () -> Unit) {
        viewModelScope.launch {
            val customer = _currentUser.value ?: return@launch
            val order = OrderEntity(
                category = selectedCategory.value,
                pickupName = pickupName.value.ifEmpty { "My Location" },
                pickupLat = pickupCoords.value.first,
                pickupLng = pickupCoords.value.second,
                destName = destName.value.ifEmpty { "Jugol Ancient Walled Gate" },
                destLat = destCoords.value.first,
                destLng = destCoords.value.second,
                status = "pending",
                customerId = customer.id,
                fare = estimatedFare.value,
                distance = estimatedDistance.value,
                otp = (1000..9999).random().toString()
            )

            val orderId = orderDao.insertOrder(order)
            val savedOrder = orderDao.getOrderById(orderId.toInt())
            _activeOrder.value = savedOrder

            logNotification(customer.id, "Order Placed", "Searching for driver for your ${order.category} delivery...")

            // Start Simulated Driver Matching (Auto-assignment after 4 seconds)
            simulateDriverMatching(orderId.toInt())
            onComplete()
        }
    }

    private fun simulateDriverMatching(orderId: Int) {
        viewModelScope.launch {
            delay(4000)
            val current = _activeOrder.value
            if (current != null && current.id == orderId && current.status == "pending") {
                // Find online driver
                val activeDriver = userDao.getUserById("driver_1") ?: return@launch
                val updated = current.copy(
                    status = "accepted",
                    driverId = activeDriver.id,
                    driverName = activeDriver.name,
                    driverPhone = activeDriver.phone
                )
                orderDao.updateOrder(updated)
                _activeOrder.value = updated

                logNotification(current.customerId, "Driver Found", "${activeDriver.name} has accepted your delivery order!")
                logNotification(activeDriver.id, "New Delivery", "You have been assigned to order #${orderId}.")

                // Start simulated movement towards pickup
                simulateDriverPathing(updated)
            }
        }
    }

    private fun simulateDriverPathing(order: OrderEntity) {
        trackingJob?.cancel()
        trackingJob = viewModelScope.launch {
            // Driver starts at driver default coords and moves to pickup, then to destination
            val driverStart = Pair(9.3110, 42.1220)
            val pickup = Pair(order.pickupLat, order.pickupLng)
            val destination = Pair(order.destLat, order.destLng)

            // Step 1: Move to Pickup (3 steps)
            _driverSimLocation.value = driverStart
            for (i in 1..3) {
                delay(3000)
                val lat = driverStart.first + (pickup.first - driverStart.first) * (i / 3.0)
                val lng = driverStart.second + (pickup.second - driverStart.second) * (i / 3.0)
                _driverSimLocation.value = Pair(lat, lng)
            }

            // Arrived at pickup
            val arrived = orderDao.getOrderById(order.id)?.copy(status = "arrived") ?: return@launch
            orderDao.updateOrder(arrived)
            _activeOrder.value = arrived
            logNotification(order.customerId, "Driver Arrived", "Your driver is waiting at the pickup location. Share OTP: ${order.otp}")

            delay(6000) // Wait at pickup

            // Step 2: Move to Destination (4 steps)
            val transit = orderDao.getOrderById(order.id)?.copy(status = "transit")
            if (transit != null) {
                orderDao.updateOrder(transit)
                _activeOrder.value = transit
            }

            for (i in 1..4) {
                delay(3000)
                val lat = pickup.first + (destination.first - pickup.first) * (i / 4.0)
                val lng = pickup.second + (destination.second - pickup.second) * (i / 4.0)
                _driverSimLocation.value = Pair(lat, lng)
            }

            // Arrived at destination
            val delivered = orderDao.getOrderById(order.id)?.copy(status = "delivered") ?: return@launch
            orderDao.updateOrder(delivered)
            _activeOrder.value = delivered

            // Deduct customer balance, award driver earnings
            val customer = userDao.getUserById(order.customerId)
            val driver = userDao.getUserById("driver_1")
            if (customer != null) {
                userDao.updateUser(customer.copy(balance = (customer.balance - order.fare).coerceAtLeast(0.0)))
            }
            if (driver != null) {
                userDao.updateUser(driver.copy(balance = driver.balance + (order.fare * 0.85))) // 15% system fee
            }

            // Update local user state if currently logged in
            _currentUser.value?.let { current ->
                if (current.id == order.customerId) {
                    _currentUser.value = userDao.getUserById(current.id)
                } else if (current.id == "driver_1") {
                    _currentUser.value = userDao.getUserById("driver_1")
                }
            }

            logNotification(order.customerId, "Delivery Completed", "Package delivered! Thank you for using Harar Express.")
            logNotification("driver_1", "Earnings Credited", "Order #${order.id} completed. Birr ${(order.fare * 0.85).toInt()} credited.")
        }
    }

    fun driverAcceptOrder(order: OrderEntity) {
        viewModelScope.launch {
            val driver = _currentUser.value ?: return@launch
            val updated = order.copy(
                status = "accepted",
                driverId = driver.id,
                driverName = driver.name,
                driverPhone = driver.phone
            )
            orderDao.updateOrder(updated)
            _activeOrder.value = updated
            logNotification(order.customerId, "Driver Assigned", "${driver.name} is on the way!")
            simulateDriverPathing(updated)
        }
    }

    fun updateOrderStatus(order: OrderEntity, status: String) {
        viewModelScope.launch {
            val updated = order.copy(status = status)
            orderDao.updateOrder(updated)
            _activeOrder.value = updated
            if (status == "delivered") {
                // Settle payments
                val customer = userDao.getUserById(order.customerId)
                val driver = order.driverId?.let { userDao.getUserById(it) }
                if (customer != null) {
                    userDao.updateUser(customer.copy(balance = (customer.balance - order.fare).coerceAtLeast(0.0)))
                }
                if (driver != null) {
                    userDao.updateUser(driver.copy(balance = driver.balance + (order.fare * 0.85)))
                }
                _currentUser.value?.let { current ->
                    _currentUser.value = userDao.getUserById(current.id)
                }
                logNotification(order.customerId, "Delivery Successful", "Delivered successfully! Fare was Birr ${order.fare}.")
            }
        }
    }

    fun submitOrderRating(order: OrderEntity, score: Float) {
        viewModelScope.launch {
            val updated = order.copy(rating = score)
            orderDao.updateOrder(updated)
            _activeOrder.value = updated
            logNotification(order.customerId, "Rating Saved", "Thank you for rating your experience $score stars!")
        }
    }

    fun cancelOrder(order: OrderEntity) {
        viewModelScope.launch {
            trackingJob?.cancel()
            val updated = order.copy(status = "cancelled")
            orderDao.updateOrder(updated)
            _activeOrder.value = null
            _driverSimLocation.value = null
            logNotification(order.customerId, "Order Cancelled", "Your delivery order has been cancelled.")
            if (order.driverId != null) {
                logNotification(order.driverId, "Trip Cancelled", "Order #${order.id} was cancelled by the customer.")
            }
        }
    }

    // --- Favorite Addresses ---
    fun addFavoriteAddress(name: String, address: String, lat: Double, lng: Double) {
        viewModelScope.launch {
            val user = _currentUser.value ?: return@launch
            favoriteDao.insertFavorite(
                FavoriteAddressEntity(
                    userId = user.id,
                    name = name,
                    address = address,
                    lat = lat,
                    lng = lng
                )
            )
        }
    }

    fun deleteFavoriteAddress(id: Int) {
        viewModelScope.launch {
            favoriteDao.deleteFavoriteById(id)
        }
    }

    // --- Admin Operations ---
    fun approveDriver(driverId: String) {
        viewModelScope.launch {
            val driver = userDao.getUserById(driverId)
            if (driver != null) {
                val updated = driver.copy(isVerified = true)
                userDao.updateUser(updated)
                logNotification(driverId, "Driver Approved", "Congratulations! Your profile has been verified. You can now accept deliveries.")
            }
        }
    }

    fun rejectDriver(driverId: String) {
        viewModelScope.launch {
            val driver = userDao.getUserById(driverId)
            if (driver != null) {
                val updated = driver.copy(isVerified = false, licenseUrl = "", nationalIdUrl = "")
                userDao.updateUser(updated)
                logNotification(driverId, "Application Rejected", "Your application was rejected. Please upload clear documents and resubmit.")
            }
        }
    }

    fun createPromoCode(code: String, percent: Int, desc: String) {
        viewModelScope.launch {
            promoDao.insertPromoCode(PromoCodeEntity(code.uppercase(), percent, desc, true))
        }
    }

    // --- Smart AI Chat & Gemini Service ---
    fun sendAssistantMessage(text: String) {
        if (text.trim().isEmpty()) return
        _chatMessages.value = _chatMessages.value + Pair(text, true)
        _isAiLoading.value = true

        viewModelScope.launch {
            val reply = GeminiService.askAssistant(text)
            _isAiLoading.value = false
            _chatMessages.value = _chatMessages.value + Pair(reply, false)
        }
    }

    fun clearAssistantChat() {
        _chatMessages.value = emptyList()
    }

    // --- Settings & Localization ---
    fun setLanguage(lang: String) {
        _currentLanguage.value = lang
    }

    fun toggleDarkMode() {
        _isDarkMode.value = !_isDarkMode.value
    }

    // --- Local Wallet Deposit Sim ---
    fun depositWallet(amount: Double, provider: String) {
        viewModelScope.launch {
            val user = _currentUser.value ?: return@launch
            val updated = user.copy(balance = user.balance + amount)
            userDao.updateUser(updated)
            _currentUser.value = updated
            logNotification(user.id, "Wallet Top-up", "Birr ${amount.toInt()} successfully deposited via $provider.")
        }
    }

    // --- Internal Helpers ---
    private suspend fun logNotification(userId: String, title: String, message: String) {
        notificationDao.insertNotification(
            NotificationEntity(
                userId = userId,
                title = title,
                message = message
            )
        )
    }

    private fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371.0 // Earth's radius in km
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2.0) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2.0)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return (r * c * 100.0).roundToInt() / 100.0 // Round to 2 decimal places
    }
}

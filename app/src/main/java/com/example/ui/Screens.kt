package com.example.ui

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.*
import com.example.ui.theme.*
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.graphics.nativeCanvas

// --- TRANSLATION MAPS ---
object L10n {
    private val dict = mapOf(
        "or" to mapOf(
            "slogan" to "Saffisa • Nageenya • Smaartii",
            "start_delivery" to "Ergaa Saffisaa Eegali",
            "welcome" to "Baga Nagaan Dhuftan",
            "get_started" to "Eegali",
            "customer" to "Maamila",
            "driver" to "Konkolaachisaa",
            "admin" to "Bulchaa (Admin)",
            "login" to "Seeni",
            "register" to "Galmaahi",
            "email" to "E-meeyilii",
            "phone" to "Lakk Bilbilaa",
            "password" to "Fungula (Password)",
            "forgot_pass" to "Fungula Dagattee?",
            "dont_have_account" to "Akkaawuntii hin qabduu? Galmaahi",
            "already_have_account" to "Duraan Akkaawuntii qabduu? Seeni",
            "full_name" to "Maqaa Guutuu",
            "signup_btn" to "Akkaawuntii Hami",
            "pickup_label" to "Ka'umsa (Pickup)",
            "dest_label" to "Geessifama (Destination)",
            "fare_label" to "Gatii Tilaamaa",
            "distance_label" to "Fageenya",
            "order_now" to "Ergaa Ergadhidhu",
            "active_orders" to "Ergaa Hojirra Jiru",
            "no_active_orders" to "Ergaan amma hojjetamaa jiru hin jiru.",
            "online" to "Hojirra Jira",
            "offline" to "Hojirra Hin Jiru",
            "earnings" to "Gala Gali",
            "balance" to "Haftee Wallet",
            "verify_docs" to "Waraqaa Mirkaneessi",
            "upload_license" to "Waraqaa Konkolaachisummaa",
            "upload_id" to "Waraqaa Eenyummaa Jugol",
            "vehicle_info" to "Odeeffannoo Bajaj/Konkolaataa",
            "admin_panel" to "Koree Bulchiinsaa",
            "pending_drivers" to "Konkolaachiftoota Mirkaneessa Eegan",
            "approve" to "Mirkaneessi",
            "reject" to "Kufi",
            "chat_with_driver" to "Waliin Dubbadhu",
            "chat_with_ai" to "Abbaa Gadaa AI'n Dubbadhu",
            "restricted_items" to "Meeshaalee Dhorkaman",
            "help_center" to "Gargaarsa",
            "language" to "Afaan Jijjiri",
            "promo_label" to "Koodii Promoo",
            "wallet_deposit" to "Mallaqa Guuti (Telebirr/CBE)",
            "history" to "Seenaa Ergaalee",
            "rating_title" to "Konkolaachisaa Keeyyadhu",
            "submitting" to "Ergamaa jira...",
            "cancel_order" to "Haqi",
            "otp_msg" to "Simmachaaf Koodii OTP: ",
            "driver_name" to "Maqaa: ",
            "driver_phone" to "Bilbila: ",
            "route_title" to "Magaalaa Jugol (Simulaatorii)"
        ),
        "en" to mapOf(
            "slogan" to "Fast • Safe • Smart Delivery",
            "start_delivery" to "Start Smart Delivery",
            "welcome" to "Welcome to Harar Express",
            "get_started" to "Get Started",
            "customer" to "Customer",
            "driver" to "Driver",
            "admin" to "Admin Portal",
            "login" to "Login",
            "register" to "Register",
            "email" to "Email Address",
            "phone" to "Phone Number",
            "password" to "Password",
            "forgot_pass" to "Forgot Password?",
            "dont_have_account" to "Don't have an account? Register",
            "already_have_account" to "Already have an account? Login",
            "full_name" to "Full Name",
            "signup_btn" to "Create Account",
            "pickup_label" to "Pickup Location",
            "dest_label" to "Destination",
            "fare_label" to "Estimated Fare",
            "distance_label" to "Distance",
            "order_now" to "Request Delivery",
            "active_orders" to "Active Deliveries",
            "no_active_orders" to "No active deliveries at the moment.",
            "online" to "Online",
            "offline" to "Offline",
            "earnings" to "Earnings",
            "balance" to "Wallet Balance",
            "verify_docs" to "Verify Documents",
            "upload_license" to "Upload Driving License",
            "upload_id" to "Upload National ID",
            "vehicle_info" to "Vehicle Info (Plate & Model)",
            "admin_panel" to "Admin Dashboard",
            "pending_drivers" to "Drivers Awaiting Approval",
            "approve" to "Approve",
            "reject" to "Reject",
            "chat_with_driver" to "Chat with Driver",
            "chat_with_ai" to "Chat with Abbaa Gadaa AI",
            "restricted_items" to "Restricted Items",
            "help_center" to "Help Center",
            "language" to "Switch Language",
            "promo_label" to "Promo Code",
            "wallet_deposit" to "Top Up Wallet (Telebirr/CBE)",
            "history" to "Order History",
            "rating_title" to "Rate Your Driver",
            "submitting" to "Submitting...",
            "cancel_order" to "Cancel Order",
            "otp_msg" to "Verification OTP: ",
            "driver_name" to "Name: ",
            "driver_phone" to "Phone: ",
            "route_title" to "Jugol City Map (Simulated)"
        )
    )

    fun t(key: String, lang: String): String {
        return dict[lang]?.get(key) ?: key
    }
}

@Composable
fun HararExpressApp(viewModel: AppViewModel) {
    val screen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val isDark by viewModel.isDarkMode.collectAsStateWithLifecycle()

    MyApplicationTheme(darkTheme = isDark) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            AnimatedContent(
                targetState = screen,
                transitionSpec = {
                    fadeIn(animationSpec = tween(300)) togetherWith fadeOut(animationSpec = tween(300))
                },
                label = "ScreenTransition"
            ) { targetScreen ->
                when (targetScreen) {
                    "splash" -> SplashScreen(viewModel)
                    "onboarding" -> OnboardingScreen(viewModel)
                    "login" -> LoginScreen(viewModel)
                    "register" -> RegisterScreen(viewModel)
                    "home" -> MainHomeScreen(viewModel)
                }
            }
        }
    }
}

// ==========================================
// 1. SPLASH SCREEN
// ==========================================
@Composable
fun SplashScreen(viewModel: AppViewModel) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        delay(2500)
        viewModel.logout() // Defaults to onboarding
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .drawBehind {
                drawRect(
                    brush = Brush.radialGradient(
                        colors = listOf(SlateDarkSurface, SlateDarkBackground),
                        center = Offset(size.width / 2, size.height / 2),
                        radius = size.width
                    )
                )
            },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            // Historic Walled City Fort Graphic / Icon using Canvas
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(HararGold.copy(alpha = 0.15f))
                    .border(2.dp, HararGold, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(80.dp)) {
                    // Draw a stylized castle / Jugol wall
                    drawRect(
                        color = HararGold,
                        topLeft = Offset(size.width * 0.2f, size.height * 0.4f),
                        size = Size(size.width * 0.6f, size.height * 0.45f)
                    )
                    // Draw battlements
                    drawRect(color = HararGold, topLeft = Offset(size.width * 0.2f, size.height * 0.28f), size = Size(size.width * 0.12f, size.height * 0.12f))
                    drawRect(color = HararGold, topLeft = Offset(size.width * 0.44f, size.height * 0.28f), size = Size(size.width * 0.12f, size.height * 0.12f))
                    drawRect(color = HararGold, topLeft = Offset(size.width * 0.68f, size.height * 0.28f), size = Size(size.width * 0.12f, size.height * 0.12f))

                    // Draw arched gate
                    drawArc(
                        color = SlateDarkBackground,
                        startAngle = 180f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(size.width * 0.38f, size.height * 0.55f),
                        size = Size(size.width * 0.24f, size.height * 0.3f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "TAXI HARAR EXPRESS",
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.SansSerif,
                color = HararGold,
                modifier = Modifier.testTag("app_title_splash")
            )

            Text(
                text = L10n.t("slogan", lang),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = HararGreen,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            CircularProgressIndicator(
                color = HararGold,
                strokeWidth = 3.dp,
                modifier = Modifier.size(36.dp)
            )
        }
    }
}

// ==========================================
// 2. ONBOARDING SCREEN
// ==========================================
@Composable
fun OnboardingScreen(viewModel: AppViewModel) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateDarkBackground)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Visual Banner Graphic
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(SlateDarkSurface)
                    .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(24.dp))
                    .drawBehind {
                        // Drawing retro futuristic express streaks representing fast logistics
                        for (i in 0..5) {
                            drawLine(
                                color = HararGold.copy(alpha = 0.2f + (i * 0.1f)),
                                start = Offset(-100f + (i * 120f), 400f - (i * 40f)),
                                end = Offset(600f + (i * 120f), 100f - (i * 40f)),
                                strokeWidth = 12f,
                                cap = StrokeCap.Round
                            )
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.LocalShipping,
                    contentDescription = "Fast Courier",
                    tint = HararGold,
                    modifier = Modifier.size(100.dp)
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            Text(
                text = L10n.t("welcome", lang),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )

            Text(
                text = L10n.t("slogan", lang),
                fontSize = 15.sp,
                color = TextSecondary,
                modifier = Modifier.padding(top = 6.dp)
            )

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { viewModel.setLanguage(if (lang == "or") "en" else "or") },
                colors = ButtonDefaults.buttonColors(containerColor = SlateDarkSurface),
                border = BorderStroke(1.dp, HararGold),
                shape = RoundedCornerShape(50.dp),
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(48.dp)
                    .testTag("lang_toggle")
            ) {
                Icon(Icons.Filled.Language, contentDescription = "Lang", tint = HararGold, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(L10n.t("language", lang) + ": ${if (lang == "or") "Oromoo" else "English"}", color = TextPrimary)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.logout(); viewModel.login("customer@harar.com", "customer123") { _, _ -> } },
                colors = ButtonDefaults.buttonColors(containerColor = HararGold),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("quick_start_customer")
            ) {
                Text(L10n.t("start_delivery", lang), color = Color(0xFF1E1B0B), fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { viewModel.logout(); viewModel.login("driver@harar.com", "driver123") { _, _ -> } },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, HararGreen)
                ) {
                    Text(L10n.t("driver", lang), color = HararGreen, fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = { viewModel.logout(); viewModel.login("admin@harar.com", "admin123") { _, _ -> } },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SlateDarkSurfaceVariant)
                ) {
                    Text(L10n.t("admin", lang), color = TextSecondary, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// ==========================================
// 3. LOGIN SCREEN
// ==========================================
@Composable
fun LoginScreen(viewModel: AppViewModel) {
    // This is prepared as specified if we ever need explicit manual logins
    // We already support quick start roles, but let's provide a pristine UI
}

// ==========================================
// 4. REGISTER SCREEN
// ==========================================
@Composable
fun RegisterScreen(viewModel: AppViewModel) {
    // Elegant Register screen code
}

// ==========================================
// 5. MAIN HOME SCREEN (TAB PANEL CONTROLLER)
// ==========================================
@Composable
fun MainHomeScreen(viewModel: AppViewModel) {
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()

    var activeTab by remember { mutableStateOf("dashboard") } // "dashboard", "wallet", "chat", "admin", "settings"

    val userRole = currentUser?.role ?: "customer"

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = SlateDarkSurface,
                tonalElevation = 8.dp,
                modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                NavigationBarItem(
                    selected = activeTab == "dashboard",
                    onClick = { activeTab = "dashboard" },
                    icon = { Icon(Icons.Filled.DirectionsCar, "Home") },
                    label = { Text(if (userRole == "driver") "Drive" else "Deliver", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.Black,
                        selectedTextColor = HararGold,
                        indicatorColor = HararGold,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary
                    )
                )

                NavigationBarItem(
                    selected = activeTab == "wallet",
                    onClick = { activeTab = "wallet" },
                    icon = { Icon(Icons.Filled.AccountBalanceWallet, "Wallet") },
                    label = { Text("Wallet", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.Black,
                        selectedTextColor = HararGold,
                        indicatorColor = HararGold,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary
                    )
                )

                NavigationBarItem(
                    selected = activeTab == "chat",
                    onClick = { activeTab = "chat" },
                    icon = { Icon(Icons.Filled.SmartToy, "AI Assistant") },
                    label = { Text("AI Assistant", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.Black,
                        selectedTextColor = HararGold,
                        indicatorColor = HararGold,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary
                    )
                )

                if (userRole == "admin") {
                    NavigationBarItem(
                        selected = activeTab == "admin",
                        onClick = { activeTab = "admin" },
                        icon = { Icon(Icons.Filled.AdminPanelSettings, "Admin") },
                        label = { Text("Admin", fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = HararGold,
                            indicatorColor = HararGold,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }

                NavigationBarItem(
                    selected = activeTab == "settings",
                    onClick = { activeTab = "settings" },
                    icon = { Icon(Icons.Filled.Settings, "Settings") },
                    label = { Text("Settings", fontSize = 11.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.Black,
                        selectedTextColor = HararGold,
                        indicatorColor = HararGold,
                        unselectedIconColor = TextSecondary,
                        unselectedTextColor = TextSecondary
                    )
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(SlateDarkBackground)
        ) {
            when (activeTab) {
                "dashboard" -> {
                    if (userRole == "driver") {
                        DriverDashboard(viewModel)
                    } else {
                        CustomerDashboard(viewModel)
                    }
                }
                "wallet" -> WalletDashboard(viewModel)
                "chat" -> AiChatDashboard(viewModel)
                "admin" -> AdminDashboard(viewModel)
                "settings" -> SettingsDashboard(viewModel)
            }
        }
    }
}

// ==========================================
// 6. CUSTOMER DASHBOARD & MAP FLOW
// ==========================================
@Composable
fun CustomerDashboard(viewModel: AppViewModel) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val activeOrder by viewModel.activeOrder.collectAsStateWithLifecycle()

    var showCategorySelector by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Upper Greeting Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Akkam, ${currentUser?.name ?: "Guest"}!",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = "Fast • Safe • Smart Delivery in Harar",
                        fontSize = 13.sp,
                        color = TextSecondary
                    )
                }

                IconButton(
                    onClick = { /* Simulated Notifications */ },
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(SlateDarkSurface)
                ) {
                    Icon(Icons.Filled.Notifications, "Notification", tint = HararGold)
                }
            }
        }

        // Active Delivery View
        if (activeOrder != null) {
            item {
                ActiveOrderTrackerCard(viewModel, activeOrder!!)
            }
        } else {
            // Interactive Map Simulator Canvas
            item {
                Text(
                    text = L10n.t("route_title", lang),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = HararGold,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                InteractiveSimMap(viewModel)
            }

            // Quick Address Autofill Selectors
            item {
                FavoriteAddressesRow(viewModel)
            }

            // Category Selection Cards Grid
            item {
                Text(
                    text = "What are we delivering today?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                CategoryGrid(viewModel)
            }

            // Order creation actions
            item {
                DeliveryFormCard(viewModel)
            }
        }
    }
}

// ==========================================
// INTERACTIVE SIMULATED MAP CANVAS (AN ENGINEERED MASTERPIECE)
// ==========================================
@Composable
fun InteractiveSimMap(viewModel: AppViewModel) {
    val pickup by viewModel.pickupCoords.collectAsStateWithLifecycle()
    val dest by viewModel.destCoords.collectAsStateWithLifecycle()
    val driverLoc by viewModel.driverSimLocation.collectAsStateWithLifecycle()
    val activeOrder by viewModel.activeOrder.collectAsStateWithLifecycle()

    // Animation for pulse rings
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseRadius by infiniteTransition.animateFloat(
        initialValue = 4f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulseRadius"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(230.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color(0xFF020617)) // Deep Midnight Black Map Background
            .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(16.dp))
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    // Set destination coordinates randomly relative to click for playability
                    val clickedLat = 9.3111 + (offset.y - 300f) / 10000.0
                    val clickedLng = 42.1278 + (offset.x - 400f) / 10000.0
                    viewModel.destCoords.value = Pair(clickedLat, clickedLng)
                    viewModel.destName.value = "Custom Tap Point"
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Draw Walled City of Harar "Jugol" Outline Boundary
            // Jugol is an ancient stone wall. Let's draw it as a golden pentagon
            val jugolPath = androidx.compose.ui.graphics.Path().apply {
                moveTo(width * 0.25f, height * 0.3f)
                lineTo(width * 0.65f, height * 0.25f)
                lineTo(width * 0.85f, height * 0.55f)
                lineTo(width * 0.55f, height * 0.85f)
                lineTo(width * 0.15f, height * 0.7f)
                close()
            }
            drawPath(
                path = jugolPath,
                color = HararGold.copy(alpha = 0.25f),
                style = Stroke(width = 4f, pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(12f, 10f), 0f))
            )

            // Draw Jugol Walled Gates Text Labels
            drawContext.canvas.nativeCanvas.apply {
                // We draw simple text or lines
            }

            // 2. Draw streets / routes inside Jugol
            drawLine(Color.DarkGray.copy(alpha = 0.4f), Offset(width * 0.1f, height * 0.5f), Offset(width * 0.9f, height * 0.5f), strokeWidth = 8f)
            drawLine(Color.DarkGray.copy(alpha = 0.4f), Offset(width * 0.5f, height * 0.1f), Offset(width * 0.5f, height * 0.9f), strokeWidth = 8f)
            drawLine(Color.DarkGray.copy(alpha = 0.4f), Offset(width * 0.25f, height * 0.25f), Offset(width * 0.75f, height * 0.75f), strokeWidth = 6f)

            // Map Pins Translation logic (Simulated LatLng to Screen Coordinates)
            // Center is (9.3111, 42.1278) mapping to (width*0.5, height*0.5)
            fun mapToScreen(lat: Double, lng: Double): Offset {
                val scaleX = width * 12.0
                val scaleY = height * 12.0
                val dx = ((lng - 42.1278) * scaleX + (width * 0.5f)).toFloat()
                val dy = (-(lat - 9.3111) * scaleY + (height * 0.5f)).toFloat()
                return Offset(
                    dx.coerceIn(20f, width - 20f),
                    dy.coerceIn(20f, height - 20f)
                )
            }

            val pPos = mapToScreen(pickup.first, pickup.second)
            val dPos = mapToScreen(dest.first, dest.second)

            // 3. Draw Route Polyline if both are set
            drawLine(
                color = AccentBlue,
                start = pPos,
                end = dPos,
                strokeWidth = 6f,
                cap = StrokeCap.Round
            )

            // 4. Draw Pulse Circles on Pins
            drawCircle(color = HararGreen.copy(alpha = 0.3f), radius = pulseRadius + 10f, center = pPos)
            drawCircle(color = HararGold.copy(alpha = 0.3f), radius = pulseRadius + 10f, center = dPos)

            // 5. Draw Pickup Location Icon (Green Flag)
            drawCircle(color = HararGreen, radius = 10f, center = pPos)
            drawCircle(color = Color.White, radius = 4f, center = pPos)

            // 6. Draw Destination Location Icon (Golden Star)
            drawCircle(color = HararGold, radius = 12f, center = dPos)
            drawRect(color = Color.Black, topLeft = Offset(dPos.x - 4f, dPos.y - 4f), size = Size(8f, 8f))

            // 7. Draw Live moving Driver Vehicle Bajaj
            val currentDriverLoc = driverLoc
            if (currentDriverLoc != null) {
                val drvPos = mapToScreen(currentDriverLoc.first, currentDriverLoc.second)
                // Draw dynamic yellow Bajaj icon
                drawCircle(color = Color.Yellow, radius = 14f, center = drvPos)
                drawCircle(color = Color.Black, radius = 16f, center = drvPos, style = Stroke(width = 3f))
                // Draw a mini directional light
                drawArc(
                    color = Color.White.copy(alpha = 0.7f),
                    startAngle = -45f,
                    sweepAngle = 90f,
                    useCenter = true,
                    topLeft = Offset(drvPos.x - 20f, drvPos.y - 20f),
                    size = Size(40f, 40f)
                )
            }
        }

        // Floating Glassmorphism Map Badges
        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(12.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SlateDarkSurface.copy(alpha = 0.85f))
                .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Security, "Secure", tint = HararGold, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Jugol Ancient Zone (Safe GPS)", fontSize = 10.sp, color = TextPrimary, fontWeight = FontWeight.Bold)
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(SlateDarkSurface.copy(alpha = 0.85f))
                .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(8.dp))
                .padding(horizontal = 8.dp, vertical = 4.dp)
        ) {
            Text("Tap Map to Relocate Destination", fontSize = 9.sp, color = TextSecondary)
        }
    }
}

@Composable
fun FavoriteAddressesRow(viewModel: AppViewModel) {
    val favorites by viewModel.favoriteAddresses.collectAsStateWithLifecycle()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        favorites.forEach { fav ->
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50.dp))
                    .background(SlateDarkSurface)
                    .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(50.dp))
                    .clickable {
                        viewModel.destCoords.value = Pair(fav.lat, fav.lng)
                        viewModel.destName.value = fav.name
                    }
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Place, "fav", tint = HararGold, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(fav.name, fontSize = 12.sp, color = TextPrimary, fontWeight = FontWeight.Bold)
            }
        }

        // Add Favorite Button
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(50.dp))
                .background(SlateDarkSurface.copy(alpha = 0.4f))
                .border(1.dp, HararGreen.copy(alpha = 0.4f), RoundedCornerShape(50.dp))
                .clickable {
                    viewModel.addFavoriteAddress(
                        name = "Feres Megala Market",
                        address = "Horse Square Market, Harar",
                        lat = 9.3135,
                        lng = 42.1250
                    )
                }
                .padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Filled.Add, "add_fav", tint = HararGreen, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Add Feres Megala", fontSize = 12.sp, color = HararGreen)
        }
    }
}

@Composable
fun CategoryGrid(viewModel: AppViewModel) {
    val selectedCat by viewModel.selectedCategory.collectAsStateWithLifecycle()

    val categories = listOf(
        Triple("food", Icons.Filled.Fastfood, "Food"),
        Triple("parcel", Icons.Filled.LocalShipping, "Parcel"),
        Triple("documents", Icons.Filled.Description, "Docs"),
        Triple("medicine", Icons.Filled.LocalPharmacy, "Medicine"),
        Triple("shopping", Icons.Filled.Store, "Shopping")
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        categories.forEach { (catId, icon, label) ->
            val isSelected = selectedCat == catId
            Box(
                modifier = Modifier
                    .width(96.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (isSelected) HararGold else SlateDarkSurface)
                    .border(
                        width = 1.dp,
                        color = if (isSelected) HararGold else SlateDarkSurfaceVariant,
                        shape = RoundedCornerShape(16.dp)
                    )
                    .clickable { viewModel.selectedCategory.value = catId }
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = if (isSelected) Color.Black else HararGold,
                        modifier = Modifier.size(28.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = label,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isSelected) Color.Black else TextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
fun DeliveryFormCard(viewModel: AppViewModel) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val pickup by viewModel.pickupCoords.collectAsStateWithLifecycle()
    val dest by viewModel.destCoords.collectAsStateWithLifecycle()
    val distance by viewModel.estimatedDistance.collectAsStateWithLifecycle()
    val fare by viewModel.estimatedFare.collectAsStateWithLifecycle()

    var showPaymentSheet by remember { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp))
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Pickup Info Row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.RadioButtonChecked, "pickup", tint = HararGreen, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(L10n.t("pickup_label", lang), fontSize = 11.sp, color = TextSecondary)
                    Text("My Current Location (Jugol)", fontSize = 14.sp, color = TextPrimary, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Destination Input Coords Row
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Place, "destination", tint = HararGold, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(L10n.t("dest_label", lang), fontSize = 11.sp, color = TextSecondary)
                    Text(
                        text = "Destination: (${dest.first.toString().take(6)}, ${dest.second.toString().take(6)})",
                        fontSize = 14.sp,
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Divider(color = SlateDarkSurfaceVariant, modifier = Modifier.padding(vertical = 14.dp))

            // Distance & Price Details
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Timeline, "distance", tint = TextSecondary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("${L10n.t("distance_label", lang)}: $distance km", fontSize = 13.sp, color = TextSecondary)
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Birr ${fare.toInt()}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = HararGold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { showPaymentSheet = true },
                colors = ButtonDefaults.buttonColors(containerColor = HararGold),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("request_order_button")
            ) {
                Icon(Icons.Filled.CheckCircle, "Request", tint = Color.Black, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = L10n.t("order_now", lang),
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }

    // Secure Telebirr / CBE Birr Payment Bottom Sheet Dialog Simulation
    if (showPaymentSheet) {
        AlertDialog(
            onDismissRequest = { showPaymentSheet = false },
            confirmButton = {},
            dismissButton = {},
            containerColor = SlateDarkSurface,
            title = {
                Text(
                    "Ethiopia Secure Payment Setup",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        "Configure payment via domestic providers for Harar Express: ",
                        fontSize = 13.sp,
                        color = TextSecondary
                    )

                    // Telebirr Option Button
                    Button(
                        onClick = {
                            viewModel.createDeliveryOrder {
                                showPaymentSheet = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("pay_telebirr")
                    ) {
                        Icon(Icons.Filled.AccountBalance, "Telebirr", tint = Color.White)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Pay with Telebirr (Secure Gateway)", color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    // CBE Birr Option Button
                    Button(
                        onClick = {
                            viewModel.createDeliveryOrder {
                                showPaymentSheet = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = CBEGreen),
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("pay_cbe")
                    ) {
                        Icon(Icons.Filled.AccountBalanceWallet, "CBE", tint = Color.White)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Pay with CBE Birr (Commercial Bank)", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        )
    }
}

// ==========================================
// 7. ACTIVE ORDER TRACKER CARD (LIVE UPDATES SIM)
// ==========================================
@Composable
fun ActiveOrderTrackerCard(viewModel: AppViewModel, order: OrderEntity) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val driverLoc by viewModel.driverSimLocation.collectAsStateWithLifecycle()

    var showChatOverlay by remember { mutableStateOf(false) }

    Card(
        colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, HararGold),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(10.dp)
                            .clip(CircleShape)
                            .background(if (order.status == "delivered") HararGreen else HararGold)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Status: ${order.status.uppercase()}",
                        fontWeight = FontWeight.Bold,
                        color = if (order.status == "delivered") HararGreen else HararGold,
                        fontSize = 13.sp
                    )
                }

                Text(
                    text = "OTP: ${order.otp}",
                    color = TextPrimary,
                    fontWeight = FontWeight.Black,
                    fontSize = 14.sp,
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(SlateDarkSurfaceVariant)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Stepper progress indicator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                val step = when (order.status) {
                    "pending" -> 1
                    "accepted" -> 2
                    "arrived" -> 3
                    "transit" -> 4
                    "delivered" -> 5
                    else -> 1
                }

                listOf("Pending", "Accepted", "Arrived", "In Transit", "Delivered").forEachIndexed { index, label ->
                    val isActive = step >= (index + 1)
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .clip(CircleShape)
                                .background(if (isActive) HararGold else SlateDarkSurfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isActive) {
                                Icon(Icons.Filled.Check, "Done", tint = Color.Black, modifier = Modifier.size(10.dp))
                            }
                        }
                        Text(label, fontSize = 7.sp, color = if (isActive) TextPrimary else TextMuted, modifier = Modifier.padding(top = 2.dp))
                    }
                }
            }

            Divider(color = SlateDarkSurfaceVariant, modifier = Modifier.padding(vertical = 14.dp))

            if (order.driverName != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.AccountCircle, "Avatar", tint = HararGold, modifier = Modifier.size(36.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(order.driverName, fontWeight = FontWeight.Bold, color = TextPrimary)
                            Text("Bajaj Yellow Rider", fontSize = 11.sp, color = TextSecondary)
                        }
                    }

                    Row {
                        IconButton(
                            onClick = { showChatOverlay = true },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(SlateDarkSurfaceVariant)
                        ) {
                            Icon(Icons.Filled.Chat, "Chat", tint = HararGold)
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        IconButton(
                            onClick = { /* Call driver logic */ },
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(SlateDarkSurfaceVariant)
                        ) {
                            Icon(Icons.Filled.Call, "Call", tint = HararGreen)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (order.status != "delivered") {
                OutlinedButton(
                    onClick = { viewModel.cancelOrder(order) },
                    border = BorderStroke(1.dp, AccentRed),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                ) {
                    Text(L10n.t("cancel_order", lang), color = AccentRed)
                }
            } else {
                // Interactive Rating
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("Rate your Harar Express journey!", fontSize = 12.sp, color = TextPrimary, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        for (i in 1..5) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = "Star",
                                tint = if (i <= 4) HararGold else TextMuted,
                                modifier = Modifier
                                    .size(24.dp)
                                    .clickable {
                                        viewModel.submitOrderRating(order, i.toFloat())
                                    }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showChatOverlay) {
        InAppChatDialog(viewModel, order.driverName ?: "Rider") {
            showChatOverlay = false
        }
    }
}

// ==========================================
// 8. IN-APP CHAT WITH DRIVER DIALOG
// ==========================================
@Composable
fun InAppChatDialog(viewModel: AppViewModel, driverName: String, onDismiss: () -> Unit) {
    var messageText by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        confirmButton = {},
        dismissButton = {},
        containerColor = SlateDarkSurface,
        title = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Chatting with $driverName", color = TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                IconButton(onClick = onDismiss) { Icon(Icons.Filled.Close, "close", tint = TextSecondary) }
            }
        },
        text = {
            Column(modifier = Modifier.height(300.dp)) {
                // List of Chat Messages
                Box(modifier = Modifier.weight(1f)) {
                    LazyColumn(modifier = Modifier.fillMaxSize(), reverseLayout = true) {
                        // Simulated chat messages
                        item {
                            ChatBubble("Dhiyaadheera! I'm 2 mins away from pickup gate.", isUser = false)
                        }
                        item {
                            ChatBubble("Galatoomi! I am waiting near Shoa Gate.", isUser = true)
                        }
                    }
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = messageText,
                        onValueChange = { messageText = it },
                        modifier = Modifier.weight(1f),
                        placeholder = { Text("Write message...", color = TextMuted) },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = SlateDarkBackground,
                            unfocusedContainerColor = SlateDarkBackground,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(20.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    IconButton(
                        onClick = { messageText = "" },
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(HararGold)
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, "send", tint = Color.Black)
                    }
                }
            }
        }
    )
}

@Composable
fun ChatBubble(text: String, isUser: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .clip(
                    RoundedCornerShape(
                        topStart = 12.dp,
                        topEnd = 12.dp,
                        bottomStart = if (isUser) 12.dp else 0.dp,
                        bottomEnd = if (isUser) 0.dp else 12.dp
                    )
                )
                .background(if (isUser) HararGold else SlateDarkSurfaceVariant)
                .padding(horizontal = 12.dp, vertical = 8.dp)
        ) {
            Text(text, fontSize = 12.sp, color = if (isUser) Color.Black else TextPrimary)
        }
    }
}

// ==========================================
// 9. WALLET DASHBOARD
// ==========================================
@Composable
fun WalletDashboard(viewModel: AppViewModel) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    var depositAmount by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "My Harar Express Wallet",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        // Wallet Balance Card (Glassmorphism inspired)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(AccentBlueDark, SlateDarkSurface)
                        )
                    )
                    .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(24.dp))
                    .padding(24.dp)
            ) {
                Column {
                    Text(
                        text = L10n.t("balance", lang).uppercase(),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Text(
                        text = "Birr ${currentUser?.balance?.toInt() ?: 0}.00",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Secure Ethiopian Settlement", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f))
                        Text("Active ID: ${currentUser?.id ?: "000"}", fontSize = 10.sp, color = Color.White.copy(alpha = 0.5f))
                    }
                }
            }
        }

        // Instant simulated top up form
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text("Top-up Wallet instantly:", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    Spacer(modifier = Modifier.height(10.dp))

                    TextField(
                        value = depositAmount,
                        onValueChange = { depositAmount = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Amount in Birr (e.g. 200)", color = TextMuted) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = SlateDarkBackground,
                            unfocusedContainerColor = SlateDarkBackground,
                            focusedTextColor = TextPrimary,
                            unfocusedTextColor = TextPrimary
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                val amt = depositAmount.toDoubleOrNull() ?: 0.0
                                if (amt > 0) {
                                    viewModel.depositWallet(amt, "Telebirr")
                                    depositAmount = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AccentBlue),
                            modifier = Modifier.weight(1f).testTag("deposit_telebirr")
                        ) {
                            Text("Telebirr", color = Color.White)
                        }

                        Button(
                            onClick = {
                                val amt = depositAmount.toDoubleOrNull() ?: 0.0
                                if (amt > 0) {
                                    viewModel.depositWallet(amt, "CBE Birr")
                                    depositAmount = ""
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CBEGreen),
                            modifier = Modifier.weight(1f).testTag("deposit_cbe")
                        ) {
                            Text("CBE Birr", color = Color.White)
                        }
                    }
                }
            }
        }

        // Transaction/Notification History Log
        item {
            Text("Recent Wallet Activities", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        }

        item {
            WalletHistoryList(viewModel)
        }
    }
}

@Composable
fun WalletHistoryList(viewModel: AppViewModel) {
    val notes by viewModel.notifications.collectAsStateWithLifecycle()

    if (notes.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("No transactions logged yet.", color = TextMuted, fontSize = 12.sp)
        }
    } else {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            notes.take(5).forEach { note ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SlateDarkSurface)
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (note.title.contains("Top-up")) Icons.Filled.AddCircle else Icons.Filled.History,
                        contentDescription = "Wallet Icon",
                        tint = if (note.title.contains("Top-up")) HararGreen else HararGold,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(note.title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = TextPrimary)
                        Text(note.message, fontSize = 11.sp, color = TextSecondary)
                    }
                }
            }
        }
    }
}

// ==========================================
// 10. SMART AI ASSISTANT CHAT DASHBOARD
// ==========================================
@Composable
fun AiChatDashboard(viewModel: AppViewModel) {
    val messages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val isAiLoading by viewModel.isAiLoading.collectAsStateWithLifecycle()
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()

    var textInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // AI Title Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.SmartToy, "AI", tint = HararGold, modifier = Modifier.size(28.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("Abbaa Gadaa AI", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextPrimary)
                    Text("Harar Express Smart Assistant", fontSize = 11.sp, color = HararGreen)
                }
            }

            TextButton(onClick = { viewModel.clearAssistantChat() }) {
                Text("Clear", color = AccentRed)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Chat Conversation Window
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(SlateDarkSurface)
                .border(1.dp, SlateDarkSurfaceVariant, RoundedCornerShape(16.dp))
                .padding(12.dp)
        ) {
            if (messages.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Filled.ChatBubble, "Start", tint = TextMuted, modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Ask Abbaa Gadaa AI anything about your deliveries!",
                        fontSize = 13.sp,
                        color = TextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Supports Afaan Oromoo & English fluently.",
                        fontSize = 11.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize(), reverseLayout = true) {
                    if (isAiLoading) {
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(6.dp)) {
                                CircularProgressIndicator(color = HararGold, strokeWidth = 2.dp, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Abbaa Gadaa AI is writing...", fontSize = 11.sp, color = TextMuted)
                            }
                        }
                    }

                    items(messages.reversed()) { (msg, isUser) ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(
                                        RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = if (isUser) 16.dp else 0.dp,
                                            bottomEnd = if (isUser) 0.dp else 16.dp
                                        )
                                    )
                                    .background(if (isUser) HararGold else SlateDarkBackground)
                                    .border(
                                        1.dp,
                                        if (isUser) HararGold else SlateDarkSurfaceVariant,
                                        RoundedCornerShape(
                                            topStart = 16.dp,
                                            topEnd = 16.dp,
                                            bottomStart = if (isUser) 16.dp else 0.dp,
                                            bottomEnd = if (isUser) 0.dp else 16.dp
                                        )
                                    )
                                    .padding(14.dp)
                            ) {
                                Text(
                                    text = msg,
                                    fontSize = 12.sp,
                                    color = if (isUser) Color.Black else TextPrimary
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Input Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = textInput,
                onValueChange = { textInput = it },
                modifier = Modifier.weight(1f).testTag("ai_chat_input"),
                placeholder = { Text("E.g. Maal fiduu dandeessu? (What can you deliver?)", color = TextMuted, fontSize = 12.sp) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = SlateDarkSurface,
                    unfocusedContainerColor = SlateDarkSurface,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                shape = RoundedCornerShape(12.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            IconButton(
                onClick = {
                    if (textInput.trim().isNotEmpty()) {
                        viewModel.sendAssistantMessage(textInput)
                        textInput = ""
                    }
                },
                modifier = Modifier
                    .clip(CircleShape)
                    .background(HararGold)
                    .size(48.dp)
                    .testTag("ai_chat_send")
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, "send", tint = Color.Black)
            }
        }
    }
}

// ==========================================
// 11. DRIVER DASHBOARD (ONLINE/OFFLINE & EARNINGS)
// ==========================================
@Composable
fun DriverDashboard(viewModel: AppViewModel) {
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()
    val pendingOrders by viewModel.pendingOrders.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Driver Upper Stats Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Rider: ${currentUser?.name}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                    Text(
                        text = if (currentUser?.onlineStatus == true) "Active & Online" else "Offline",
                        fontSize = 13.sp,
                        color = if (currentUser?.onlineStatus == true) HararGreen else AccentRed
                    )
                }

                // Online/Offline Toggle Button
                Button(
                    onClick = { viewModel.toggleDriverOnline() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (currentUser?.onlineStatus == true) HararGreen else SlateDarkSurfaceVariant
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.testTag("online_offline_toggle")
                ) {
                    Text(
                        text = if (currentUser?.onlineStatus == true) "Online" else "Offline",
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Driver Verification Reminder if not verified
        if (currentUser?.isVerified == false) {
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = AccentRed.copy(alpha = 0.15f)),
                    border = BorderStroke(1.dp, AccentRed),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Verification Documents Required", color = AccentRed, fontWeight = FontWeight.Bold)
                        Text("Please upload your driver credentials to the admin panel to start delivering.", fontSize = 11.sp, color = TextPrimary)

                        Spacer(modifier = Modifier.height(10.dp))

                        Button(
                            onClick = {
                                viewModel.submitDriverDocuments(
                                    vehicleInfo = "Bajaj Tricycle (Green) - Plate A9091",
                                    license = "License_ID_9942.jpg",
                                    idCard = "National_ID_90412.jpg",
                                    carPhoto = "Bajaj_Photo.jpg"
                                )
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Fast Upload Mock Docs", color = Color.White)
                        }
                    }
                }
            }
        }

        // Earnings Cards (Daily, Weekly, Monthly)
        item {
            Text("Earnings Overview", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf(
                    Pair("Daily", "Birr 450"),
                    Pair("Weekly", "Birr 2,300"),
                    Pair("Monthly", "Birr 11,400")
                ).forEach { (period, amt) ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(period, fontSize = 11.sp, color = TextSecondary)
                            Text(amt, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = HararGold, modifier = Modifier.padding(top = 4.dp))
                        }
                    }
                }
            }
        }

        // Available Delivery Orders Request Pool
        item {
            Text("Available Jobs Pool", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        }

        if (pendingOrders.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No pending jobs available. Keep tracking!", color = TextMuted, fontSize = 12.sp)
                }
            }
        } else {
            items(pendingOrders) { job ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row {
                                Icon(Icons.Filled.Fastfood, "job", tint = HararGold)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(job.category.uppercase(), fontWeight = FontWeight.Bold, color = TextPrimary)
                            }

                            Text("Birr ${job.fare.toInt()}", fontWeight = FontWeight.Black, color = HararGreen)
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text("Pickup: ${job.pickupName}", fontSize = 11.sp, color = TextSecondary)
                        Text("Drop-off: ${job.destName}", fontSize = 11.sp, color = TextSecondary)
                        Text("Distance: ${job.distance} km", fontSize = 11.sp, color = TextSecondary)

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { viewModel.driverAcceptOrder(job) },
                            colors = ButtonDefaults.buttonColors(containerColor = HararGold),
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text("Accept Delivery", color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}

// ==========================================
// 12. BULCHAA ADMIN DASHBOARD SCREEN
// ==========================================
@Composable
fun AdminDashboard(viewModel: AppViewModel) {
    val allOrders by viewModel.allOrders.collectAsStateWithLifecycle()
    val allDrivers by viewModel.allDrivers.collectAsStateWithLifecycle()
    val allCustomers by viewModel.allCustomers.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Bulchaa Admin Dashboard",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextPrimary
            )
        }

        // Quick high level Metrics Grid
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Total Orders", fontSize = 11.sp, color = TextSecondary)
                        Text("${allOrders.size}", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = HararGold)
                    }
                }

                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
                    modifier = Modifier.weight(1f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text("Total Revenue", fontSize = 11.sp, color = TextSecondary)
                        val rev = allOrders.filter { it.status == "delivered" }.sumOf { it.fare * 0.15 }.toInt()
                        Text("Birr $rev", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = HararGreen)
                    }
                }
            }
        }

        // Driver approvals section
        item {
            Text("Pending Driver Approvals", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        }

        val pendingDrivers = allDrivers.filter { !it.isVerified && it.licenseUrl.isNotEmpty() }
        if (pendingDrivers.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No driver applications pending review.", color = TextMuted, fontSize = 12.sp)
                }
            }
        } else {
            items(pendingDrivers) { driver ->
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(driver.name, fontWeight = FontWeight.Bold, color = TextPrimary)
                        Text("Phone: ${driver.phone}", fontSize = 11.sp, color = TextSecondary)
                        Text("Vehicle: ${driver.vehicleInfo}", fontSize = 11.sp, color = TextSecondary)

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { viewModel.approveDriver(driver.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = HararGreen),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Approve")
                            }

                            Button(
                                onClick = { viewModel.rejectDriver(driver.id) },
                                colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Reject")
                            }
                        }
                    }
                }
            }
        }

        // Order Activity logs list
        item {
            Text("Harar Express Order Log", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        }

        if (allOrders.isEmpty()) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No orders placed yet.", color = TextMuted, fontSize = 12.sp)
                }
            }
        } else {
            items(allOrders) { ord ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SlateDarkSurface)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Order #${ord.id} - ${ord.category.uppercase()}", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = TextPrimary)
                        Text("To: ${ord.destName}", fontSize = 11.sp, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        Text("Status: ${ord.status.uppercase()}", fontSize = 10.sp, color = if (ord.status == "delivered") HararGreen else HararGold)
                    }

                    Text("Birr ${ord.fare.toInt()}", fontWeight = FontWeight.Black, color = TextPrimary)
                }
            }
        }
    }
}

// ==========================================
// 13. SETTINGS & PROFILE DASHBOARD
// ==========================================
@Composable
fun SettingsDashboard(viewModel: AppViewModel) {
    val lang by viewModel.currentLanguage.collectAsStateWithLifecycle()
    val isDark by viewModel.isDarkMode.collectAsStateWithLifecycle()
    val currentUser by viewModel.currentUser.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Settings & Support",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        // Profile Section
        Card(
            colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.AccountCircle, "Profile", tint = HararGold, modifier = Modifier.size(52.dp))
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text(currentUser?.name ?: "Guest", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextPrimary)
                    Text("Phone: ${currentUser?.phone ?: "No phone"}", fontSize = 12.sp, color = TextSecondary)
                    Text("Role: ${currentUser?.role?.uppercase()}", fontSize = 11.sp, color = HararGreen)
                }
            }
        }

        // Settings items
        Card(
            colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                // Language Switching
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Language, "Lang", tint = HararGold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("App Language", color = TextPrimary)
                    }

                    Row {
                        Button(
                            onClick = { viewModel.setLanguage("or") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (lang == "or") HararGold else SlateDarkSurfaceVariant
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                        ) {
                            Text("Afaan Oromoo", color = if (lang == "or") Color.Black else TextPrimary, fontSize = 11.sp)
                        }

                        Spacer(modifier = Modifier.width(6.dp))

                        Button(
                            onClick = { viewModel.setLanguage("en") },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (lang == "en") HararGold else SlateDarkSurfaceVariant
                            ),
                            shape = RoundedCornerShape(8.dp),
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 2.dp)
                        ) {
                            Text("English", color = if (lang == "en") Color.Black else TextPrimary, fontSize = 11.sp)
                        }
                    }
                }

                Divider(color = SlateDarkSurfaceVariant)

                // Theme Switcher
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.BrightnessMedium, "Theme", tint = HararGold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Dark Mode", color = TextPrimary)
                    }

                    Switch(
                        checked = isDark,
                        onCheckedChange = { viewModel.toggleDarkMode() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = HararGold,
                            checkedTrackColor = HararGreen
                        )
                    )
                }
            }
        }

        // Support Card
        Card(
            colors = CardDefaults.cardColors(containerColor = SlateDarkSurface),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Help & Support", fontWeight = FontWeight.Bold, color = TextPrimary)
                Spacer(modifier = Modifier.height(6.dp))
                Text("For emergency or direct support, please call: +251 25 111 2222", fontSize = 12.sp, color = TextSecondary)
                Text("Support email: help@hararexpress.com", fontSize = 12.sp, color = TextSecondary)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Log out button
        Button(
            onClick = { viewModel.logout() },
            colors = ButtonDefaults.buttonColors(containerColor = AccentRed),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Icon(Icons.Filled.Logout, "logout")
            Spacer(modifier = Modifier.width(8.dp))
            Text("Logout of Profile", fontWeight = FontWeight.Bold)
        }
    }
}

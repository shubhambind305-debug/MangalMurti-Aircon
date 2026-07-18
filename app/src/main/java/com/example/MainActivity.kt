package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.ui.screens.*
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.PureWhite
import com.example.ui.theme.RadiantRed
import com.example.ui.viewmodel.BookingViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                MainAppContainer()
            }
        }
    }
}

sealed class NavigationItem(val route: String, val label: String, val activeIcon: androidx.compose.ui.graphics.vector.ImageVector, val inactiveIcon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : NavigationItem("home", "Home", Icons.Default.Home, Icons.Outlined.Home)
    object Services : NavigationItem("services", "Services", Icons.Default.AcUnit, Icons.Outlined.AcUnit)
    object Book : NavigationItem("book_service?service={service}", "Book", Icons.Default.Build, Icons.Outlined.Build)
    object Contact : NavigationItem("contact", "Contact", Icons.Default.Phone, Icons.Outlined.Phone)
    object Admin : NavigationItem("admin_login", "Admin", Icons.Default.AdminPanelSettings, Icons.Outlined.AdminPanelSettings)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppContainer() {
    val navController = rememberNavController()
    val viewModel: BookingViewModel = viewModel()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route ?: "home"
    val isAdminLoggedIn by viewModel.isAdminLoggedIn.collectAsState()

    // Determine current bottom navigation selection
    val selectedNavItem = when {
        currentRoute.startsWith("home") -> NavigationItem.Home
        currentRoute.startsWith("services") -> NavigationItem.Services
        currentRoute.startsWith("book_service") -> NavigationItem.Book
        currentRoute.startsWith("contact") -> NavigationItem.Contact
        currentRoute.startsWith("admin_login") || currentRoute.startsWith("admin_dashboard") -> NavigationItem.Admin
        else -> NavigationItem.Home
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.AcUnit,
                            contentDescription = null,
                            tint = ElectricBlue,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "MANGALMURTI AIRCON",
                            fontWeight = FontWeight.Black,
                            fontSize = 16.sp,
                            color = PureWhite
                        )
                    }
                },
                actions = {
                    // Quick dial button
                    IconButton(onClick = { viewModel.callCustomer(navController.context, "+919137145136") }) {
                        Icon(Icons.Default.Phone, contentDescription = "Call Support", tint = ElectricBlue)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF101014),
                    titleContentColor = PureWhite
                )
            )
        },
        bottomBar = {
            // Sleek responsive bottom bar respecting navigation bars WindowInsets
            NavigationBar(
                containerColor = Color(0xFF101014),
                tonalElevation = 8.dp,
                modifier = Modifier
                    .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    .windowInsetsPadding(WindowInsets.navigationBars)
                    .testTag("app_bottom_nav_bar")
            ) {
                val items = listOf(
                    NavigationItem.Home,
                    NavigationItem.Services,
                    NavigationItem.Book,
                    NavigationItem.Contact,
                    NavigationItem.Admin
                )

                items.forEach { item ->
                    val isSelected = selectedNavItem == item
                    val isBookItem = item == NavigationItem.Book

                    NavigationBarItem(
                        selected = isSelected,
                        onClick = {
                            val routeToNav = if (item == NavigationItem.Book) {
                                "book_service?service=AC Repair"
                            } else if (item == NavigationItem.Admin && isAdminLoggedIn) {
                                "admin_dashboard"
                            } else {
                                item.route
                            }

                            navController.navigate(routeToNav) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (isSelected) item.activeIcon else item.inactiveIcon,
                                contentDescription = item.label,
                                tint = if (isBookItem) RadiantRed else if (isSelected) ElectricBlue else Color.White.copy(alpha = 0.6f),
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) ElectricBlue else Color.White.copy(alpha = 0.6f)
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = if (isBookItem) RadiantRed.copy(alpha = 0.15f) else ElectricBlue.copy(alpha = 0.15f)
                        ),
                        modifier = Modifier.testTag("nav_item_${item.label.lowercase()}")
                    )
                }
            }
        },
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = "home"
            ) {
                // 1. HOME
                composable("home") {
                    HomeScreen(
                        viewModel = viewModel,
                        onNavigateToBook = { navController.navigate("book_service?service=AC Repair") },
                        onNavigateToServices = { navController.navigate("services") }
                    )
                }

                // 2. SERVICES
                composable("services") {
                    ServicesScreen(
                        onBookService = { serviceName ->
                            navController.navigate("book_service?service=$serviceName")
                        }
                    )
                }

                // 3. BOOK SERVICE
                composable(
                    route = "book_service?service={service}",
                    arguments = listOf(navArgument("service") { 
                        type = NavType.StringType
                        defaultValue = "AC Repair"
                    })
                ) { backStackEntry ->
                    val serviceParam = backStackEntry.arguments?.getString("service") ?: "AC Repair"
                    BookServiceScreen(
                        viewModel = viewModel,
                        initialService = serviceParam,
                        onBookingSuccess = {
                            navController.navigate("home") {
                                popUpTo("home") { inclusive = false }
                            }
                        }
                    )
                }

                // 4. CONTACT
                composable("contact") {
                    ContactScreen(viewModel = viewModel)
                }

                // 5. ADMIN LOGIN
                composable("admin_login") {
                    if (isAdminLoggedIn) {
                        LaunchedEffect(Unit) {
                            navController.navigate("admin_dashboard") {
                                popUpTo("admin_login") { inclusive = true }
                            }
                        }
                    } else {
                        AdminLoginScreen(
                            viewModel = viewModel,
                            onLoginSuccess = {
                                navController.navigate("admin_dashboard") {
                                    popUpTo("admin_login") { inclusive = true }
                                }
                            }
                        )
                    }
                }

                // 6. ADMIN DASHBOARD
                composable("admin_dashboard") {
                    if (!isAdminLoggedIn) {
                        LaunchedEffect(Unit) {
                            navController.navigate("admin_login") {
                                popUpTo("admin_dashboard") { inclusive = true }
                            }
                        }
                    } else {
                        AdminDashboardScreen(
                            viewModel = viewModel,
                            onLogout = {
                                navController.navigate("admin_login") {
                                    popUpTo("admin_dashboard") { inclusive = true }
                                }
                            }
                        )
                    }
                }

                // 7. LEGAL & SECONDARY SCREENS
                composable("faq") {
                    FAQScreen()
                }
                composable("privacy_policy") {
                    PrivacyPolicyScreen()
                }
                composable("terms_conditions") {
                    TermsAndConditionsScreen()
                }
                composable("about") {
                    AboutUsScreen()
                }
                composable("gallery") {
                    GalleryScreen()
                }
                composable("reviews") {
                    ReviewsScreen()
                }
            }

            // Beautiful sticky quick links float button for secondary pages in mobile interface
            Column(
                modifier = Modifier
                    .align(androidx.compose.ui.Alignment.BottomEnd)
                    .padding(end = 12.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                var menuExpanded by remember { mutableStateOf(false) }

                if (menuExpanded) {
                    FloatingActionButton(
                        onClick = { navController.navigate("about"); menuExpanded = false },
                        containerColor = Color(0xFF1C1C24),
                        contentColor = ElectricBlue,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(Icons.Default.Info, contentDescription = "About", modifier = Modifier.size(18.dp))
                    }
                    FloatingActionButton(
                        onClick = { navController.navigate("gallery"); menuExpanded = false },
                        containerColor = Color(0xFF1C1C24),
                        contentColor = ElectricBlue,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(Icons.Default.PhotoLibrary, contentDescription = "Gallery", modifier = Modifier.size(18.dp))
                    }
                    FloatingActionButton(
                        onClick = { navController.navigate("reviews"); menuExpanded = false },
                        containerColor = Color(0xFF1C1C24),
                        contentColor = ElectricBlue,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(Icons.Default.Grade, contentDescription = "Reviews", modifier = Modifier.size(18.dp))
                    }
                    FloatingActionButton(
                        onClick = { navController.navigate("faq"); menuExpanded = false },
                        containerColor = Color(0xFF1C1C24),
                        contentColor = ElectricBlue,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(Icons.Default.QuestionAnswer, contentDescription = "FAQ", modifier = Modifier.size(18.dp))
                    }
                }

                FloatingActionButton(
                    onClick = { menuExpanded = !menuExpanded },
                    containerColor = ElectricBlue,
                    contentColor = Color.Black,
                    modifier = Modifier.size(48.dp).testTag("quick_links_fab")
                ) {
                    Icon(
                        imageVector = if (menuExpanded) Icons.Default.Close else Icons.Default.MenuOpen,
                        contentDescription = "Quick Links Menu"
                    )
                }
            }
        }
    }
}

package app.bcgap.store.ui.composable.approot

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import app.bcgap.store.R
import app.bcgap.store.ui.composable.navigation.BCGapNavHost
import app.bcgap.store.ui.composable.navigation.BCGapNavRoute
import app.bcgap.store.ui.state.DataUiState
import app.bcgap.store.ui.viewmodel.AppViewModel
import org.koin.androidx.compose.koinViewModel
import kotlin.reflect.KClass

private val navigationItems: List<BottomNavItem> = listOf(
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_home_title,
        iconRes = R.drawable.home_svgrepo_com,
        route = BCGapNavRoute.Home
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_shop_title,
        iconRes = R.drawable.shop_svgrepo_com,
        route = BCGapNavRoute.Shop
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_cart_title,
        iconRes = R.drawable.shopping_bag_svgrepo_com,
        route = BCGapNavRoute.Cart
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_orders_title,
        iconRes = R.drawable.box_svgrepo_com,
        route = BCGapNavRoute.Orders
    ),
    BottomNavItem(
        titleRes = R.string.bottom_bar_nav_item_settings_title,
        iconRes = R.drawable.settings_svgrepo_com,
        route = BCGapNavRoute.Settings
    ),
)

private val topBarHiddenScreens: List<KClass<out BCGapNavRoute>> = listOf(
    BCGapNavRoute.Splash::class,
    BCGapNavRoute.Onboarding::class,
    BCGapNavRoute.BCGapPrep::class,
    BCGapNavRoute.BCGapDetails::class,
)

private val bottomBarHiddenScreens: List<KClass<out BCGapNavRoute>> = listOf(
    BCGapNavRoute.Splash::class,
    BCGapNavRoute.Onboarding::class,
    BCGapNavRoute.ProductDetails::class,
    BCGapNavRoute.Checkout::class,
    BCGapNavRoute.ArticleDetails::class,
    BCGapNavRoute.BCGapPrep::class,
    BCGapNavRoute.BCGapDetails::class,
)

@Composable
fun BCGapApp(
    viewModel: AppViewModel = koinViewModel()
) {
    val cartPopulatedState by viewModel.cartPopulatedState.collectAsState()
    val itemsInCartState by viewModel.itemsInCartState.collectAsState()

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    var shouldShowClearCartDialog by remember { mutableStateOf(false) }

    val shouldShowBottomBar = !currentDestination.matchesAnyRoute(bottomBarHiddenScreens)
    val shouldShowTopBar = !currentDestination.matchesAnyRoute(topBarHiddenScreens)

    val onNavigateToRoute = { item: BottomNavItem ->
        navController.navigate(item.route) {
            popUpTo(BCGapNavRoute.Home) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    AppContent(
        navController = navController,
        currentDestination = currentDestination,
        itemsInCart = itemsInCartState,
        isCartNotEmpty = cartPopulatedState is DataUiState.Populated,
        shouldShowTopBar = shouldShowTopBar,
        shouldShowBottomBar = shouldShowBottomBar,
        onClearCartIconClick = { shouldShowClearCartDialog = true },
        onNavigateToRoute = onNavigateToRoute,
        onNavigateBack = { navController.popBackStack() }
    )

    if (shouldShowClearCartDialog) {
        ClearCartDialog(
            onDismiss = { shouldShowClearCartDialog = false },
            onConfirm = {
                viewModel.clearCart()
                shouldShowClearCartDialog = false
            }
        )
    }
}

@Composable
private fun AppContent(
    navController: NavHostController,
    currentDestination: NavDestination?,
    itemsInCart: Int,
    isCartNotEmpty: Boolean,
    shouldShowTopBar: Boolean,
    shouldShowBottomBar: Boolean,
    onClearCartIconClick: () -> Unit,
    onNavigateToRoute: (BottomNavItem) -> Unit,
    onNavigateBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            if (shouldShowTopBar) {
                Column {
                    BCGapTopBar(
                        currentDestination = currentDestination,
                        isCartNotEmpty = isCartNotEmpty,
                        onClearCartIconClick = onClearCartIconClick,
                        onNavigateBack = onNavigateBack,
                    )
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 1.2.dp
                    )
                }
            }
        },

        bottomBar = {
            if (shouldShowBottomBar) {
                Column {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outline,
                        thickness = 1.2.dp
                    )

                    BCGapBottomBar(
                        itemsInCart = itemsInCart,
                        currentDestination = currentDestination,
                        navigationItems = navigationItems,
                        onNavigateToRoute = onNavigateToRoute,
                    )
                }
            }
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { paddingValues ->
        BCGapNavHost(
            navController = navController,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
        )
    }
}

fun NavDestination?.matchesAnyRoute(routes: List<KClass<out BCGapNavRoute>>): Boolean {
    return this?.let { destination ->
        routes.any { route -> destination.hasRoute(route) }
    } == true
}
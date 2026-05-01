package app.bcgap.store.ui.composable.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import app.bcgap.store.ui.composable.screen.articledetails.ArticleDetailsScreen
import app.bcgap.store.ui.composable.screen.bcgap_details.BCGapDetailsScreen
import app.bcgap.store.ui.composable.screen.bcgap_prep.BCGapPrepScreen
import app.bcgap.store.ui.composable.screen.cart.CartScreen
import app.bcgap.store.ui.composable.screen.checkout.CheckoutScreen
import app.bcgap.store.ui.composable.screen.home.HomeScreen
import app.bcgap.store.ui.composable.screen.onboarding.OnboardingScreen
import app.bcgap.store.ui.composable.screen.orders.OrdersScreen
import app.bcgap.store.ui.composable.screen.productdetails.ProductDetailsScreen
import app.bcgap.store.ui.composable.screen.products.ProductsScreen
import app.bcgap.store.ui.composable.screen.settings.SettingsScreen
import app.bcgap.store.ui.composable.screen.splash.SplashScreen

@Composable
fun BCGapNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = BCGapNavRoute.BCGapPrep,
        modifier = modifier,
    ) {
        composable<BCGapNavRoute.BCGapPrep> {
            BCGapPrepScreen(
                modifier = Modifier.fillMaxSize(),
                onNavigateToWebview = { url: String ->
                    navController.navigate(BCGapNavRoute.BCGapDetails(url)) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onFallbackNavigation = {
                    navController.navigate(BCGapNavRoute.Splash) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<BCGapNavRoute.BCGapDetails> { backStackEntry ->
            val bCGapDetails: BCGapNavRoute.BCGapDetails = backStackEntry.toRoute()
            BCGapDetailsScreen(
                modifier = Modifier,
                url = bCGapDetails.url
            )
        }

        composable<BCGapNavRoute.Splash> {
            SplashScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(route = BCGapNavRoute.Home) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
                onNavigateToOnboarding = {
                    navController.navigate(route = BCGapNavRoute.Onboarding) {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<BCGapNavRoute.Onboarding> {
            OnboardingScreen(
                onNavigateToHomeScreen = {
                    navController.navigate(BCGapNavRoute.Home) {
                        popUpTo(BCGapNavRoute.Onboarding) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable<BCGapNavRoute.Home> {
            HomeScreen(
                onNavigateToProducts = {
                    navController.navigate(BCGapNavRoute.Shop)
                },
                onNavigateToArticleDetails = { id ->
                    navController.navigate(BCGapNavRoute.ArticleDetails(id = id))
                }
            )
        }

        composable<BCGapNavRoute.ArticleDetails> { backStackEntry ->
            val articleDetails: BCGapNavRoute.ArticleDetails = backStackEntry.toRoute()
            ArticleDetailsScreen(
                articleId = articleDetails.id
            )
        }

        composable<BCGapNavRoute.Shop> {
            ProductsScreen(
                onNavigateToProductDetails = { id: Int ->
                    navController.navigate(
                        route = BCGapNavRoute.ProductDetails(id = id)
                    )
                }
            )
        }

        composable<BCGapNavRoute.ProductDetails> { backStackEntry ->
            val productDetails: BCGapNavRoute.ProductDetails = backStackEntry.toRoute()
            ProductDetailsScreen(
                productId = productDetails.id,
            )
        }

        composable<BCGapNavRoute.Cart> {
            CartScreen(
                onNavigateToCheckoutScreen = {
                    navController.navigate(BCGapNavRoute.Checkout)
                }
            )
        }

        composable<BCGapNavRoute.Checkout> {
            CheckoutScreen(
                onNavigateToOrdersScreen = {
                    navController.navigate(BCGapNavRoute.Orders) {
                        popUpTo(BCGapNavRoute.Home) { inclusive = false }
                    }
                }
            )
        }

        composable<BCGapNavRoute.Orders> {
            OrdersScreen()
        }

        composable<BCGapNavRoute.Settings> {
            SettingsScreen()
        }
    }
}
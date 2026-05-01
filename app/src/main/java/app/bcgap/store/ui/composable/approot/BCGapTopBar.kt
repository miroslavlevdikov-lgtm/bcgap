package app.bcgap.store.ui.composable.approot

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import app.bcgap.store.R
import app.bcgap.store.ui.composable.navigation.BCGapNavRoute
import kotlin.reflect.KClass

private val canNavigateBackRoutes: List<KClass<out BCGapNavRoute>> = listOf(
    BCGapNavRoute.ProductDetails::class,
    BCGapNavRoute.Checkout::class,
    BCGapNavRoute.ArticleDetails::class,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BCGapTopBar(
    currentDestination: NavDestination?,
    isCartNotEmpty: Boolean,
    onClearCartIconClick: () -> Unit,
    onNavigateBack: () -> Unit,
) {
    val isCartScreen = currentDestination?.hasRoute(route = BCGapNavRoute.Cart::class) == true
    val canNavigateBack = currentDestination.matchesAnyRoute(canNavigateBackRoutes)

    TopAppBar(
        title = {
            Text(
                text = getTitle(currentDestination)?.let { stringResource(it) }.orEmpty()
            )
        },

        actions = {
            if (isCartScreen) {
                IconButton(
                    onClick = { onClearCartIconClick() },
                    enabled = isCartNotEmpty,
                ) {
                    Icon(
                        painter = painterResource(R.drawable.trash_svgrepo_com),
                        contentDescription = "Clear Cart",
                        modifier = Modifier.size(24.dp),
                        tint = if (isCartNotEmpty) {
                            MaterialTheme.colorScheme.onPrimary
                        } else
                            MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.5f)
                    )
                }
            }
        },

        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Localized description",
                        tint = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }
        },

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
        ),
    )
}

private fun getTitle(currentDestination: NavDestination?): Int? {
    return when {
        currentDestination == null -> null

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.Home::class) } -> {
            R.string.top_bar_home_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.ArticleDetails::class) } -> {
            R.string.top_bar_article_details_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.Shop::class) } -> {
            R.string.top_bar_shop_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.ProductDetails::class) } -> {
            R.string.top_bar_product_details_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.Cart::class) } -> {
            R.string.top_bar_cart_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.Checkout::class) } -> {
            R.string.top_bar_checkout_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.Orders::class) } -> {
            R.string.top_bar_orders_title
        }

        currentDestination.hierarchy.any { it.hasRoute(BCGapNavRoute.Settings::class) } -> {
            R.string.top_bar_settings_title
        }

        else -> null
    }
}
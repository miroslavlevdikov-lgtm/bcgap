package app.bcgap.store.ui.composable.navigation

import kotlinx.serialization.Serializable

sealed class BCGapNavRoute {
    @Serializable
    object BCGapPrep : BCGapNavRoute()

    @Serializable
    data class BCGapDetails (val url: String) : BCGapNavRoute()

    @Serializable
    object Splash : BCGapNavRoute()

    @Serializable
    object Onboarding : BCGapNavRoute()

    @Serializable
    object Home : BCGapNavRoute()

    @Serializable
    object Shop : BCGapNavRoute()

    @Serializable
    data class ArticleDetails(val id: Int) : BCGapNavRoute()

    @Serializable
    object Cart : BCGapNavRoute()

    @Serializable
    object Checkout : BCGapNavRoute()

    @Serializable
    object Orders : BCGapNavRoute()

    @Serializable
    object Settings : BCGapNavRoute()

    @Serializable
    data class ProductDetails(val id: Int) : BCGapNavRoute()
}
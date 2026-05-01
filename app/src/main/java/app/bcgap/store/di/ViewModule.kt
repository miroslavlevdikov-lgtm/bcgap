package app.bcgap.store.di

import app.bcgap.store.ui.viewmodel.AppViewModel
import app.bcgap.store.ui.viewmodel.CartViewModel
import app.bcgap.store.ui.viewmodel.CheckoutViewModel
import app.bcgap.store.ui.viewmodel.OnboardingViewModel
import app.bcgap.store.ui.viewmodel.OrderViewModel
import app.bcgap.store.ui.viewmodel.ProductDetailsViewModel
import app.bcgap.store.ui.viewmodel.ProductViewModel
import app.bcgap.store.ui.viewmodel.SplashViewModel
import app.bcgap.store.ui.viewmodel.HomeViewModel
import app.bcgap.store.ui.viewmodel.ArticleDetailsViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    viewModel {
        HomeViewModel(
            articleRepository = get()
        )
    }

    viewModel {
        ArticleDetailsViewModel(
            articleRepository = get()
        )
    }

    viewModel {
        AppViewModel(
            cartRepository = get()
        )
    }

    viewModel {
        SplashViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        OnboardingViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        ProductViewModel(
            productRepository = get(),
        )
    }

    viewModel {
        ProductDetailsViewModel(
            productRepository = get(),
            cartRepository = get(),
        )
    }

    viewModel {
        CheckoutViewModel(
            cartRepository = get(),
            productRepository = get(),
            orderRepository = get(),
        )
    }

    viewModel {
        CartViewModel(
            cartRepository = get(),
            productRepository = get(),
        )
    }

    viewModel {
        OrderViewModel(
            orderRepository = get(),
        )
    }
}
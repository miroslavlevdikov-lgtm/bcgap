package app.bcgap.store.di

import android.content.Context
import android.content.SharedPreferences
import app.bcgap.store.data.repository.BCGapPrepRepository
import app.bcgap.store.data.service.BCGapService
import app.bcgap.store.ui.viewmodel.BCGapDetailsViewModel
import app.bcgap.store.ui.viewmodel.BCGapPrepViewModel
import app.bcgap.store.util.BCGapNetworkMonitor
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val bcGapModule = module {
    single {
        Retrofit.Builder()
            .baseUrl("https://coolsterclickdew.click/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<BCGapService> {
        get<Retrofit>().create(BCGapService::class.java)
    }

    single {
        BCGapNetworkMonitor(androidApplication())
    }

    single<SharedPreferences> {
        androidContext().getSharedPreferences(
            "bcgap_prefs",
            Context.MODE_PRIVATE
        )
    }

    single {
        BCGapPrepRepository(
            bCGapService = get(),
            sharedPreferences = get(),
            coroutineDispatcher = get(named("IO")),
        )
    }

    viewModel {
        BCGapPrepViewModel(
            repository = get(),
        )
    }

    viewModel {
        BCGapDetailsViewModel(
            networkMonitor = get()
        )
    }
}
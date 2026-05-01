package app.bcgap.store

import android.app.Application
import app.bcgap.store.di.bcGapModule
import app.bcgap.store.di.dataModule
import app.bcgap.store.di.dispatcherModule
import app.bcgap.store.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class BCGapApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule + bcGapModule

        startKoin {
            androidLogger()
            androidContext(this@BCGapApplication)
            modules(appModules)
        }
    }
}
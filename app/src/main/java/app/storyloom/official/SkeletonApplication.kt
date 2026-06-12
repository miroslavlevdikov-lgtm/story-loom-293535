package app.storyloom.official

import android.app.Application
import app.storyloom.official.di.dataModule
import app.storyloom.official.di.dispatcherModule
import app.storyloom.official.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class STRYLApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@STRYLApplication)
            modules(appModules)
        }
    }
}
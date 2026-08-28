package satinova.cosmetics.satinovaglowcart

import android.app.Application
import satinova.cosmetics.satinovaglowcart.di.dataModule
import satinova.cosmetics.satinovaglowcart.di.dispatcherModule
import satinova.cosmetics.satinovaglowcart.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class YMIEKApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@YMIEKApplication)
            modules(appModules)
        }
    }
}

package hu.bme.aut.android.favouritebooksapp

import android.app.Application
import hu.bme.aut.android.favouritebooksapp.data.di.dataModule
import hu.bme.aut.android.favouritebooksapp.data.di.networkModule
import hu.bme.aut.android.favouritebooksapp.feature.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class FavouriteBooksApplication: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@FavouriteBooksApplication)
            modules(
                networkModule,
                dataModule,
                viewModelModule
            )
        }
    }
}
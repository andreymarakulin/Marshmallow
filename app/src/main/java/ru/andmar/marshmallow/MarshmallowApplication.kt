package ru.andmar.marshmallow

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin
import ru.andmar.marshmallow.di.repositoryModule
import ru.andmar.marshmallow.di.useCaseModule
import ru.andmar.marshmallow.di.viewModelModule

class MarshmallowApplication: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MarshmallowApplication)
            modules(viewModelModule, useCaseModule, repositoryModule)
        }
    }
}
package academy.droid.jrnl.common.di

import academy.droid.jrnl.common.database.Factory
import academy.droid.jrnl.common.preferences.PreferencesRepository
import academy.droid.jrnl.common.preferences.PreferencesRepositoryImpl
import academy.droid.jrnl.common.preferences.provideSettings
import com.russhwolf.settings.Settings
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

actual fun platformModule() = module {
    singleOf(::Factory) bind Factory::class
    single<Factory> { Factory(get()) }
    single<Settings> {
        provideSettings()
    }

    single<PreferencesRepository> { PreferencesRepositoryImpl(get()) }
}
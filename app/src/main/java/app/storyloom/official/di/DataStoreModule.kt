package app.storyloom.official.di

import app.storyloom.official.data.datastore.STRYLOnboardingPrefs
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { STRYLOnboardingPrefs(androidContext()) }
}
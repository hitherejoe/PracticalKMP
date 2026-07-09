package academy.droid.jrnl.composer.di

import academy.droid.jrnl.common.compose.ComposerViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val composeModule = module {
    viewModel { ComposerViewModel(get(), get(), get(), get()) }
}
package academy.droid.jrnl.common.di

import academy.droid.jrnl.common.authentication.AuthenticationViewModel
import academy.droid.jrnl.common.compose.ComposerViewModel
import academy.droid.jrnl.common.feed.FeedViewModel
import academy.droid.jrnl.common.settings.SettingsViewModel
import academy.droid.jrnl.common.navigation.NavigationViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

@Suppress("unused")
class KoinIOS : KoinComponent {
    val navigationViewModel: NavigationViewModel by inject()
    fun authenticationViewModel() = getKoin().get<AuthenticationViewModel>()
    fun composerViewModel() = getKoin().get<ComposerViewModel>()
    fun feedViewModel() = getKoin().get<FeedViewModel>()
    fun settingsViewModel() = getKoin().get<SettingsViewModel>()
}
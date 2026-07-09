package academy.droid.jrnl.common.di

import academy.droid.jrnl.common.authentication.AuthenticationViewModel
import academy.droid.jrnl.common.compose.ComposerViewModel
import academy.droid.jrnl.common.feed.FeedViewModel
import academy.droid.jrnl.common.settings.SettingsViewModel
import academy.droid.jrnl.common.navigation.NavigationViewModel
import academy.droid.firebase.authentication.AuthenticationRemote
import academy.droid.jrnl.common.BuildKonfig
import academy.droid.firebase.documents.DocumentsRemote
import academy.droid.jrnl.common.authentication.AuthenticationDataRepository
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.interactor.SignIn
import academy.droid.jrnl.common.authentication.interactor.SignUp
import academy.droid.jrnl.common.database.Factory
import academy.droid.jrnl.common.feed.interactor.DeleteEntry
import academy.droid.jrnl.common.feed.FeedDataRepository
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.interactor.GetJournalEntries
import academy.droid.jrnl.common.compose.interactor.LoadEntry
import academy.droid.jrnl.common.compose.interactor.SaveEntry
import academy.droid.jrnl.common.database.JournalCache
import academy.droid.jrnl.common.navigation.NavigationCommand
import academy.droid.jrnl.common.settings.interactor.UpdateEmail
import academy.droid.jrnl.common.settings.interactor.UpdatePassword
import kotlinx.coroutines.channels.Channel
import org.koin.dsl.module

val commonModule = module {
    factory<academy.droid.firebase.authentication.FirebaseAuthenticationRepository> { AuthenticationRemote() }
    factory<academy.droid.firebase.documents.DocumentsRepository> { DocumentsRemote(BuildKonfig.FIREBASE_PROJECT_ID) }
    factory<AuthenticationRepository> { AuthenticationDataRepository(get(), get()) }
    factory<FeedRepository> { FeedDataRepository(get(), get(), get(), get()) }
    factory { SignUp(get()) }
    factory { SignIn(get()) }
    factory { GetJournalEntries(get()) }
    factory { LoadEntry(get()) }
    factory { SaveEntry(get()) }
    factory { DeleteEntry(get()) }
    factory { UpdateEmail(get()) }
    factory { UpdatePassword(get()) }
    single<JournalCache> { get<Factory>().createRoomDatabase() }

    single<Channel<NavigationCommand>> { Channel(capacity = Channel.BUFFERED) }

    factory { AppDispatchers() }
    factory { ComposerViewModel(get(), get(), get(), get()) }
    factory { FeedViewModel(get(), get(), get()) }
    factory { SettingsViewModel(get(), get(), get(), get()) }
    factory { AuthenticationViewModel(get(), get(), get()) }
    factory { NavigationViewModel(get(), get()) }
}
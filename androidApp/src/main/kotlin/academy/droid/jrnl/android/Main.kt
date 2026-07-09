package academy.droid.jrnl.android

import academy.droid.jrnl.common.navigation.NavigationViewModel
import academy.droid.android_authentication.ui.Authentication
import academy.droid.jrnl.common.navigation.Destination
import academy.droid.jrnl.common.navigation.NavigationCommand
import academy.droid.jrnl.composer.Composer
import academy.droid.jrnl.entries.Dashboard
import academy.droid.jrnl.settings.Settings
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable
import org.koin.androidx.compose.koinViewModel

@Serializable
data object SplashKey : NavKey

@Serializable
data object AuthenticationKey : NavKey

@Serializable
data object DashboardKey : NavKey

@Serializable
data class ComposerKey(val id: String? = null) : NavKey

@Serializable
data object SettingsKey : NavKey

private fun Destination.toNavKey(): NavKey = when (this) {
    is Destination.Splash -> SplashKey
    is Destination.Authentication -> AuthenticationKey
    is Destination.Dashboard -> DashboardKey
    is Destination.Composer -> ComposerKey(id)
    is Destination.Settings -> SettingsKey
}

private fun handleNavigationCommand(
    command: NavigationCommand,
    backStack: MutableList<NavKey>
) {
    if (command !is NavigationCommand.To) return

    val key = command.directions.toNavKey()
    val from = backStack.lastOrNull()

    when {
        key is ComposerKey -> {
            backStack.add(key)
        }
        key is AuthenticationKey -> {
            if (from !is AuthenticationKey) {
                backStack.add(key)
            }
            val dashboardIndex = backStack.indexOfFirst { it is DashboardKey }
            if (dashboardIndex >= 0) {
                backStack.subList(dashboardIndex, backStack.size - 1).clear()
            }
        }
        from is SplashKey || from is AuthenticationKey -> {
            backStack.add(key)
            backStack.subList(0, backStack.size - 1).clear()
        }
        else -> {
            backStack.add(key)
        }
    }
}

@Composable
fun Main() {

    val backStack = rememberNavBackStack(SplashKey)
    val viewModel = koinViewModel<NavigationViewModel>()

    val lifecycleOwner = LocalLifecycleOwner.current
    LaunchedEffect(viewModel.navigationCommands) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.navigationCommands.collect { command ->
                handleNavigationCommand(command, backStack)
            }
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<SplashKey> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            entry<AuthenticationKey> { Authentication() }
            entry<DashboardKey> {
                Dashboard(
                    modifier = Modifier.fillMaxSize(),
                    onNavigateToSettings = { backStack.add(SettingsKey) },
                    onOpenComposer = { id -> backStack.add(ComposerKey(id)) }
                )
            }
            entry<ComposerKey> { key ->
                Composer(
                    closeComposer = { backStack.removeLastOrNull() },
                    entryId = key.id
                )
            }
            entry<SettingsKey> {
                Settings(
                    modifier = Modifier.fillMaxSize(),
                    closeSettings = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}

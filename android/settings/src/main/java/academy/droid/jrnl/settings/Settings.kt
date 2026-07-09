@file:OptIn(ExperimentalMaterial3Api::class)

package academy.droid.jrnl.settings

import academy.droid.jrnl.common.settings.SettingsViewModel
import academy.droid.jrnl.common.settings.model.SettingsEvent
import academy.droid.jrnl.common.settings.model.SettingsSideEffect
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun Settings(modifier: Modifier = Modifier, closeSettings: () -> Unit) {
    val viewModel = koinViewModel<SettingsViewModel>()
    val state = viewModel.uiState.collectAsState()
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(viewModel.composerSideEffects) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.composerSideEffects.collect { sideEffect ->
                when (sideEffect) {
                    is SettingsSideEffect.NavigateBack -> {
                        closeSettings()
                    }
                    is SettingsSideEffect.SignOut -> {
                        closeSettings()
                    }
                }
            }
        }
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            SettingsToolbar {
                viewModel.handleEvent(SettingsEvent.NavigateBack)
            }
        }
    ) { padding ->
        SettingsContent(
            modifier = Modifier.padding(padding),
            alert = state.value.alert,
            handleEvent = viewModel::handleEvent
        )
    }
}
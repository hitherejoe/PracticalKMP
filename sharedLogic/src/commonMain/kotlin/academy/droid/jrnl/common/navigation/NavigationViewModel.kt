package academy.droid.jrnl.common.navigation

import academy.droid.jrnl.common.preferences.PreferencesRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent

@OptIn(kotlin.experimental.ExperimentalObjCName::class)
open class NavigationViewModel(
    preferencesRepository: PreferencesRepository,
    private val _navigationCommands: Channel<NavigationCommand>
) : ViewModel(), KoinComponent {

    val navigationCommands: Flow<NavigationCommand> = _navigationCommands.receiveAsFlow()

    init {
        preferencesRepository.accessToken
            .onEach { token ->
                if (token.isNullOrEmpty()) {
                    navigate(Destination.Authentication)
                } else {
                    navigate(Destination.Dashboard)
                }
            }
            .launchIn(viewModelScope)
    }

    fun navigate(directions: Destination) {
        viewModelScope.launch {
            _navigationCommands.send(NavigationCommand.To(directions))
        }
    }

    fun navigateBack() {
        viewModelScope.launch {
            _navigationCommands.send(NavigationCommand.Back)
        }
    }
}

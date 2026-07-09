package academy.droid.jrnl.common.settings

import academy.droid.jrnl.common.di.AppDispatchers
import academy.droid.jrnl.common.preferences.PreferencesRepository
import academy.droid.jrnl.common.settings.interactor.UpdateEmail
import academy.droid.jrnl.common.settings.interactor.UpdatePassword
import academy.droid.jrnl.common.settings.model.state.SettingsAlert
import academy.droid.jrnl.common.settings.model.SettingsEvent
import academy.droid.jrnl.common.settings.model.SettingsSideEffect
import academy.droid.jrnl.common.settings.model.state.SettingsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.core.component.KoinComponent
import kotlin.experimental.ExperimentalObjCName

@OptIn(ExperimentalObjCName::class)
open class SettingsViewModel(
    private val preferencesRepository: PreferencesRepository,
    private val updateEmail: UpdateEmail,
    private val updatePassword: UpdatePassword,
    private val dispatchers: AppDispatchers
) : KoinComponent, ViewModel() {

    internal val _state = MutableStateFlow(SettingsState())
    val uiState = _state.asStateFlow()

    private val _sideEffects = Channel<SettingsSideEffect>(capacity = Channel.BUFFERED)
    val composerSideEffects: Flow<SettingsSideEffect>
        get() = _sideEffects.receiveAsFlow()

    private fun signOut() {
        preferencesRepository.clear()
        viewModelScope.launch(dispatchers.main) {
            _sideEffects.send(SettingsSideEffect.SignOut)
        }
    }

    fun handleEvent(event: SettingsEvent) {
        when (event) {
            is SettingsEvent.RequestUpdateEmail -> {
                _state.value = _state.value.copy(alert = SettingsAlert.UpdateEmail)
            }

            is SettingsEvent.RequestUpdatePassword -> {
                _state.value = _state.value.copy(alert = SettingsAlert.UpdatePassword)
            }

            is SettingsEvent.UpdateEmail -> updateEmail(event.email)
            is SettingsEvent.UpdatePassword -> updatePassword(event.password)
            SettingsEvent.DismissAlert -> {
                _state.value = _state.value.copy(alert = null)
            }

            SettingsEvent.NavigateBack -> {
                viewModelScope.launch(dispatchers.main) {
                    _sideEffects.send(SettingsSideEffect.NavigateBack)
                }
            }
            SettingsEvent.SignOut -> signOut()
        }
    }

    private fun updateEmail(email: String) {
        viewModelScope.launch(dispatchers.io) {
            try {
                updateEmail.run(UpdateEmail.Params.forEmail(email)).also {
                    withContext(dispatchers.main) {
                        if (it.error == null) {
                            _state.value = _state.value.copy(alert = null)
                        } else {
                            _state.value =
                                _state.value.copy(alert = SettingsAlert.ErrorUpdatingEmail)
                        }
                    }
                }
            } catch (e: Exception) {
                withContext(dispatchers.main) {
                    _state.value =
                        _state.value.copy(alert = SettingsAlert.ErrorUpdatingEmail)
                }
            }
        }
    }

    private fun updatePassword(password: String) {
        viewModelScope.launch(dispatchers.io) {
            try {
                updatePassword.run(UpdatePassword.Params.forEmail(password)).also {
                    withContext(dispatchers.main) {
                        if (it.error == null) {
                            _state.value = _state.value.copy(alert = null)
                        } else {
                            _state.value =
                                _state.value.copy(alert = SettingsAlert.ErrorUpdatingPassword)
                        }
                    }
                }
            } catch (e: Exception) {
                withContext(dispatchers.main) {
                    _state.value =
                        _state.value.copy(alert = SettingsAlert.ErrorUpdatingPassword)
                }
            }
        }
    }
}

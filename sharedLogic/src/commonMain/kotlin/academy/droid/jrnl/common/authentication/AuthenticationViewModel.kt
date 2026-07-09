package academy.droid.jrnl.common.authentication

import academy.droid.jrnl.common.authentication.interactor.SignIn
import academy.droid.jrnl.common.authentication.interactor.SignUp
import academy.droid.jrnl.common.authentication.model.AuthenticationEvent
import academy.droid.jrnl.common.authentication.model.AuthenticationSideEffect
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import academy.droid.jrnl.common.authentication.model.state.AuthenticationMode
import academy.droid.jrnl.common.authentication.model.state.AuthenticationState
import academy.droid.jrnl.common.authentication.model.state.PasswordRequirement
import academy.droid.jrnl.common.di.AppDispatchers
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
open class AuthenticationViewModel(
    private val signIn: SignIn,
    private val signUp: SignUp,
    private val dispatchers: AppDispatchers
) : KoinComponent, ViewModel() {

    internal val _uiState = MutableStateFlow(AuthenticationState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffects = Channel<AuthenticationSideEffect>(capacity = Channel.BUFFERED)
    val authSideEffects: Flow<AuthenticationSideEffect> = _sideEffects.receiveAsFlow()

    fun handleEvent(authenticationEvent: AuthenticationEvent) {
        when (authenticationEvent) {
            AuthenticationEvent.ToggleAuthenticationMode -> toggleAuthenticationMode()
            is AuthenticationEvent.EmailChanged -> {
                updateEmail(authenticationEvent.emailAddress)
            }

            is AuthenticationEvent.PasswordChanged -> {
                updatePassword(authenticationEvent.password)
            }

            AuthenticationEvent.Authenticate -> {
                if (uiState.value.authenticationMode == AuthenticationMode.SIGN_UP) {
                    signUp()
                } else {
                    signIn()
                }
            }

            AuthenticationEvent.ErrorDismissed -> dismissError()
        }
    }

    private fun signUp() {
        authenticate {
            signUp.run(SignUp.Params.forAccount(_uiState.value.email!!, _uiState.value.password!!))
        }
    }

    private fun signIn() {
        authenticate {
            signIn.run(SignIn.Params.forAccount(_uiState.value.email!!, _uiState.value.password!!))
        }
    }

    private fun authenticate(
        authenticate: suspend () -> AuthenticationResponse
    ) {
        _uiState.value = _uiState.value.copy(isLoading = true)
        viewModelScope.launch(dispatchers.io) {
            try {
                val result = authenticate()
                withContext(dispatchers.main) {
                    if (result.error == null) {
                        _uiState.value =
                            _uiState.value.copy(
                                email = null,
                                password = null,
                                satisfiedPasswordRequirements = emptyList()
                            )
                        _sideEffects.send(AuthenticationSideEffect.Authenticated)
                    } else {
                        _uiState.value =
                            _uiState.value.copy(
                                isLoading = false,
                                error = result.data?.error?.message
                            )
                    }
                }
            } catch (e: Exception) {
                withContext(dispatchers.main) {
                    _uiState.value = _uiState.value.copy(isLoading = false, error = e.message)
                }
            }
        }
    }

    private fun dismissError() {
        _uiState.value = uiState.value.copy(error = null)
    }

    private fun updateEmail(email: String) {
        _uiState.value = uiState.value.copy(email = email)
    }

    private fun updatePassword(password: String) {
        val satisfiedRequirements = mutableListOf<PasswordRequirement>()
        if (password.length > 7) {
            satisfiedRequirements.add(PasswordRequirement.EIGHT_CHARACTERS)
        }
        if (password.any { it.isDigit() }) {
            satisfiedRequirements.add(PasswordRequirement.NUMBER)
        }
        if (password.any { it.isUpperCase() }) {
            satisfiedRequirements.add(PasswordRequirement.CAPITAL_LETTER)
        }

        _uiState.value = uiState.value.copy(
            password = password, satisfiedPasswordRequirements = satisfiedRequirements.toList()
        )
    }

    private fun toggleAuthenticationMode() {
        val currentMode = uiState.value.authenticationMode
        val newMode = if (currentMode == AuthenticationMode.SIGN_IN) {
            AuthenticationMode.SIGN_UP
        } else AuthenticationMode.SIGN_IN

        _uiState.value = uiState.value.copy(authenticationMode = newMode)
    }
}

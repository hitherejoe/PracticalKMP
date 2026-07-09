package academy.droid.jrnl.common.authentication.model

sealed class AuthenticationEvent {

    data object ToggleAuthenticationMode: AuthenticationEvent()

    data class EmailChanged(val emailAddress: String): AuthenticationEvent()

    data class PasswordChanged(val password: String): AuthenticationEvent()

    data object Authenticate: AuthenticationEvent()

    data object ErrorDismissed: AuthenticationEvent()
}

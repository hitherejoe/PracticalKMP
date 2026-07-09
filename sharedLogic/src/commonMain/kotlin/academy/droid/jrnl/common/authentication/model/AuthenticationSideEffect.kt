package academy.droid.jrnl.common.authentication.model

sealed class AuthenticationSideEffect {

    data object Authenticated : AuthenticationSideEffect()

}

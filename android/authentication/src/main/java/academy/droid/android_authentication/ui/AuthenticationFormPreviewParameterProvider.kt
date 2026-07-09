package academy.droid.android_authentication.ui

import academy.droid.jrnl.common.authentication.model.state.AuthenticationMode
import academy.droid.jrnl.common.authentication.model.state.PasswordRequirement
import androidx.compose.ui.tooling.preview.PreviewParameterProvider

class AuthenticationFormPreviewParameterProvider : PreviewParameterProvider<AuthenticationFormState> {
    override val values: Sequence<AuthenticationFormState>
        get() = sequenceOf(
            AuthenticationFormState(
                authenticationMode = AuthenticationMode.SIGN_IN,
                email = "contact@joebirch.co",
                password = "password",
                satisfiedRequirements = emptyList(),
                enableAuthentication = true
            ),
            AuthenticationFormState(
                authenticationMode = AuthenticationMode.SIGN_UP,
                email = "contact@joebirch.co",
                password = "password",
                satisfiedRequirements = listOf(
                    PasswordRequirement.EIGHT_CHARACTERS,
                    PasswordRequirement.CAPITAL_LETTER
                ),
                enableAuthentication = false
            )
        )
}

data class AuthenticationFormState(
    val authenticationMode: AuthenticationMode,
    val email: String?,
    val password: String?,
    val satisfiedRequirements: List<PasswordRequirement>,
    val enableAuthentication: Boolean
)
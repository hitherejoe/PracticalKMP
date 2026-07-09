package academy.droid.android_authentication.ui

import academy.droid.jrnl.common.authentication.model.state.AuthenticationMode
import academy.droid.jrnl.common.authentication.model.state.PasswordRequirement
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import academy.droid.android_authentication.R
import academy.droid.android_authentication.ui.button.AuthenticationButton
import academy.droid.android_authentication.ui.button.ToggleAuthenticationMode
import academy.droid.android_authentication.ui.input.EmailInput
import academy.droid.android_authentication.ui.input.PasswordInput
import academy.droid.android_authentication.ui.password.PasswordRequirements
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun AuthenticationForm(
    modifier: Modifier = Modifier,
    authenticationMode: AuthenticationMode,
    email: String?,
    password: String?,
    satisfiedRequirements: List<PasswordRequirement>,
    enableAuthentication: Boolean,
    onEmailChanged: (email: String) -> Unit,
    onPasswordChanged: (password: String) -> Unit,
    onAuthenticate: () -> Unit,
    onToggleMode: () -> Unit
) {
    Column(
        modifier = modifier.background(MaterialTheme.colorScheme.primaryContainer),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Hero(authenticationMode = authenticationMode)
        Spacer(modifier = Modifier.weight(1f))

        Column(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .clip(shape = RoundedCornerShape(24.dp, 24.dp, 0.dp, 0.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(top = 24.dp, start = 48.dp, end = 48.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            val passwordFocusRequester = FocusRequester()
            Text(
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 8.dp),
                text = stringResource(R.string.email_address),
                fontWeight = FontWeight.Bold
            )
            EmailInput(
                modifier = Modifier.fillMaxWidth(),
                email = email,
                onEmailChanged = onEmailChanged,
                onNextClicked = { passwordFocusRequester.requestFocus() })
            Spacer(modifier = Modifier.height(32.dp))
            Text(
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(bottom = 8.dp),
                text = stringResource(R.string.password),
                fontWeight = FontWeight.Bold
            )
            PasswordInput(
                modifier = Modifier
                    .fillMaxWidth()
                    .focusRequester(passwordFocusRequester),
                password = password,
                onPasswordChanged = onPasswordChanged,
                onDoneClicked = { onAuthenticate() })
            AnimatedVisibility(visible = authenticationMode == AuthenticationMode.SIGN_UP) {
                PasswordRequirements(
                    modifier =
                        Modifier
                            .wrapContentWidth()
                            .align(Alignment.CenterHorizontally)
                            .padding(top = 32.dp),
                    satisfiedRequirements = satisfiedRequirements
                )
            }
            Spacer(modifier = Modifier.height(32.dp))
            AuthenticationButton(
                modifier = Modifier.fillMaxWidth(),
                authenticationMode = authenticationMode,
                enableAuthentication = enableAuthentication,
                onAuthenticate = onAuthenticate
            )
            Spacer(modifier = Modifier.height(16.dp))
            ToggleAuthenticationMode(
                modifier = Modifier.fillMaxWidth(),
                authenticationMode = authenticationMode,
                toggleAuthentication = onToggleMode
            )
            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AuthenticationFormSignInPreview() {
    JrnlTheme {
        AuthenticationForm(
            authenticationMode = AuthenticationMode.SIGN_IN,
            email = "hello@world.com",
            password = "password",
            satisfiedRequirements = emptyList(),
            enableAuthentication = true,
            onEmailChanged = {},
            onPasswordChanged = {},
            onAuthenticate = {},
            onToggleMode = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AuthenticationFormSignUpPreview() {
    JrnlTheme {
        AuthenticationForm(
            authenticationMode = AuthenticationMode.SIGN_UP,
            email = "hello@world.com",
            password = "pass",
            satisfiedRequirements = listOf(PasswordRequirement.EIGHT_CHARACTERS),
            enableAuthentication = false,
            onEmailChanged = {},
            onPasswordChanged = {},
            onAuthenticate = {},
            onToggleMode = {}
        )
    }
}

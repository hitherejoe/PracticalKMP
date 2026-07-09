package academy.droid.android_authentication.ui.button

import academy.droid.android_authentication.R
import academy.droid.jrnl.common.authentication.model.state.AuthenticationMode
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun ToggleAuthenticationMode(
    modifier: Modifier = Modifier,
    authenticationMode: AuthenticationMode,
    toggleAuthentication: () -> Unit
) {
    TextButton(modifier = modifier, onClick = { toggleAuthentication() }) {
        Text(
            textAlign = TextAlign.Center,
            text = if (authenticationMode == AuthenticationMode.SIGN_IN) {
                stringResource(R.string.action_need_account)
            } else stringResource(R.string.action_already_have_account)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ToggleAuthenticationMode_SignUp_Preview() {
    JrnlTheme {
        ToggleAuthenticationMode(
            modifier = Modifier.width(180.dp),
            authenticationMode = AuthenticationMode.SIGN_UP,
            toggleAuthentication = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ToggleAuthenticationMode_SignIn_Preview() {
    JrnlTheme {
        ToggleAuthenticationMode(
            modifier = Modifier.width(180.dp),
            authenticationMode = AuthenticationMode.SIGN_IN,
            toggleAuthentication = {}
        )
    }
}

package academy.droid.android_authentication.ui.button

import academy.droid.android_authentication.R
import academy.droid.jrnl.common.authentication.model.state.AuthenticationMode
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun AuthenticationButton(
    modifier: Modifier = Modifier,
    authenticationMode: AuthenticationMode,
    enableAuthentication: Boolean,
    onAuthenticate: () -> Unit
) {
    Button(
        modifier = modifier,
        enabled = enableAuthentication,
        onClick = { onAuthenticate() },
        shape = RoundedCornerShape(24.dp)
    ) {
        Text(
            modifier = Modifier.padding(8.dp),
            text =
                if (authenticationMode == AuthenticationMode.SIGN_IN) {
                    stringResource(R.string.action_sign_in)
                } else stringResource(R.string.action_sign_up)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AuthenticationButton_SignUp_Enabled_Preview() {
    JrnlTheme {
        AuthenticationButton(
            modifier = Modifier.width(180.dp),
            authenticationMode = AuthenticationMode.SIGN_UP,
            enableAuthentication = true,
            onAuthenticate = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AuthenticationButton_SignUp_Disabled_Preview() {
    JrnlTheme {
        AuthenticationButton(
            modifier = Modifier.width(180.dp),
            authenticationMode = AuthenticationMode.SIGN_UP,
            enableAuthentication = false,
            onAuthenticate = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AuthenticationButton_SignIn_Enabled_Preview() {
    JrnlTheme {
        AuthenticationButton(
            modifier = Modifier.width(180.dp),
            authenticationMode = AuthenticationMode.SIGN_IN,
            enableAuthentication = true,
            onAuthenticate = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun AuthenticationButton_SignIn_Disabled_Preview() {
    JrnlTheme {
        AuthenticationButton(
            modifier = Modifier.width(180.dp),
            authenticationMode = AuthenticationMode.SIGN_IN,
            enableAuthentication = false,
            onAuthenticate = {}
        )
    }
}
package academy.droid.android_authentication.ui.input

import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun EmailInput(
    modifier: Modifier = Modifier,
    email: String?,
    onEmailChanged: (email: String) -> Unit,
    onNextClicked: () -> Unit
) {
    OutlinedTextField(
        modifier = modifier,
        value = email ?: "",
        onValueChange = onEmailChanged,
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            imeAction = ImeAction.Next,
            keyboardType = KeyboardType.Email
        ),
        keyboardActions = KeyboardActions(
            onNext = {
                onNextClicked()
            }
        )
    )
}

@Preview(showBackground = true)
@Composable
fun EmailInput_Preview() {
    JrnlTheme {
        EmailInput(
            email = "testing@joebirch.co",
            onEmailChanged = {},
            onNextClicked = {}
        )
    }
}
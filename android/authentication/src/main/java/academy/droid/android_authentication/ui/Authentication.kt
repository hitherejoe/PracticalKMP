package academy.droid.android_authentication.ui

import academy.droid.jrnl.common.authentication.AuthenticationViewModel
import academy.droid.jrnl.common.authentication.model.AuthenticationEvent
import academy.droid.jrnl.common.authentication.model.state.AuthenticationState
import academy.droid.jrnl.design.JrnlTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.koin.androidx.compose.koinViewModel

@Composable
fun Authentication(
    modifier: Modifier = Modifier,
    viewModel: AuthenticationViewModel = koinViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    Authentication(
        modifier = modifier,
        state = state,
        handleEvent = viewModel::handleEvent
    )
}

@Composable
internal fun Authentication(
    state: AuthenticationState,
    handleEvent: (AuthenticationEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    JrnlTheme {
        AuthenticationContent(
            modifier = modifier,
            state = state,
            handleEvent = handleEvent
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun AuthenticationPreview() {
    Authentication(
        state = AuthenticationState(),
        handleEvent = {}
    )
}

package academy.droid.jrnl.composer

import academy.droid.jrnl.common.compose.model.ComposerState
import academy.droid.jrnl.common.model.ResourceState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

@Composable
fun ComposerBody(
    modifier: Modifier = Modifier,
    state: ComposerState,
    focusRequester: FocusRequester,
    onTextChanged: (text: String) -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
    ) {
        if (state.state == ResourceState.LOADING) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        } else {
            Surface(
                modifier = Modifier.fillMaxSize(),
            ) {
                TextField(
                    modifier = Modifier.focusRequester(focusRequester),
                    colors =
                        TextFieldDefaults.colors(
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White
                        ),
                    placeholder = {
                        Text(
                            stringResource(R.string.hint_composer),
                            style = TextStyle(fontSize = 21.sp)
                        )
                    },
                    textStyle = TextStyle(fontSize = 21.sp),
                    value = state.entry.text,
                    onValueChange = { onTextChanged(it) })
            }
        }
    }
}
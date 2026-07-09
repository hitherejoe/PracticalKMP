@file:OptIn(ExperimentalMaterial3Api::class)

package academy.droid.jrnl.composer

import academy.droid.jrnl.common.compose.model.ComposeEvent
import academy.droid.jrnl.common.compose.model.ComposerState
import academy.droid.jrnl.common.model.ResourceState
import academy.droid.jrnl.design.ErrorAlert
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar

@Composable
fun ComposerContent(
    modifier: Modifier = Modifier,
    state: ComposerState,
    handleEvent: (composeEvent: ComposeEvent) -> Unit
) {
    val focusRequester = remember { FocusRequester() }
    LaunchedEffect(key1 = Unit, block = {
        focusRequester.requestFocus()
    })

    Scaffold(
        modifier = modifier,
        topBar = {
            ComposerTopBar(
                modifier = Modifier.statusBarsPadding(),
                state = state,
                onSave = {
                    val formatter = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'")
                    handleEvent(
                        ComposeEvent.SaveEntry(
                            formatter.format(Calendar.getInstance().time)
                        )
                    )
                },
                onClose = {
                    handleEvent(ComposeEvent.CloseComposer)
                }
            )
        }) { padding ->
        ComposerBody(
            modifier = Modifier.padding(padding),
            state = state, focusRequester = focusRequester, onTextChanged = {
                handleEvent(ComposeEvent.TextChanged(it))
            })
        state.error?.let { error ->
            ErrorAlert(
                modifier = Modifier,
                error = state.error ?: error,
                dismissError = { handleEvent(ComposeEvent.DismissError) })
        }
    }
}

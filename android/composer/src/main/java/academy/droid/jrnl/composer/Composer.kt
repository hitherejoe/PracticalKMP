package academy.droid.jrnl.composer

import academy.droid.jrnl.common.compose.ComposerViewModel
import academy.droid.jrnl.common.compose.model.ComposerSideEffect
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import org.koin.androidx.compose.koinViewModel

@Composable
fun Composer(modifier: Modifier = Modifier, entryId: String? = null, closeComposer: () -> Unit) {
  val viewModel = koinViewModel<ComposerViewModel>()
  val state = viewModel.uiState.collectAsState()
  val lifecycleOwner = LocalLifecycleOwner.current
  LaunchedEffect(key1 = entryId) { entryId?.let { id -> viewModel.loadEntry(id) } }

  LaunchedEffect(viewModel.composerSideEffects) {
    lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
      viewModel.composerSideEffects.collect { sideEffect ->
        when (sideEffect) {
          is ComposerSideEffect.CloseComposer -> {
            closeComposer()
          }
        }
      }
    }
  }

  ComposerContent(modifier = modifier, state = state.value, handleEvent = viewModel::handleEvent)
}

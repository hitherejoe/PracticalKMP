package academy.droid.jrnl.entries

import academy.droid.jrnl.common.feed.FeedViewModel
import academy.droid.jrnl.common.feed.model.FeedSideEffect
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Feed(modifier: Modifier = Modifier, onOpenComposer: (String?) -> Unit = {}) {
    val viewModel = koinViewModel<FeedViewModel>()
    val feedState by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) { viewModel.loadEntries() }

    LaunchedEffect(viewModel.feedSideEffects) {
        viewModel.feedSideEffects.collect { effect ->
            when (effect) {
                is FeedSideEffect.OpenComposer -> onOpenComposer(effect.id)
                else -> {}
            }
        }
    }

    FeedContent(
        modifier = modifier.fillMaxSize(),
        state = feedState,
        handleEvent = viewModel::handleEvent
    )
}

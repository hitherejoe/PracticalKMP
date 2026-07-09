package academy.droid.jrnl.entries.alert

import academy.droid.jrnl.common.feed.model.FeedEvent
import academy.droid.jrnl.common.feed.model.state.FeedAlert
import academy.droid.jrnl.design.ErrorAlert
import academy.droid.jrnl.entries.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
fun FeedAlert(
    modifier: Modifier = Modifier,
    alert: FeedAlert? = null,
    handleEvent: (event: FeedEvent) -> Unit
) {
    alert?.let {
        when (it) {
            is FeedAlert.DeleteItem -> {
                DeleteEntryDialog(
                    modifier = modifier,
                    deleteEntry = { handleEvent(FeedEvent.DeleteItem(it.id)) },
                    dismissError = { handleEvent(FeedEvent.DismissAlert) })
            }

            is FeedAlert.Error -> {
                ErrorAlert(
                    modifier = modifier,
                    error = it.message ?: stringResource(R.string.message_error_default),
                    dismissError = { handleEvent(FeedEvent.DismissAlert) })
            }
        }
    }
}
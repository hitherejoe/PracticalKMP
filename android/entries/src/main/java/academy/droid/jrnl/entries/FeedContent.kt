@file:OptIn(ExperimentalMaterial3Api::class)

package academy.droid.jrnl.entries

import academy.droid.jrnl.common.feed.model.FeedEvent
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.state.FeedState
import academy.droid.jrnl.common.model.ResourceState
import academy.droid.jrnl.design.EmptyState
import academy.droid.jrnl.design.ErrorState
import academy.droid.jrnl.entries.alert.FeedAlert
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FeedContent(
    modifier: Modifier = Modifier,
    state: FeedState,
    handleEvent: (event: FeedEvent) -> Unit
) {
    Column(
        modifier = modifier.background(MaterialTheme.colorScheme.background),
    ) {
        PullToRefreshBox(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
            isRefreshing = state.state == ResourceState.LOADING,
            onRefresh = {
                handleEvent(FeedEvent.Refresh)
            },
        ) {
            when (state.state) {
                ResourceState.ERROR -> ErrorState(
                    actionHandler = {
                        handleEvent(FeedEvent.Refresh)
                    }
                )
                else -> {
                    if (!state.items.isNullOrEmpty()) {
                        FeedList(
                            modifier = Modifier.fillMaxSize(),
                            items = state.items!!,
                            onEditItem = {
                                handleEvent(FeedEvent.EditItem(it))
                            },
                            onDeleteItem = {
                                handleEvent(FeedEvent.RequestDeleteItem(it))
                            }
                        )
                    } else if (state.state == ResourceState.LOADING && state.items == null) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    } else {
                        EmptyState(modifier = Modifier.fillMaxSize())
                    }

                    FeedAlert(
                        modifier = Modifier.wrapContentWidth(),
                        alert = state.alert,
                        handleEvent = handleEvent
                    )

                    val createDescription = stringResource(R.string.cd_create_entry)
                    FloatingActionButton(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(end = 16.dp, bottom = 16.dp)
                            .semantics {
                                contentDescription = createDescription
                            },
                        shape = CircleShape,
                        onClick = { handleEvent(FeedEvent.CreateItem) }) {
                        Icon(
                            imageVector = Icons.Default.Create,
                            contentDescription = null
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedContentPreview() {
    FeedContent(
        state = FeedState(
            items = emptyList(),
            state = ResourceState.SUCCESS
        ),
        handleEvent = {}
    )
}

package academy.droid.jrnl.entries

import academy.droid.jrnl.common.feed.model.JournalEntry
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FeedItem(
    modifier: Modifier = Modifier,
    feedItem: JournalEntry,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(
            top = 16.dp,
            start = 16.dp,
            end = 16.dp
        )) {
            formatDate(feedItem.createdAt)?.let {
                Text(text = it, fontSize = 14.sp)
                Spacer(Modifier.height(10.dp))
            }
            Text(
                text = feedItem.text,
                fontSize = 16.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                OutlinedButton(
                    onClick = { onDelete() }
                ) {
                    Text(
                        text = stringResource(R.string.action_delete)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(
                    onClick = { onEdit() }
                ) {
                    Text(
                        text = stringResource(R.string.action_edit)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedItemPreview() {
    FeedItem(
        feedItem = JournalEntry(
            id = "1",
            text = "This is a sample journal entry that demonstrates how the feed item looks in the preview.",
            createdAt = "2024-01-15T10:30:00Z"
        ),
        onEdit = {},
        onDelete = {}
    )
}
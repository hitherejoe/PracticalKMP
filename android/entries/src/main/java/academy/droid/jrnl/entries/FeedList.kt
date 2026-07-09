package academy.droid.jrnl.entries

import academy.droid.jrnl.common.feed.model.JournalEntry
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun FeedList(
    modifier: Modifier = Modifier,
    items: List<JournalEntry>,
    onEditItem: (id: String) -> Unit,
    onDeleteItem: (id: String) -> Unit,
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items, key = { it.id ?: "" }) { item ->
            val itemId = item.id
            if (itemId != null) {
                FeedItem(
                    Modifier.fillMaxWidth(),
                    item,
                    onEdit = { onEditItem(itemId) },
                    onDelete = { onDeleteItem(itemId) })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedListPreview() {
    FeedList(
        items = listOf(
            JournalEntry(
                id = "1",
                text = "First journal entry with some interesting content",
                createdAt = "2024-01-15T10:30:00Z"
            ),
            JournalEntry(
                id = "2",
                text = "Second entry that talks about something else entirely",
                createdAt = "2024-01-16T14:20:00Z"
            )
        ),
        onEditItem = {},
        onDeleteItem = {}
    )
}
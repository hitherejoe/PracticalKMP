package academy.droid.jrnl.common.feed.model.state

import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.model.ResourceState

data class FeedState(
    val state: ResourceState = ResourceState.IDLE,
    val items: List<JournalEntry>? = null,
    val selectedItem: JournalEntry? = null,
    val alert: FeedAlert? = null
)

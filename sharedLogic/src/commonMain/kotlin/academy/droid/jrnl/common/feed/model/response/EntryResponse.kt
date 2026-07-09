package academy.droid.jrnl.common.feed.model.response

import academy.droid.jrnl.common.feed.model.JournalEntry

data class EntryResponse(
    val error: String? = null,
    val item: JournalEntry? = null
)
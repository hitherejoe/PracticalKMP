package academy.droid.jrnl.common.feed.model.response

import academy.droid.jrnl.common.feed.model.JournalEntry

data class EntriesResponse(
    val error: String? = null,
    val items: List<JournalEntry>? = null,
    val success: Boolean = false
)
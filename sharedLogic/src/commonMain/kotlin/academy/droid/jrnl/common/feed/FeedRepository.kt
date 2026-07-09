package academy.droid.jrnl.common.feed

import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import academy.droid.jrnl.common.feed.model.response.EntriesResponse
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult

interface FeedRepository {
    suspend fun entries(): EntriesResponse

    suspend fun deleteEntry(id: String): DeleteEntryResult

    suspend fun saveEntry(entry: JournalEntry): SaveEntryResult

    suspend fun loadEntry(id: String): EntryResponse
}

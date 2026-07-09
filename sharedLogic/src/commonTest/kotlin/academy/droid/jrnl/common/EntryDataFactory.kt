package academy.droid.jrnl.common

import academy.droid.firebase.authentication.model.Error
import academy.droid.firebase.authentication.model.UpdateResult
import academy.droid.jrnl.common.DataFactory.randomString
import academy.droid.jrnl.common.authentication.model.ErrorType
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse
import academy.droid.jrnl.common.database.CachedEntry
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.Status
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import academy.droid.jrnl.common.feed.model.response.EntriesResponse
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult

object EntryDataFactory {

    fun makeCachedEntry(): CachedEntry {
        return CachedEntry(
            randomString(),
            randomString(),
            randomString(),
            randomString()
        )
    }

    fun makeEntry(id: String? = null): JournalEntry {
        return JournalEntry(
            id,
            randomString(),
            randomString(),
            randomString(),
            Status.PUBLISHED
        )
    }

    fun makeEntryList(count: Int): List<JournalEntry> {
        return (0 until count).map {
            makeEntry(id = randomString())
        }
    }

    fun makeEntryResponse(entry: JournalEntry? = makeEntry(id = randomString())): EntryResponse {
        return EntryResponse(
            if (entry == null) randomString() else null,
            entry
        )
    }

    fun makeEntriesResponse(entries: List<JournalEntry>? = makeEntryList(5)): EntriesResponse {
        return EntriesResponse(
            if (entries == null) randomString() else null,
            entries
        )
    }

    fun makeSaveEntryResult(success: Boolean = true): SaveEntryResult {
        return SaveEntryResult(
            success = success,
            if (!success) randomString() else null
        )
    }

    fun makeDeleteEntryResult(success: Boolean = true): DeleteEntryResult {
        return DeleteEntryResult(
            success = success,
            if (!success) randomString() else null
        )
    }

    fun makeUpdateResponse(success: Boolean = true): UpdateResponse {
        return UpdateResponse(
            updateResult = UpdateResult(
                randomString(),
                randomString(),
                randomString(),
                if (success) null else Error(randomString())
            ),
            error = if (success) null else ErrorType.DEFAULT_ERROR
        )
    }
}
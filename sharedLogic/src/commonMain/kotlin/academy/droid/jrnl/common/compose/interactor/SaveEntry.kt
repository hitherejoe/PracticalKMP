package academy.droid.jrnl.common.compose.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult

open class SaveEntry(
    private val feedRepository: FeedRepository
) : UseCase<SaveEntryResult, SaveEntry.Params> {

    override suspend fun run(params: Params?): SaveEntryResult {
        requireNotNull(params)
        return feedRepository.saveEntry(params.entry)
    }

    data class Params(val entry: JournalEntry) {
        companion object {
            fun forEntry(
                entry: JournalEntry
            ): Params {
                return Params(
                    entry
                )
            }
        }
    }
}
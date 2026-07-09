package academy.droid.jrnl.common.feed.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.Status
import academy.droid.jrnl.common.feed.model.response.EntriesResponse

open class GetJournalEntries(
    private val feedRepository: FeedRepository
): UseCase<EntriesResponse, Nothing?> {

    override suspend fun run(params: Nothing?): EntriesResponse {
        return feedRepository.entries()
    }

}
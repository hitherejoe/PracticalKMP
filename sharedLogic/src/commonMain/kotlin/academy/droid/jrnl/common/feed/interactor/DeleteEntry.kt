package academy.droid.jrnl.common.feed.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult

open class DeleteEntry(
    private val feedRepository: FeedRepository
) : UseCase<DeleteEntryResult, DeleteEntry.Params> {

    override suspend fun run(params: Params?): DeleteEntryResult {
        requireNotNull(params)
        return feedRepository.deleteEntry(params.id)
    }

    class Params(val id: String) {
        companion object {
            fun forEntry(
                id: String
            ): Params {
                return Params(id)
            }
        }
    }
}
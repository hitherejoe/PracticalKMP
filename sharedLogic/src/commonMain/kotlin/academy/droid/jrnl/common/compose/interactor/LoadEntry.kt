package academy.droid.jrnl.common.compose.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.response.EntryResponse

open class LoadEntry(
    private val authenticationRepository: FeedRepository
): UseCase<EntryResponse, LoadEntry.Params> {

    override suspend fun run(params: Params?): EntryResponse {
        requireNotNull(params)
        return authenticationRepository.loadEntry(params.id)
    }

    class Params(
        val id: String
    ) {
        companion object {
            fun forEntry(
                id: String
            ): Params {
                return Params(
                    id
                )
            }
        }
    }
}
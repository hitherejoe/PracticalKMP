package academy.droid.jrnl.common.feed.interactor

import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.response.EntriesResponse
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class GetJournalEntriesTest {

    private val mockFeedRepository = mock<FeedRepository>()
    private val getJournalEntries = GetJournalEntries(mockFeedRepository)

    @Test
    fun `Expected entry response returned`() = runTest {
        val mockResult = EntryDataFactory.makeEntriesResponse()
        stubGetEntries(mockResult)

        getJournalEntries.run(null).also { result ->
            assertEquals(mockResult, result)
        }
    }

    @Test
    fun `Run with null parameters calls repository`() = runTest {
        val mockResult = EntryDataFactory.makeEntriesResponse()
        stubGetEntries(mockResult)

        getJournalEntries.run(null).also { result ->
            assertEquals(mockResult, result)
        }
        verifySuspend { mockFeedRepository.entries() }
    }

    private fun stubGetEntries(
        result: EntriesResponse
    ) {
        everySuspend {
            mockFeedRepository.entries()
        } returns result
    }
}
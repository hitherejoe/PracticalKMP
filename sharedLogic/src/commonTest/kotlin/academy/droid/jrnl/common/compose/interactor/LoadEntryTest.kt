package academy.droid.jrnl.common.compose.interactor

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import dev.mokkery.answering.calls
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class LoadEntryTest {

    private val mockFeedRepository = mock<FeedRepository>()
    private val loadEntry = LoadEntry(mockFeedRepository)

    @Test
    fun `Expected entry response returned`() = runTest {
        val mockResult = EntryDataFactory.makeEntryResponse()
        stubLoadEntry(mockResult)

        loadEntry.run(
            LoadEntry.Params.forEntry(
                DataFactory.randomString()
            )
        ).also { result ->
            assertEquals(mockResult, result)
        }
    }

    @Test
    fun `Expected data passed to repository`() = runTest {
        val mockResult = EntryDataFactory.makeEntryResponse()
        val id = DataFactory.randomString()
        stubLoadEntry(mockResult)

        loadEntry.run(LoadEntry.Params.forEntry(id)).also {
            verifySuspend {
                mockFeedRepository.loadEntry(id)
            }
        }
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                loadEntry.run(null)
            }
        }
    }

    private fun stubLoadEntry(response: EntryResponse) {
        everySuspend {
            mockFeedRepository.loadEntry(any())
        } calls { response }
    }
}
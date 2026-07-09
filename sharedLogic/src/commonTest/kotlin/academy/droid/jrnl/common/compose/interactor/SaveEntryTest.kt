package academy.droid.jrnl.common.compose.interactor

import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult
import dev.mokkery.answering.calls
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SaveEntryTest {

    private val mockFeedRepository = mock<FeedRepository>()
    private val saveEntry = SaveEntry(mockFeedRepository)

    @Test
    fun `Expected entry response returned`() = runTest {
        val mockResult = EntryDataFactory.makeSaveEntryResult()
        stubSaveEntry(mockResult)

        saveEntry.run(
            SaveEntry.Params.forEntry(
                EntryDataFactory.makeEntry()
            )
        ).also { result ->
            assertEquals(mockResult, result)
        }
    }

    @Test
    fun `Expected data passed to repository`() = runTest {
        val mockResult = EntryDataFactory.makeSaveEntryResult()
        val entry = EntryDataFactory.makeEntry()
        stubSaveEntry(mockResult)

        saveEntry.run(SaveEntry.Params.forEntry(entry)).also {
            verifySuspend {
                mockFeedRepository.saveEntry(entry)
            }
        }
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                saveEntry.run(null)
            }
        }
    }

    private fun stubSaveEntry(response: SaveEntryResult) {
        everySuspend {
            mockFeedRepository.saveEntry(any())
        } calls { response }
    }

}
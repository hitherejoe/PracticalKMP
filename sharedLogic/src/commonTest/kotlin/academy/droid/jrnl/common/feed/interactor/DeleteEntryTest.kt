package academy.droid.jrnl.common.feed.interactor

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.feed.FeedRepository
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class DeleteEntryTest {

    private val mockFeedRepository = mock<FeedRepository>()
    private val deleteEntry = DeleteEntry(mockFeedRepository)

    @Test
    fun `Expected entry response returned`() = runTest {
        val mockResult = EntryDataFactory.makeDeleteEntryResult()
        stubDeleteEntry(mockResult)

        deleteEntry.run(
            DeleteEntry.Params.forEntry(
                DataFactory.randomString()
            )
        ).also { result ->
            assertEquals(mockResult, result)
        }
    }

    @Test
    fun `Expected data passed to repository`() = runTest {
        val mockResult = EntryDataFactory.makeDeleteEntryResult()
        val id = DataFactory.randomString()
        stubDeleteEntry(mockResult)

        verifySuspend {
            deleteEntry.run(DeleteEntry.Params.forEntry(id))
        }
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                deleteEntry.run(null)
            }
        }
    }

    private fun stubDeleteEntry(
        result: DeleteEntryResult
    ) {
        everySuspend {
            mockFeedRepository.deleteEntry(any())
        } returns result
    }

}
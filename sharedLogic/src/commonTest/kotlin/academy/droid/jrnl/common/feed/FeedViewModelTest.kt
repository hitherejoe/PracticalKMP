@file:OptIn(ExperimentalCoroutinesApi::class)

package academy.droid.jrnl.common.feed

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.di.AppDispatchers
import academy.droid.jrnl.common.feed.interactor.DeleteEntry
import academy.droid.jrnl.common.feed.interactor.GetJournalEntries
import academy.droid.jrnl.common.feed.model.FeedEvent
import academy.droid.jrnl.common.feed.model.FeedSideEffect
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import academy.droid.jrnl.common.feed.model.response.EntriesResponse
import academy.droid.jrnl.common.feed.model.state.FeedAlert
import academy.droid.jrnl.common.feed.model.state.FeedState
import academy.droid.jrnl.common.model.ResourceState
import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FeedViewModelTest {

    private val mockLoadEntry = mock<GetJournalEntries>()
    private val mockDeleteEntry = mock<DeleteEntry>()
    private var viewModel = FeedViewModel(
        mockLoadEntry,
        mockDeleteEntry,
        AppDispatchers(
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher()
        )
    )

    @Test
    fun `Load entries loads data`() = runTest {
        val entries = EntryDataFactory.makeEntriesResponse()
        stubLoadEntry(entries)

        viewModel.loadEntries().also {
            assertNotNull(viewModel.uiState.value.items)
            assertEquals(entries.items!!, viewModel.uiState.value.items)
            assertEquals(ResourceState.SUCCESS, viewModel.uiState.value.state)
        }
    }

    @Test
    fun `Load entries fails and shows error`() = runTest {
        val entries = EntryDataFactory.makeEntriesResponse(entries = null)
        stubLoadEntry(entries)

        viewModel.loadEntries().also {
            assertNull(viewModel.uiState.value.items)
            assertEquals(ResourceState.ERROR, viewModel.uiState.value.state)
        }
    }

    @Test
    fun `Load entries throws exception and shows error`() = runTest {
        stubLoadEntry(RuntimeException())

        viewModel.loadEntries().also {
            assertNull(viewModel.uiState.value.items)
            assertEquals(ResourceState.ERROR, viewModel.uiState.value.state)
        }
    }

    private fun stubLoadEntry(response: EntriesResponse) {
        everySuspend {
            mockLoadEntry.run()
        } returns response
    }

    private fun stubLoadEntry(throwable: Throwable) {
        everySuspend {
            mockLoadEntry.run()
        } throws throwable
    }

    @Test
    fun `Item deleted`() = runTest {
        val entries = listOf(
            EntryDataFactory.makeEntry(
            id = DataFactory.randomString()
        ))
        viewModel._state.value = FeedState(
            items = entries
        )
        val result = EntryDataFactory.makeDeleteEntryResult(success = true)
        stubDeleteEntry(result)

        viewModel.handleEvent(FeedEvent.DeleteItem(entries[0].id!!)).also {
            verifySuspend {
                mockDeleteEntry.run(any())
            }
        }
    }

    @Test
    fun `Item deleted and list updated`() = runTest {
        val entries = EntryDataFactory.makeEntryList(5)
        viewModel._state.value = FeedState(
            items = entries
        )
        val result = EntryDataFactory.makeDeleteEntryResult(success = true)
        stubDeleteEntry(result)

        viewModel.handleEvent(FeedEvent.DeleteItem(entries[0].id!!)).also {
            assertTrue(viewModel.uiState.value.items!!.size == 4)
            assertTrue(viewModel.uiState.value.items!!.none { it.id == entries[0].id!! })
            assertTrue(viewModel.uiState.value.items!!.any { it.id == entries[1].id!! })
            assertTrue(viewModel.uiState.value.items!!.any { it.id == entries[2].id!! })
            assertTrue(viewModel.uiState.value.items!!.any { it.id == entries[3].id!! })
            assertTrue(viewModel.uiState.value.items!!.any { it.id == entries[4].id!! })
        }
    }

    @Test
    fun `Item delete fails and shows error`() = runTest {
        val entries = listOf(
            EntryDataFactory.makeEntry(
            id = DataFactory.randomString()
        ))
        viewModel._state.value = FeedState(
            items = entries
        )
        val result = EntryDataFactory.makeDeleteEntryResult(success = false)
        stubDeleteEntry(result)

        viewModel.handleEvent(FeedEvent.DeleteItem(entries[0].id!!)).also {
            assertEquals(ResourceState.IDLE, viewModel.uiState.value.state)
            assertEquals(result.message, (viewModel.uiState.value.alert as FeedAlert.Error).message)
        }
    }

    @Test
    fun `Item delete throws exception and shows error`() = runTest {
        val entries = listOf(
            EntryDataFactory.makeEntry(
            id = DataFactory.randomString()
        ))
        viewModel._state.value = FeedState(
            items = entries
        )
        val result = RuntimeException(DataFactory.randomString())
        stubDeleteEntry(result)

        viewModel.handleEvent(FeedEvent.DeleteItem(entries[0].id!!)).also {
            assertEquals(ResourceState.IDLE, viewModel.uiState.value.state)
            assertEquals(result.message, (viewModel.uiState.value.alert as FeedAlert.Error).message)
        }
    }

    private fun stubDeleteEntry(response: DeleteEntryResult) {
        everySuspend {
            mockDeleteEntry.run(
                any()
            )
        } returns response
    }

    private fun stubDeleteEntry(throwable: Throwable) {
        everySuspend {
            mockDeleteEntry.run(
                any()
            )
        } throws throwable
    }

    @Test
    fun `Delete entry requested`() = runTest {
        val id = DataFactory.randomString()

        viewModel.handleEvent(FeedEvent.RequestDeleteItem(id)).also {
            assertEquals(FeedAlert.DeleteItem(id), viewModel.uiState.value.alert)
        }
    }

    @Test
    fun `Edit item sends open composer side effect`() = runTest {
        val id = DataFactory.randomString()

        viewModel.feedSideEffects.test {
            viewModel.handleEvent(FeedEvent.EditItem(id)).also {
                assertEquals(FeedSideEffect.OpenComposer(id), awaitItem())
            }
        }
    }

    @Test
    fun `Create item sends open composer side effect`() = runTest {
        viewModel.feedSideEffects.test {
            viewModel.handleEvent(FeedEvent.CreateItem).also {
                assertEquals(FeedSideEffect.OpenComposer(), awaitItem())
            }
        }
    }

    @Test
    fun `Refresh reloads entries`() = runTest {
        viewModel.handleEvent(FeedEvent.Refresh).also {
            verifySuspend {
                mockLoadEntry.run()
            }
        }
    }

    @Test
    fun `Dismiss alert clears alert`() = runTest {
        viewModel._state.value = FeedState(
            items = listOf(JournalEntry()),
            alert = FeedAlert.DeleteItem(DataFactory.randomString())
        )

        viewModel.handleEvent(FeedEvent.DismissAlert).also {
            assertNull(viewModel.uiState.value.alert)
        }
    }

}
package academy.droid.jrnl.common.compose

import academy.droid.jrnl.common.DataFactory.randomString
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.compose.interactor.LoadEntry
import academy.droid.jrnl.common.compose.interactor.SaveEntry
import academy.droid.jrnl.common.compose.model.ComposeEvent
import academy.droid.jrnl.common.compose.model.ComposerSideEffect
import academy.droid.jrnl.common.compose.model.ComposerState
import academy.droid.jrnl.common.di.AppDispatchers
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.Status
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult
import academy.droid.jrnl.common.model.ResourceState
import academy.droid.jrnl.common.preferences.PreferencesRepository
import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class ComposerViewModelTest {

    private val mockLoadEntry = mock<LoadEntry>()
    private val mockSaveEntry = mock<SaveEntry>()
    private val mockPreferencesRepository = mock<PreferencesRepository>()
    private var viewModel = ComposerViewModel(
        mockLoadEntry,
        mockSaveEntry,
        mockPreferencesRepository,
        AppDispatchers(
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher()
        )
    )

    @Test
    fun `Load entry loads data`() = runTest {
        val entry = EntryDataFactory.makeEntryResponse()
        stubLoadEntry(entry)

        viewModel.loadEntry(entry.item!!.id!!).also {
            assertNotNull(viewModel.uiState.value.entry)
            assertEquals(entry.item, viewModel.uiState.value.entry)
            assertTrue(viewModel.uiState.value.canSaveEntry)
        }
    }

    @Test
    fun `Load entry shows error state when entry is null`() = runTest {
        val entry = EntryDataFactory.makeEntryResponse(entry = null)
        stubLoadEntry(entry)

        viewModel.loadEntry(randomString()).also {
            assertNull(viewModel.uiState.value.entry.id)
            assertTrue(viewModel.uiState.value.canSaveEntry)
            assertEquals(entry.error, viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Load entry shows error when exception thrown`() = runTest {
        val exception = RuntimeException(randomString())
        stubLoadEntry(exception)

        viewModel.loadEntry(randomString()).also {
            assertNull(viewModel.uiState.value.entry.id)
            assertTrue(viewModel.uiState.value.canSaveEntry)
            assertEquals(exception.message, viewModel.uiState.value.error)
        }
    }

    private fun stubLoadEntry(response: EntryResponse) {
        everySuspend {
            mockLoadEntry.run(
                any()
            )
        } returns response
    }

    private fun stubLoadEntry(throwable: Throwable) {
        everySuspend {
            mockLoadEntry.run(
                any()
            )
        } throws throwable
    }

    @Test
    fun `Text change event updates text`() {
        val text = randomString()
        viewModel.handleEvent(ComposeEvent.TextChanged(text)).also {
            assertEquals(text, viewModel.uiState.value.entry.text)
            assertTrue(viewModel.uiState.value.canSaveEntry)
        }
    }

    @Test
    fun `Text change event updates text for empty text`() {
        val text = ""
        viewModel.handleEvent(ComposeEvent.TextChanged(text)).also {
            assertEquals(text, viewModel.uiState.value.entry.text)
            assertFalse(viewModel.uiState.value.canSaveEntry)
        }
    }

    @Test
    fun `Error dismissed`() {
        viewModel._uiState.value = ComposerState(
            error = randomString()
        )

        viewModel.handleEvent(ComposeEvent.DismissError).also {
            assertNull(viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Close composer`() = runTest {
        viewModel.composerSideEffects.test {
            viewModel.handleEvent(ComposeEvent.CloseComposer).also {
                assertEquals(expectMostRecentItem(), ComposerSideEffect.CloseComposer)
            }
        }
    }

    @Test
    fun `Entry saved and composer closed`() = runTest {
        val result = EntryDataFactory.makeSaveEntryResult()

        viewModel._uiState.value = ComposerState(
            entry = EntryDataFactory.makeEntry()
        )
        stubSaveEntry(result)
        stubUserId(randomString())

        viewModel.composerSideEffects.test {
            viewModel.handleEvent(ComposeEvent.SaveEntry(randomString())).also {
                assertEquals(expectMostRecentItem(), ComposerSideEffect.CloseComposer)
            }
        }
    }

    @Test
    fun `Save entry passes expected data`() {
        val entry = EntryDataFactory.makeEntry(id = randomString())
        val time = randomString()
        val userId = randomString()

        viewModel._uiState.value = ComposerState(
            entry = entry
        )
        stubUserId(userId)

        viewModel.handleEvent(ComposeEvent.SaveEntry(time)).also {
            verifySuspend {
                mockSaveEntry.run(
                    SaveEntry.Params.forEntry(
                        JournalEntry(
                            id = entry.id,
                            userId = userId,
                            text = entry.text,
                            createdAt = time,
                            status = Status.PUBLISHED
                        )
                    )
                )
            }
        }
    }

    @Test
    fun `Save entry fails and shows error`() = runTest {
        val result = EntryDataFactory.makeSaveEntryResult(success = false)
        viewModel._uiState.value = ComposerState(
            entry = EntryDataFactory.makeEntry()
        )

        stubSaveEntry(result)
        stubUserId(randomString())

        viewModel.handleEvent(ComposeEvent.SaveEntry(randomString())).also {
            assertEquals(ResourceState.IDLE, viewModel.uiState.value.state)
            assertEquals(result.message, viewModel.uiState.value.error)
            assertTrue(viewModel.uiState.value.canSaveEntry)
        }
    }

    @Test
    fun `Save entry throws exception and shows error`() {
        val exception = RuntimeException(randomString())

        viewModel._uiState.value = ComposerState(
            entry = EntryDataFactory.makeEntry()
        )

        stubSaveEntry(exception)
        stubUserId(randomString())

        viewModel.handleEvent(ComposeEvent.SaveEntry(randomString())).also {
            assertEquals(ResourceState.IDLE, viewModel.uiState.value.state)
            assertEquals(exception.message, viewModel.uiState.value.error)
            assertTrue(viewModel.uiState.value.canSaveEntry)
        }
    }

    private fun stubSaveEntry(result: SaveEntryResult) {
        everySuspend {
            mockSaveEntry.run(
                any()
            )
        } returns result
    }

    private fun stubSaveEntry(throwable: Throwable) {
        everySuspend {
            mockSaveEntry.run(
                any()
            )
        } throws throwable
    }

    private fun stubUserId(userId: String) {
        every {
            mockPreferencesRepository.userId
        } returns userId
    }
}
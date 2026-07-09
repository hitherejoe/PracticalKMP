package academy.droid.jrnl.common.feed

import academy.droid.firebase.documents.model.DeleteDocumentResult
import academy.droid.firebase.documents.model.create.WriteDocumentResult
import academy.droid.firebase.documents.model.documents.DocumentsResult
import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.TokenResponse
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.database.CachedEntry
import academy.droid.jrnl.common.database.JournalCache
import academy.droid.jrnl.common.database.fromCached
import academy.droid.jrnl.common.database.toCached
import academy.droid.jrnl.common.feed.factory.DocumentsDataFactory
import academy.droid.jrnl.common.feed.factory.TokenResponseFactory
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import academy.droid.jrnl.common.feed.model.response.EntriesResponse
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult
import academy.droid.jrnl.common.preferences.PreferencesRepository
import dev.mokkery.answering.returns
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FeedDataRepositoryTest {

    private val documentsRepository = mock<academy.droid.firebase.documents.DocumentsRepository>()
    private val authenticationRepository = mock<AuthenticationRepository>()
    private val preferencesRepository = mock<PreferencesRepository>()
    private val database = mock<JournalCache>()
    private val mockEntriesDao = mock<MockEntriesDao>()

    private val repository = FeedDataRepository(
        documentsRepository, authenticationRepository, preferencesRepository, database
    )

    @Test
    fun `Entries loaded`() = runTest {
        stubSaveAll()
        stubValidateToken()
        stubAccessToken(DataFactory.randomString())
        stubUserId()

        val mockResult = DocumentsDataFactory.makeDocumentsResult()
        stubGetDocuments(mockResult)

        repository.entries().also {
            assertTrue(it.success)
            assertNull(it.error)
            assertEquals(
                mockResult.documents?.map { document -> JournalEntry.fromModel(document) },
                it.items
            )
        }
    }

    @Test
    fun `Entries load validates token`() = runTest {
        stubSaveAll()
        stubValidateToken()
        stubAccessToken(DataFactory.randomString())
        stubUserId()
        stubGetDocuments()

        repository.entries().also {
            verifySuspend {
                authenticationRepository.validateToken(any())
            }
        }
    }

    @Test
    fun `Entries deletes all existing ones when fetching`() = runTest {
        stubSaveAll()
        stubValidateToken()
        stubAccessToken(DataFactory.randomString())
        stubUserId()
        stubGetDocuments()

        repository.entries().also {
            verifySuspend {
                mockEntriesDao.deleteAll()
            }
        }
    }

    @Test
    fun `Entries saves new entries`() = runTest {
        stubSaveAll()
        stubValidateToken()
        stubAccessToken(DataFactory.randomString())
        stubUserId()
        val result = DocumentsDataFactory.makeDocumentsResult()
        stubGetDocuments(result)

        repository.entries().also {
            verifySuspend {
                mockEntriesDao.saveAll(
                    result.documents!!
                        .map { document -> JournalEntry.fromModel(document) }
                        .map {
                            CachedEntry(
                                id = it.id!!,
                                userId = it.userId,
                                text = it.text,
                                createdAt = it.createdAt
                            )
                        }
                )
            }
        }
    }

    @Test
    fun `Entries returns failure when no access token exists`() = runTest {
        stubAccessToken(null)
        stubValidateToken()
        repository.entries().also {
            assertEquals(EntriesResponse(success = false), it)
        }
    }

    @Test
    fun `Entry deleted`() = runTest {
        stubDeleteSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()
        stubDeleteDocument()

        repository.deleteEntry(DataFactory.randomString()).also {
            verifySuspend {
                documentsRepository.deleteDocument(
                    any(),
                    any()
                )
            }
        }
    }

    @Test
    fun `Delete entry success returns result`() = runTest {
        stubDeleteSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()
        stubDeleteDocument()

        repository.deleteEntry(DataFactory.randomString()).also {
            assertTrue(it.success)
        }
    }

    @Test
    fun `Delete entry failure returns result`() = runTest {
        stubDeleteSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()
        stubDeleteDocument(DocumentsDataFactory.makeDeleteDocumentResult(success = false))

        repository.deleteEntry(DataFactory.randomString()).also {
            assertFalse(it.success)
        }
    }


    @Test
    fun `Delete entry validates token`() = runTest {
        stubDeleteSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()
        stubDeleteDocument()

        repository.deleteEntry(DataFactory.randomString()).also {
            verifySuspend {
                authenticationRepository.validateToken(any())
            }
        }
    }

    @Test
    fun `Delete entry returns failure when no access token exists`() = runTest {
        stubAccessToken(null)
        stubValidateToken()
        repository.deleteEntry(DataFactory.randomString()).also {
            assertEquals(DeleteEntryResult(success = false), it)
        }
    }

    @Test
    fun `Load entry returns data`() = runTest {
        val cachedEntry = EntryDataFactory.makeCachedEntry()
        stubGetEntry(cachedEntry)

        stubAccessToken(DataFactory.randomString())
        stubValidateToken()

        repository.loadEntry(DataFactory.randomString()).also {
            assertEquals(EntryResponse(item = cachedEntry.fromCached()), it)
        }
    }

    @Test
    fun `Entry saved`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()
        stubSaveDocument(DocumentsDataFactory.makeWriteDocumentResult())

        repository.saveEntry(EntryDataFactory.makeEntry()).also {
            verifySuspend {
                documentsRepository.saveDocument(
                    any(),
                    any()
                )
            }
        }
    }

    @Test
    fun `Entry updated`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()
        stubUpdateDocument(DocumentsDataFactory.makeWriteDocumentResult())

        repository.saveEntry(EntryDataFactory.makeEntry(DataFactory.randomString())).also {
            verifySuspend {
                documentsRepository.updateDocument(
                    any(),
                    any(),
                    any()
                )
            }
        }
    }

    @Test
    fun `Save entry updates cache`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()

        val result = DocumentsDataFactory.makeWriteDocumentResult()
        stubSaveDocument(result)

        repository.saveEntry(EntryDataFactory.makeEntry()).also {
            verifySuspend {
                mockEntriesDao.save(
                    result.fields!!.toCached()
                )
            }
        }
    }

    @Test
    fun `Update entry updates cache`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()

        val result = DocumentsDataFactory.makeWriteDocumentResult()
        stubUpdateDocument(result)

        repository.saveEntry(EntryDataFactory.makeEntry(DataFactory.randomString())).also {
            verifySuspend {
                mockEntriesDao.save(
                    result.fields!!.toCached()
                )
            }
        }
    }

    @Test
    fun `Entry fails to save and returns error`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()

        val result = DocumentsDataFactory.makeWriteDocumentResultForError()
        stubSaveDocument(result)

        repository.saveEntry(EntryDataFactory.makeEntry()).also {
            assertEquals(SaveEntryResult(success = false), it)
        }
    }

    @Test
    fun `Entry fails to update and returns error`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()

        val result = DocumentsDataFactory.makeWriteDocumentResultForError()
        stubUpdateDocument(result)

        repository.saveEntry(EntryDataFactory.makeEntry(DataFactory.randomString())).also {
            assertEquals(SaveEntryResult(success = false), it)
        }
    }

    @Test
    fun `Save entry validates token`() = runTest {
        stubSaveSingle()
        stubAccessToken(DataFactory.randomString())
        stubValidateToken()

        val result = DocumentsDataFactory.makeWriteDocumentResultForError()
        stubSaveDocument(result)

        repository.saveEntry(EntryDataFactory.makeEntry()).also {
            verifySuspend {
                authenticationRepository.validateToken(any())
            }
        }
    }

    @Test
    fun `Save entry returns failure when no access token exists`() = runTest {
        stubAccessToken(null)

        repository.saveEntry(EntryDataFactory.makeEntry()).also {
            assertEquals(SaveEntryResult(success = false), it)
        }
    }

    private fun stubSaveDocument(result: WriteDocumentResult = DocumentsDataFactory.makeWriteDocumentResult()) {
        everySuspend {
            documentsRepository.saveDocument(
                any(),
                any()
            )
        } returns result
    }

    private fun stubUpdateDocument(result: WriteDocumentResult = DocumentsDataFactory.makeWriteDocumentResult()) {
        everySuspend {
            documentsRepository.updateDocument(
                any(),
                any(),
                any()
            )
        } returns result
    }

    private fun stubDeleteDocument(result: DeleteDocumentResult = DocumentsDataFactory.makeDeleteDocumentResult()) {
        everySuspend {
            documentsRepository.deleteDocument(
                any(),
                any()
            )
        } returns result
    }

    private fun stubAccessToken(token: String? = DataFactory.randomString()) {
        every {
            preferencesRepository.accessToken
        } returns MutableStateFlow(token)
    }

    private fun stubValidateToken(response: TokenResponse = TokenResponseFactory.makeTokenResponse()) {
        everySuspend {
            authenticationRepository.validateToken()
        } returns response
    }

    private fun stubUserId(id: String = DataFactory.randomString()) {
        every {
            preferencesRepository.userId
        } returns id
    }

    private fun stubGetDocuments(result: DocumentsResult = DocumentsDataFactory.makeDocumentsResult()) {
        everySuspend {
            documentsRepository.getDocuments(any(), any())
        } returns result
    }

    private fun stubEntriesDao() {
        every {
            database.entriesDao()
        } returns mockEntriesDao
    }

    private fun stubSaveAll() {
        stubEntriesDao()
        everySuspend {
            mockEntriesDao.deleteAll()
        } returns Unit

        everySuspend {
            mockEntriesDao.saveAll(any())
        } returns Unit
    }

    private fun stubSaveSingle() {
        stubEntriesDao()
        everySuspend {
            mockEntriesDao.save(any())
        } returns Unit
    }

    private fun stubDeleteSingle() {
        stubEntriesDao()
        everySuspend {
            mockEntriesDao.delete(any())
        } returns Unit
    }

    private fun stubGetEntry(entry: CachedEntry) {
        stubEntriesDao()
        everySuspend {
            mockEntriesDao.entry(any())
        } returns entry
    }
}
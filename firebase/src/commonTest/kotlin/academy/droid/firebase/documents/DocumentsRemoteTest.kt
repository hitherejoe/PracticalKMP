package academy.droid.firebase.documents

import academy.droid.firebase.authentication.DataFactory
import academy.droid.firebase.authentication.model.DeleteAccountResultMockErrorResponse
import academy.droid.firebase.authentication.model.DeleteAccountResultMockResponse
import academy.droid.firebase.authentication.model.SignUpResultMockErrorResponse
import academy.droid.firebase.authentication.model.SignUpResultMockResponse
import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.firebase.authentication.model.TokenResultMockErrorResponse
import academy.droid.firebase.authentication.model.TokenResultMockSuccessResponse
import academy.droid.firebase.authentication.model.UpdateResultMockErrorResponse
import academy.droid.firebase.authentication.model.UpdateResultMockResponse
import academy.droid.firebase.documents.model.GetDocumentsResultMockErrorResponse
import academy.droid.firebase.documents.model.GetDocumentsResultMockResponse
import academy.droid.firebase.documents.model.GetEmptyDocumentsResultMockResponse
import academy.droid.firebase.documents.model.SaveDocumentResultMockErrorResponse
import academy.droid.firebase.documents.model.SaveDocumentResultMockResponse
import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.firebase.documents.model.create.WriteDocumentResult
import academy.droid.firebase.documents.model.document.DocumentModel
import academy.droid.firebase.documents.model.document.FieldValue
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import kotlin.test.Test
import io.ktor.http.*
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlin.test.*

class DocumentsRemoteTest {

    private val responseHeaders =
        headersOf("Content-Type" to listOf(ContentType.Application.Json.toString()))
    private lateinit var client: HttpClient
    private lateinit var apiMock: DocumentsRepository

    private fun mockResponse(
        documentResult: String = GetDocumentsResultMockResponse(),
        saveDocumentResult: String = SaveDocumentResultMockResponse(),
        updateDocumentResult: String? = null,
        deleteDocumentResult: String? = null,
        documentId: String? = null
    ) {
        client = HttpClient(MockEngine) {
            engine {
                addHandler { request ->
                    if (request.url.encodedPath.endsWith("runQuery")) {
                        respond(documentResult, HttpStatusCode.OK, responseHeaders)
                    } else if (request.url.encodedPath.endsWith("entries")) {
                        respond(saveDocumentResult, HttpStatusCode.OK, responseHeaders)
                    } else if (updateDocumentResult != null && request.url.encodedPath.endsWith(
                            documentId!!
                        )
                    ) {
                        respond(updateDocumentResult, HttpStatusCode.OK, responseHeaders)
                    } else if (deleteDocumentResult != null && request.url.encodedPath.endsWith(
                            documentId!!
                        )
                    ) {
                        respond(deleteDocumentResult, HttpStatusCode.OK, responseHeaders)
                    } else {
                        error("Unhandled ${request.url.encodedPath}")
                    }
                }
            }
        }
        apiMock = DocumentsRemote("test-project", client.engine)
    }

    @Test
    fun `Get documents returns result`() = runTest {
        val response = GetDocumentsResultMockResponse()
        mockResponse(documentResult = response)
        apiMock.getDocuments(
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<List<DocumentModel>>(response).also {
                assertEquals(it, result.documents)
            }
            assertNull(result.error)
            assertTrue(result.success)
        }
    }

    @Test
    fun `Get documents returns result for empty list`() = runTest {
        mockResponse(documentResult = GetEmptyDocumentsResultMockResponse())
        apiMock.getDocuments(
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { response ->
            assertNotNull(response.documents)
            assertTrue(response.documents.isEmpty())
            assertNull(response.error)
            assertTrue(response.success)
        }
    }

    @Test
    fun `Get documents returns result for error`() = runTest {
        mockResponse(documentResult = GetDocumentsResultMockErrorResponse())
        apiMock.getDocuments(
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { response ->
            assertNull(response.documents)
            assertNotNull(response.error)
            assertFalse(response.success)
        }
    }

    @Test
    fun `Save document returns result`() = runTest {
        val response = SaveDocumentResultMockResponse()
        mockResponse(saveDocumentResult = response)
        apiMock.saveDocument(
            DataFactory.randomString(),
            WriteDocumentModel(
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                )
            )
        ).also { result ->
            Json.decodeFromString<WriteDocumentResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Save document returns error`() = runTest {
        val response = SaveDocumentResultMockErrorResponse()
        mockResponse(saveDocumentResult = response)
        apiMock.saveDocument(
            DataFactory.randomString(),
            WriteDocumentModel(
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                )
            )
        ).also { result ->
            Json.decodeFromString<WriteDocumentResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Update document returns result`() = runTest {
        val documentId = DataFactory.randomString()
        val response = SaveDocumentResultMockResponse()
        mockResponse(
            updateDocumentResult = response,
            documentId = documentId
        )
        apiMock.updateDocument(
            DataFactory.randomString(),
            WriteDocumentModel(
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                )
            ),
            documentId
        ).also { result ->
            Json.decodeFromString<WriteDocumentResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Update document returns error`() = runTest {
        val documentId = DataFactory.randomString()
        val response = SaveDocumentResultMockErrorResponse()
        mockResponse(
            updateDocumentResult = response,
            documentId = documentId
        )
        apiMock.updateDocument(
            DataFactory.randomString(),
            WriteDocumentModel(
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                ),
                FieldValue(
                    DataFactory.randomString(),
                    DataFactory.randomString()
                )
            ),
            documentId
        ).also { result ->
            Json.decodeFromString<WriteDocumentResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Delete document returns result`() = runTest {
        val documentId = DataFactory.randomString()
        mockResponse(deleteDocumentResult = UpdateResultMockResponse(), documentId = documentId)
        apiMock.deleteDocument(
            DataFactory.randomString(),
            documentId
        ).also { response ->
            assertTrue(response.success)
            assertNull(response.error)
        }
    }

    @Test
    fun `Delete document returns error`() = runTest {
        val documentId = DataFactory.randomString()
        mockResponse(deleteDocumentResult = null, documentId = documentId)
        apiMock.deleteDocument(
            DataFactory.randomString(),
            documentId
        ).also { response ->
            assertFalse(response.success)
            assertNotNull(response.error)
        }
    }
}
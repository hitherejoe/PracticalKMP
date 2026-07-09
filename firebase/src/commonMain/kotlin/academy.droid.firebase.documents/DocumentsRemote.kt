package academy.droid.firebase.documents

import academy.droid.firebase.documents.model.create.WriteDocumentRequest
import academy.droid.firebase.documents.model.DeleteDocumentResult
import academy.droid.firebase.documents.model.document.DocumentModel
import academy.droid.firebase.documents.model.documents.DocumentsResult
import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.firebase.documents.model.create.WriteDocumentResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.ContentType.Application.FormUrlEncoded
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class DocumentsRemote(
    projectId: String,
    client: HttpClientEngine = HttpClient().engine
) : DocumentsRepository {

    constructor(projectId: String) : this(projectId, HttpClient().engine)

    private val client =
        HttpClient(client) {
            install(ContentNegotiation) {
                json(
                    Json { ignoreUnknownKeys = true }
                )
            }
        }

    private val firebaseRoot = "https://firestore.googleapis.com/v1/"
    private val documentsBase = firebaseRoot + "projects/$projectId/databases/(default)/documents"

    override suspend fun getDocuments(
        accessToken: String,
        owner: String
    ): DocumentsResult {
        return try {
            val result =
                client.post("$documentsBase:runQuery") {
                    bearerAuth(accessToken)
                    contentType(ContentType.Application.Json)
                    setBody(Json.encodeToString(buildDocumentsQuery(owner)))
                }
            val models = result.body<List<DocumentModel>>()
            DocumentsResult(documents = models.filter { it.document != null })
        } catch (e: Exception) {
            DocumentsResult(error = e.message, success = false)
        }
    }

    override suspend fun saveDocument(
        accessToken: String,
        entry: WriteDocumentModel
    ): WriteDocumentResult {
        return try {
            return client.post("$documentsBase/entries") {
                contentType(ContentType.Application.Json)
                bearerAuth(accessToken)
                setBody(WriteDocumentRequest(entry))
            }.body()
        } catch (e: Exception) {
            WriteDocumentResult(error = e.message)
        }
    }

    override suspend fun updateDocument(
        accessToken: String,
        entry: WriteDocumentModel,
        id: String
    ): WriteDocumentResult {
        return try {
            return client.patch("$firebaseRoot$id") {
                contentType(ContentType.Application.Json)
                bearerAuth(accessToken)
                setBody(WriteDocumentRequest(entry))
            }.body()
        } catch (e: Exception) {
            WriteDocumentResult(error = e.message)
        }
    }

    override suspend fun deleteDocument(accessToken: String, id: String): DeleteDocumentResult {
        return try {
            val result =
                client.delete("$firebaseRoot$id") {
                    contentType(FormUrlEncoded)
                    bearerAuth(accessToken)
                }
            return DeleteDocumentResult(success = result.status.value == 200)
        } catch (e: Exception) {
            DeleteDocumentResult(error = e.message)
        }
    }
}

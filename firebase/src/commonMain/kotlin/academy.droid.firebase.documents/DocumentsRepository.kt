package academy.droid.firebase.documents

import academy.droid.firebase.documents.model.DeleteDocumentResult
import academy.droid.firebase.documents.model.documents.DocumentsResult
import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.firebase.documents.model.create.WriteDocumentResult

interface DocumentsRepository {

    suspend fun getDocuments(accessToken: String, owner: String): DocumentsResult
    suspend fun saveDocument(accessToken: String, entry: WriteDocumentModel): WriteDocumentResult
    suspend fun updateDocument(accessToken: String, entry: WriteDocumentModel, id: String): WriteDocumentResult
    suspend fun deleteDocument(accessToken: String, id: String): DeleteDocumentResult

}
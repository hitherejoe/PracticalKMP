package academy.droid.firebase.documents.model.documents

import academy.droid.firebase.documents.model.document.DocumentModel
import kotlinx.serialization.Serializable

@Serializable
data class DocumentsResult(
    val documents: List<DocumentModel>? = null,
    val success: Boolean = true,
    val error: String? = null
)
package academy.droid.firebase.documents.model.document

import kotlinx.serialization.Serializable

@Serializable
data class DocumentModel(
    val readTime: String? = null,
    val document: DocumentInformation? = null
)
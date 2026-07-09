package academy.droid.firebase.documents.model.create

import kotlinx.serialization.Serializable

@Serializable
data class WriteDocumentResult(
    val fields: WriteDocumentModel? = null,
    val error: String? = null
)
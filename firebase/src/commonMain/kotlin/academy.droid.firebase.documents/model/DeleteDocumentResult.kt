package academy.droid.firebase.documents.model

import kotlinx.serialization.Serializable

@Serializable
data class DeleteDocumentResult(
    val success: Boolean = false,
    val error: String? = null
)
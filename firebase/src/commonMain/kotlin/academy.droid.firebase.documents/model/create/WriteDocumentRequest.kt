package academy.droid.firebase.documents.model.create

import kotlinx.serialization.Serializable

@Serializable
data class WriteDocumentRequest(
    val fields: WriteDocumentModel
)
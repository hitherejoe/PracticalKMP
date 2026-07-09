package academy.droid.firebase.documents.model.create

import academy.droid.firebase.documents.model.document.FieldValue
import kotlinx.serialization.Serializable

@Serializable
data class WriteDocumentModel(
    val text: FieldValue,
    val owner: FieldValue? = null,
    val createdAt: FieldValue,
    val status: FieldValue
)
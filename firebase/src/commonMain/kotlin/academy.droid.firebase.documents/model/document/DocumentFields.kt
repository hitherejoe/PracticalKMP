package academy.droid.firebase.documents.model.document

import kotlinx.serialization.Serializable

@Serializable
data class DocumentFields(
    val text: FieldValue,
    val owner: FieldValue,
    val createdAt: FieldValue,
    val status: FieldValue
)

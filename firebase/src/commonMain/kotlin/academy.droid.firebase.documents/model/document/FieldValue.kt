package academy.droid.firebase.documents.model.document

import kotlinx.serialization.Serializable

@Serializable
data class FieldValue(
    val stringValue: String? = null,
    val timestampValue: String? = null
)
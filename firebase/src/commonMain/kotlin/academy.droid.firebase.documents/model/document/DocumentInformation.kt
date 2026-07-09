package academy.droid.firebase.documents.model.document

import kotlinx.serialization.Serializable

@Serializable
data class DocumentInformation(
    val name: String,
    val fields: DocumentFields
)

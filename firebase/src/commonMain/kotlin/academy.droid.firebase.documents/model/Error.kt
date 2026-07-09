package academy.droid.firebase.documents.model

import kotlinx.serialization.Serializable

@Serializable
data class Error(
    val message: String,
    val status: String,
)
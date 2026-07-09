package academy.droid.firebase.authentication.model

import kotlinx.serialization.Serializable

@Serializable
data class Error(
    val message: String
)
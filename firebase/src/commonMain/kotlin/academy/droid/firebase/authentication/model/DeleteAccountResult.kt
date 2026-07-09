package academy.droid.firebase.authentication.model

import kotlinx.serialization.Serializable

@Serializable
data class DeleteAccountResult(
    val success: Boolean = false,
    val error: Error? = null
)
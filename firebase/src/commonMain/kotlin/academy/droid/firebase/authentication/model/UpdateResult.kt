package academy.droid.firebase.authentication.model

import kotlinx.serialization.Serializable

@Serializable
data class UpdateResult(
    val idToken: String? = null,
    val refreshToken: String? = null,
    val expiresIn: String? = null,
    val error: Error? = null
)
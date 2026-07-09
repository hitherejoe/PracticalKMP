package academy.droid.firebase.authentication.model

import kotlinx.serialization.Serializable

@Serializable
data class AuthenticationResult(
    val kind: String? = null,
    val idToken: String? = null,
    val email: String? = null,
    val refreshToken: String? = null,
    val expiresIn: String? = null,
    val localId: String? = null,
    val error: Error? = null
)
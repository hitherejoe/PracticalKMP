package academy.droid.firebase.authentication.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TokenResult(
    @SerialName("id_token")
    val id_token: String? = null,
    @SerialName("refresh_token")
    val refresh_token: String? = null,
    @SerialName("expires_in")
    val expires_in: String? = null,
    val error: Error? = null
)
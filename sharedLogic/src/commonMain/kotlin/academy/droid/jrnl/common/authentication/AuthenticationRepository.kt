package academy.droid.jrnl.common.authentication

import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import academy.droid.jrnl.common.authentication.model.response.TokenResponse
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse
import kotlin.time.Clock

interface AuthenticationRepository {

    suspend fun validateToken(currentTime: Long = Clock.System.now().epochSeconds): TokenResponse

    suspend fun signUp(email: String, password: String): AuthenticationResponse

    suspend fun signIn(email: String, password: String): AuthenticationResponse

    suspend fun updateEmail(email: String): UpdateResponse

    suspend fun updatePassword(password: String): UpdateResponse

}
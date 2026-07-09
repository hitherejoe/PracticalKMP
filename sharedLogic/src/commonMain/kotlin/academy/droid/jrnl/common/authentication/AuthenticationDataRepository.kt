package academy.droid.jrnl.common.authentication

import academy.droid.firebase.authentication.FirebaseAuthenticationRepository
import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.jrnl.common.BuildKonfig
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import academy.droid.jrnl.common.authentication.model.ErrorType
import academy.droid.jrnl.common.authentication.model.response.TokenResponse
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse
import academy.droid.jrnl.common.authentication.model.response.fromRemote
import academy.droid.jrnl.common.preferences.PreferencesRepository
import kotlin.time.Clock

class AuthenticationDataRepository(
    private val authenticationRepository: FirebaseAuthenticationRepository,
    private val preferencesRepository: PreferencesRepository
) : AuthenticationRepository {

    override suspend fun signUp(
        email: String,
        password: String
    ): AuthenticationResponse {
        return authenticate {
            authenticationRepository.signUp(BuildKonfig.API_KEY, email, password)
        }
    }

    override suspend fun signIn(
        email: String,
        password: String
    ): AuthenticationResponse {
        return authenticate {
            authenticationRepository.signIn(BuildKonfig.API_KEY, email, password)
        }
    }

    override suspend fun updateEmail(email: String): UpdateResponse {
        return try {
            authenticationRepository.updateEmail(
                BuildKonfig.API_KEY,
                preferencesRepository.userId!!,
                email
            ).fromRemote()
        } catch (e: Exception) {
            UpdateResponse(error = ErrorType.DEFAULT_ERROR)
        }
    }

    override suspend fun updatePassword(password: String): UpdateResponse {
        return try {
            authenticationRepository.updatePassword(
                BuildKonfig.API_KEY,
                preferencesRepository.userId!!,
                password
            ).fromRemote()
        } catch (e: Exception) {
            UpdateResponse(error = ErrorType.DEFAULT_ERROR)
        }
    }

    override suspend fun validateToken(currentTime: Long): TokenResponse {
        if (currentTime > preferencesRepository.expiry) {
            val result = authenticationRepository.refreshToken(
                BuildKonfig.API_KEY,
                preferencesRepository.refreshToken!!
            )
            preferencesRepository.setAccessToken(result.id_token)
            preferencesRepository.refreshToken = result.refresh_token
            preferencesRepository.expiry =
                Clock.System.now().epochSeconds + result.expires_in!!.toLong()
            return result.fromRemote()
        }
        return TokenResponse()
    }

    private suspend fun authenticate(
        authenticate: suspend () -> AuthenticationResult
    ): AuthenticationResponse {
        return try {
            val result = authenticate()
            if (result.error == null) {
                preferencesRepository.setAccessToken(result.idToken)
                preferencesRepository.emailAddress = result.email
                preferencesRepository.userId = result.localId
                preferencesRepository.refreshToken = result.refreshToken
                preferencesRepository.expiry =
                    Clock.System.now().epochSeconds + result.expiresIn!!.toLong()
            }
            result.fromRemote()
        } catch (e: Exception) {
            AuthenticationResponse(error = ErrorType.DEFAULT_ERROR)
        }
    }
}

package academy.droid.firebase.authentication

import academy.droid.firebase.authentication.model.DeleteAccountResult
import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.firebase.authentication.model.UpdateResult

interface FirebaseAuthenticationRepository {

    suspend fun refreshToken(apiKey: String, refreshToken: String): TokenResult
    suspend fun signUp(apiKey: String, email: String, password: String): AuthenticationResult
    suspend fun signIn(apiKey: String, email: String, password: String): AuthenticationResult
    suspend fun updateEmail(apiKey: String, idToken: String, email: String): UpdateResult
    suspend fun updatePassword(apiKey: String, idToken: String, password: String): UpdateResult
    suspend fun deleteAccount(apiKey: String, idToken: String): DeleteAccountResult

}
package academy.droid.firebase.authentication

import academy.droid.firebase.authentication.model.DeleteAccountResult
import academy.droid.firebase.authentication.model.Error
import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.firebase.authentication.model.UpdateResult
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.*
import io.ktor.client.request.forms.FormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.http.ContentType.Application.FormUrlEncoded
import io.ktor.http.Parameters
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class AuthenticationRemote(
    client: HttpClientEngine = HttpClient().engine
) : FirebaseAuthenticationRepository {

    constructor() : this(HttpClient().engine)

    private val client = HttpClient(client) {
        install(ContentNegotiation) {
            json(
                Json { ignoreUnknownKeys = true }
            )
        }
    }

    private val authenticationBase = "https://identitytoolkit.googleapis.com/v1/accounts"
    private val refreshBase = "https://securetoken.googleapis.com/v1/token"

    override suspend fun refreshToken(apiKey: String, refreshToken: String): TokenResult {
        return try {
            client.post(refreshBase) {
                contentType(FormUrlEncoded)
                url { parameters.append("key", apiKey) }
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("grant_type", "refresh_token")
                            append("refresh_token", refreshToken)
                        })
                )
            }.body()
        } catch (e: Exception) {
            TokenResult()
        }
    }

    override suspend fun signUp(
        apiKey: String,
        email: String,
        password: String
    ): AuthenticationResult {
        return try {
            client.post("$authenticationBase:signUp") {
                contentType(FormUrlEncoded)
                url { parameters.append("key", apiKey) }
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("email", email)
                            append("password", password)
                            append("returnSecureToken", "true")
                        })
                )
            }.body()
        } catch (e: Exception) {
            AuthenticationResult()
        }
    }

    override suspend fun signIn(
        apiKey: String,
        email: String,
        password: String
    ): AuthenticationResult {
        return try {
            client.post("$authenticationBase:signInWithPassword") {
                contentType(FormUrlEncoded)
                url { parameters.append("key", apiKey) }
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("email", email)
                            append("password", password)
                            append("returnSecureToken", "true")
                        })
                )
            }.body()
        } catch (e: Exception) {
            AuthenticationResult()
        }
    }

    override suspend fun updateEmail(
        apiKey: String,
        idToken: String,
        email: String
    ): UpdateResult {
        return try {
            client.post("$authenticationBase:update") {
                contentType(FormUrlEncoded)
                url { parameters.append("key", apiKey) }
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("idToken", idToken)
                            append("email", email)
                            append("returnSecureToken", "true")
                        })
                )
            }.body()
        } catch (e: Exception) {
            UpdateResult()
        }
    }

    override suspend fun updatePassword(
        apiKey: String,
        idToken: String,
        password: String
    ): UpdateResult {
        return try {
            client.post("$authenticationBase:update") {
                contentType(FormUrlEncoded)
                url { parameters.append("key", apiKey) }
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("idToken", idToken)
                            append("password", password)
                            append("returnSecureToken", "true")
                        })
                )
            }.body()
        } catch (e: Exception) {
            UpdateResult()
        }
    }

    override suspend fun deleteAccount(
        apiKey: String,
        idToken: String
    ): DeleteAccountResult {
        return try {
            val result = client.post("$authenticationBase:delete") {
                contentType(FormUrlEncoded)
                url { parameters.append("key", apiKey) }
                setBody(
                    FormDataContent(
                        Parameters.build {
                            append("idToken", idToken)
                        })
                )
            }
            DeleteAccountResult(success = result.status.value == 200)
        } catch (e: Exception) {
            DeleteAccountResult(error = Error(message = e.message ?: ""))
        }
    }
}

package academy.droid.firebase.authentication

import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.firebase.authentication.model.DeleteAccountResult
import academy.droid.firebase.authentication.model.DeleteAccountResultMockErrorResponse
import academy.droid.firebase.authentication.model.DeleteAccountResultMockResponse
import academy.droid.firebase.authentication.model.SignUpResultMockErrorResponse
import academy.droid.firebase.authentication.model.SignUpResultMockResponse
import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.firebase.authentication.model.TokenResultMockErrorResponse
import academy.droid.firebase.authentication.model.TokenResultMockSuccessResponse
import academy.droid.firebase.authentication.model.UpdateResult
import academy.droid.firebase.authentication.model.UpdateResultMockErrorResponse
import academy.droid.firebase.authentication.model.UpdateResultMockResponse
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import kotlin.test.Test
import io.ktor.http.*
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import kotlin.test.*

class AuthenticationRemoteTest {

    private val responseHeaders =
        headersOf("Content-Type" to listOf(ContentType.Application.Json.toString()))
    private lateinit var client: HttpClient
    private lateinit var apiMock: AuthenticationRemote

    private fun mockResponse(
        tokenResult: String = TokenResultMockSuccessResponse(),
        signInResult: String = SignUpResultMockResponse(),
        signUpResult: String = SignUpResultMockResponse(),
        updateResult: String = UpdateResultMockResponse(),
        deleteAccountResult: String = DeleteAccountResultMockResponse(),
        deleteAccountStatus: HttpStatusCode = HttpStatusCode.OK
    ) {
        client = HttpClient(MockEngine) {
            engine {
                addHandler { request ->
                    if (request.url.encodedPath.endsWith("/token")) {
                        respond(tokenResult, HttpStatusCode.OK, responseHeaders)
                    } else if (request.url.encodedPath.endsWith("signInWithPassword")) {
                        respond(signInResult, HttpStatusCode.OK, responseHeaders)
                    } else if (request.url.encodedPath.endsWith("signUp")) {
                        respond(signUpResult, HttpStatusCode.OK, responseHeaders)
                    } else if (request.url.encodedPath.endsWith("update")) {
                        respond(updateResult, HttpStatusCode.OK, responseHeaders)
                    } else if (request.url.encodedPath.endsWith("delete")) {
                        respond(deleteAccountResult, deleteAccountStatus, responseHeaders)
                    } else {
                        error("Unhandled ${request.url.encodedPath}")
                    }
                }
            }
        }
        apiMock = AuthenticationRemote(client.engine)
    }


    @Test
    fun `Refresh token returns result`() = runTest {
        val response = TokenResultMockSuccessResponse()
        mockResponse(tokenResult = response)
        apiMock.refreshToken(DataFactory.randomString(), DataFactory.randomString())
            .also { result ->
                Json.decodeFromString<TokenResult>(response).also {
                    assertEquals(it, result)
                }
            }
    }

    @Test
    fun `Refresh token fails and returns error`() = runTest {
        val response = TokenResultMockErrorResponse()
        mockResponse(tokenResult = response)
        apiMock.refreshToken(DataFactory.randomString(), DataFactory.randomString())
            .also { result ->
                Json.decodeFromString<TokenResult>(response).also {
                    assertEquals(it, result)
                }
            }
    }


    @Test
    fun `Sign in returns result`() = runTest {
        val response = SignUpResultMockResponse()
        mockResponse(signInResult = response)
        apiMock.signIn(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<AuthenticationResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Sign in fails and returns error`() = runTest {
        val response = SignUpResultMockErrorResponse()
        mockResponse(signInResult = response)
        apiMock.signIn(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<AuthenticationResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Sign up returns result`() = runTest {
        val response = SignUpResultMockResponse()
        mockResponse(signUpResult = response)
        apiMock.signUp(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<AuthenticationResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Sign up fails and returns error`() = runTest {
        val response = SignUpResultMockResponse()
        mockResponse(signUpResult = response)
        apiMock.signUp(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<AuthenticationResult>(response).also {
                assertEquals(it.error, result.error)
            }
        }
    }

    @Test
    fun `Update email returns result`() = runTest {
        val response = UpdateResultMockResponse()
        mockResponse(updateResult = response)
        apiMock.updateEmail(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<UpdateResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Update email fails and returns error`() = runTest {
        val response = UpdateResultMockErrorResponse()
        mockResponse(updateResult = response)
        apiMock.updateEmail(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<UpdateResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Update password returns result`() = runTest {
        val response = UpdateResultMockResponse()
        mockResponse(updateResult = response)
        apiMock.updatePassword(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<UpdateResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Update password fails and returns error`() = runTest {
        val response = UpdateResultMockErrorResponse()
        mockResponse(updateResult = response)
        apiMock.updatePassword(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString()
        ).also { result ->
            Json.decodeFromString<UpdateResult>(response).also {
                assertEquals(it, result)
            }
        }
    }

    @Test
    fun `Delete account returns result`() = runTest {
        mockResponse(deleteAccountResult = DeleteAccountResultMockResponse())
        apiMock.deleteAccount(DataFactory.randomString(), DataFactory.randomString())
            .also { result ->
                assertTrue(result.success)
                assertNull(result.error)
            }
    }

    @Test
    fun `Delete account fails and returns error`() = runTest {
        mockResponse(
            deleteAccountResult = DeleteAccountResultMockErrorResponse(),
            deleteAccountStatus = HttpStatusCode.BadRequest
        )
        apiMock.deleteAccount(DataFactory.randomString(), DataFactory.randomString())
            .also { result ->
                assertFalse(result.success)
            }
    }
}
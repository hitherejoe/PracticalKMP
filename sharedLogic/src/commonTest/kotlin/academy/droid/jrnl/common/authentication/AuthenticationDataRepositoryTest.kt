package academy.droid.jrnl.common.authentication

import academy.droid.firebase.authentication.FirebaseAuthenticationRepository
import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.jrnl.common.BuildKonfig
import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.authentication.model.ErrorType
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import academy.droid.jrnl.common.authentication.model.response.TokenResponse
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse
import academy.droid.jrnl.common.authentication.model.response.fromRemote
import academy.droid.jrnl.common.preferences.PreferencesRepository
import dev.mokkery.answering.calls
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.every
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verify
import dev.mokkery.verify.VerifyMode
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlinx.datetime.Clock
import kotlin.test.Test
import kotlin.test.assertEquals

class AuthenticationDataRepositoryTest {

    private val mockFirebaseAuthenticationRepository = mock<FirebaseAuthenticationRepository>()
    private val mockPreferencesRepository = mock<PreferencesRepository>()
    private val authenticationRepository = AuthenticationDataRepository(
        mockFirebaseAuthenticationRepository,
        mockPreferencesRepository
    )

    @Test
    fun `Sign up calls sign up repository with expected data`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        stubSignUp(AuthenticationDataFactory.makeAuthenticationResponse())

        authenticationRepository.signUp(
            email, password
        ).also {
            verifySuspend {
                mockFirebaseAuthenticationRepository.signUp(
                    BuildKonfig.API_KEY,
                    email,
                    password
                )
            }
        }
    }

    @Test
    fun `Sign up succeeds and saves authentication data`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignUp(response)
        stubAuthentication()

        authenticationRepository.signUp(
            email, password
        ).also {
            verify { savesAuthenticationData(response.data!!) }
        }
    }

    @Test
    fun `Sign up succeeds and returns result`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignUp(response)
        stubAuthentication()

        authenticationRepository.signUp(
            email, password
        ).also { result ->
            assertEquals(response.data!!.fromRemote(), result)
        }
    }

    @Test
    fun `Sign up fails and never saves authentication data`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse(success = false)
        stubSignUp(response)
        stubAuthentication()

        authenticationRepository.signUp(
            email, password
        ).also {
            verify { savesAuthenticationData(response.data!!, VerifyMode.not) }
        }
    }

    @Test
    fun `Sign in calls sign in repository with expected data`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignIn(response)

        authenticationRepository.signIn(
            email, password
        ).also {
            verifySuspend {
                mockFirebaseAuthenticationRepository.signIn(
                    BuildKonfig.API_KEY,
                    email,
                    password
                )
            }
        }
    }

    @Test
    fun `Sign in succeeds and saves authentication data`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignIn(response)
        stubAuthentication()

        authenticationRepository.signIn(
            email, password
        ).also {
            verify { savesAuthenticationData(response.data!!) }
        }
    }

    @Test
    fun `Sign in succeeds and returns result`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignIn(response)
        stubAuthentication()

        authenticationRepository.signIn(
            email, password
        ).also { result ->
            assertEquals(response.data!!.fromRemote(), result)
        }
    }

    @Test
    fun `Sign in fails and never saves authentication data`() = runTest {
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        val response = AuthenticationDataFactory.makeAuthenticationResponse(success = false)
        stubSignIn(response)
        stubAuthentication()

        authenticationRepository.signIn(
            email, password
        ).also {
            verify { savesAuthenticationData(response.data!!, VerifyMode.not) }
        }
    }

    @Test
    fun `Update email calls repository with expected data`() = runTest {
        val email = DataFactory.randomString()
        val userId = DataFactory.randomString()
        stubUserId(userId)

        authenticationRepository.updateEmail(
            email
        ).also {
            verifySuspend {
                mockFirebaseAuthenticationRepository.updateEmail(
                    BuildKonfig.API_KEY, userId, email
                )
            }
        }
    }

    @Test
    fun `Update email returns data`() = runTest {
        val email = DataFactory.randomString()
        val userId = DataFactory.randomString()
        val response = EntryDataFactory.makeUpdateResponse()
        stubUserId(userId)
        stubUpdateEmail(response)

        authenticationRepository.updateEmail(
            email
        ).also { result ->
            assertEquals(response.data!!.fromRemote(), result)
        }
    }

    @Test
    fun `Update email fails and returns error`() = runTest {
        val email = DataFactory.randomString()
        val userId = DataFactory.randomString()
        stubUserId(userId)
        stubUpdateEmail(RuntimeException())

        authenticationRepository.updateEmail(
            email
        ).also { result ->
            assertEquals(UpdateResponse(error = ErrorType.DEFAULT_ERROR), result)
        }
    }

    private fun stubUpdateEmail(response: UpdateResponse) {
        everySuspend {
            mockFirebaseAuthenticationRepository.updateEmail(any(), any(), any())
        } calls { response.data!! }
    }

    private fun stubUpdateEmail(throwable: Throwable) {
        everySuspend {
            mockFirebaseAuthenticationRepository.updateEmail(any(), any(), any())
        } throws throwable
    }

    @Test
    fun `Update password calls repository with expected data`() = runTest {
        val password = DataFactory.randomString()
        val userId = DataFactory.randomString()
        stubUserId(userId)

        authenticationRepository.updatePassword(
            password
        ).also {
            verifySuspend {
                mockFirebaseAuthenticationRepository.updatePassword(
                    BuildKonfig.API_KEY, userId, password
                )
            }
        }
    }

    @Test
    fun `Update password returns data`() = runTest {
        val password = DataFactory.randomString()
        val userId = DataFactory.randomString()
        val response = EntryDataFactory.makeUpdateResponse()
        stubUserId(userId)
        stubUpdatePassword(response)

        authenticationRepository.updatePassword(
            password
        ).also { result ->
            assertEquals(response.data!!.fromRemote(), result)
        }
    }

    @Test
    fun `Update password fails and returns error`() = runTest {
        val password = DataFactory.randomString()
        val userId = DataFactory.randomString()
        stubUserId(userId)
        stubUpdatePassword(RuntimeException())

        authenticationRepository.updatePassword(
            password
        ).also { result ->
            assertEquals(UpdateResponse(error = ErrorType.DEFAULT_ERROR), result)
        }
    }

    private fun stubUpdatePassword(response: UpdateResponse) {
        everySuspend {
            mockFirebaseAuthenticationRepository.updatePassword(any(), any(), any())
        } calls { response.data!! }
    }

    private fun stubUpdatePassword(throwable: Throwable) {
        everySuspend {
            mockFirebaseAuthenticationRepository.updatePassword(any(), any(), any())
        } throws throwable
    }

    @Test
    fun `Validate token never refreshes token when has not expired`() = runTest {
        stubExpiry(1000)

        authenticationRepository.validateToken(
            500
        ).also {
            verifySuspend(VerifyMode.not) {
                mockFirebaseAuthenticationRepository.refreshToken(any(), any())
            }
        }
    }

    @Test
    fun `Validate token returns default data when token has not expired`() = runTest {
        stubExpiry(1000)

        authenticationRepository.validateToken(
            500
        ).also { result ->
            assertEquals(TokenResponse(), result)
        }
    }

    @Test
    fun `Validate token refreshes token when has expired`() = runTest {
        stubExpiry()
        stubAuthentication()

        val refreshToken = DataFactory.randomString()
        stubRefreshTokenPreferences(refreshToken)
        stubRefreshToken(AuthenticationDataFactory.makeTokenResult())

        authenticationRepository.validateToken(
            1000
        ).also { result ->
            verifySuspend {
                mockFirebaseAuthenticationRepository.refreshToken(BuildKonfig.API_KEY, refreshToken)
            }
        }
    }

    @Test
    fun `Validate token saves data after refreshing token`() = runTest {
        stubAuthentication()
        stubExpiry()

        val response = AuthenticationDataFactory.makeTokenResult()
        stubRefreshTokenPreferences()
        stubRefreshToken(response)

        authenticationRepository.validateToken(
            1000
        ).also {
            verify {
                mockPreferencesRepository.setAccessToken(response.id_token)
                mockPreferencesRepository.refreshToken = response.refresh_token
                mockPreferencesRepository.expiry =
                    Clock.System.now().epochSeconds + response.expires_in!!.toLong()
            }
        }
    }

    @Test
    fun `Validate token returns token data`() = runTest {
        stubExpiry()
        stubAuthentication()

        val response = AuthenticationDataFactory.makeTokenResult()
        stubRefreshTokenPreferences()
        stubRefreshToken(response)

        authenticationRepository.validateToken(
            1000
        ).also { result ->
            assertEquals(response.fromRemote(), result)
        }
    }

    private fun stubRefreshTokenPreferences(token: String = DataFactory.randomString()) {
        every {
            mockPreferencesRepository.refreshToken
        } returns token
    }

    private fun stubRefreshToken(response: TokenResult) {
        everySuspend {
            mockFirebaseAuthenticationRepository.refreshToken(any(), any())
        } calls { response }
    }

    private fun stubExpiry(expiry: Long = 500) {
        every {
            mockPreferencesRepository.expiry
        } returns expiry
    }

    private fun stubUserId(userId: String? = DataFactory.randomString()) {
        every {
            mockPreferencesRepository.userId
        } calls { userId ?: DataFactory.randomString() }

    }

    private fun stubAuthentication() {
        every {
            mockPreferencesRepository.setAccessToken(any())
        } calls { DataFactory.randomString() }
        every {
            mockPreferencesRepository.emailAddress = any()
        } calls { DataFactory.randomString() }
        every {
            mockPreferencesRepository.userId = any()
        } calls { DataFactory.randomString() }
        every {
            mockPreferencesRepository.refreshToken = any()
        } calls { DataFactory.randomString() }
        every {
            mockPreferencesRepository.expiry = any()
        } calls { DataFactory.randomString() }
    }

    private fun savesAuthenticationData(
        result: AuthenticationResult,
        mode: VerifyMode = VerifyMode.soft
    ) {
        verify(mode) {
            mockPreferencesRepository.setAccessToken(result.idToken)
            mockPreferencesRepository.emailAddress = result.email
            mockPreferencesRepository.userId = result.localId
            mockPreferencesRepository.refreshToken = result.refreshToken
            mockPreferencesRepository.expiry =
                Clock.System.now().epochSeconds + result.expiresIn!!.toLong()
        }
    }

    private fun stubSignUp(result: AuthenticationResponse = AuthenticationDataFactory.makeAuthenticationResponse()) {
        everySuspend {
            mockFirebaseAuthenticationRepository.signUp(
                any(), any(), any()
            )
        } calls { result.data!! }
    }

    private fun stubSignIn(result: AuthenticationResponse = AuthenticationDataFactory.makeAuthenticationResponse()) {
        everySuspend {
            mockFirebaseAuthenticationRepository.signIn(
                any(), any(), any()
            )
        } calls { result.data!! }
    }
}
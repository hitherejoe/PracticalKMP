package academy.droid.jrnl.common.authentication.interactor

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.authentication.AuthenticationDataFactory
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import dev.mokkery.answering.calls
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SignInTest {

    private val mockAuthenticationRepository = mock<AuthenticationRepository>()
    private val signIn = SignIn(mockAuthenticationRepository)

    @Test
    fun `Expected authentication response returned`() = runTest {
        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignIn(response)

        signIn.run(
            SignIn.Params.forAccount(
                DataFactory.randomString(),
                DataFactory.randomString()
            )
        ).also { result ->
            assertEquals(response, result)
        }
    }

    @Test
    fun `Expected data passed to repository`() = runTest {
        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignIn(response)

        val email = DataFactory.randomString()
        val password = DataFactory.randomString()

        signIn.run(SignIn.Params.forAccount(email, password)).also {
            verifySuspend {
                mockAuthenticationRepository.signIn(email, password)
            }
        }
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                signIn.run(null)
            }
        }
    }

    private fun stubSignIn(response: AuthenticationResponse) {
        everySuspend {
            mockAuthenticationRepository.signIn(any(), any())
        } calls { response }
    }

}
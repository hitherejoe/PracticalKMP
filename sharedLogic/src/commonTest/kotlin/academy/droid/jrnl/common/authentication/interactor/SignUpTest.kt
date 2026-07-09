package academy.droid.jrnl.common.authentication.interactor

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.authentication.AuthenticationDataFactory
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SignUpTest {

    private val mockAuthenticationRepository = mock<AuthenticationRepository>()
    private val signUp = SignUp(mockAuthenticationRepository)

    @Test
    fun `Expected authentication response returned`() = runTest {
        val response = AuthenticationDataFactory.makeAuthenticationResponse()
        stubSignUp(response)

        signUp.run(
            SignUp.Params.forAccount(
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
        val email = DataFactory.randomString()
        val password = DataFactory.randomString()
        stubSignUp(response)

        signUp.run(SignUp.Params.forAccount(email, password)).also {
            verifySuspend {
                mockAuthenticationRepository.signUp(email, password)
            }
        }
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                signUp.run(null)
            }
        }
    }

    private fun stubSignUp(response: AuthenticationResponse) {
        everySuspend {
            mockAuthenticationRepository.signUp(any(), any())
        } returns response
    }
}
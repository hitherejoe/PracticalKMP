@file:OptIn(ExperimentalCoroutinesApi::class)

package academy.droid.jrnl.common.authentication

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.authentication.interactor.SignIn
import academy.droid.jrnl.common.authentication.interactor.SignUp
import academy.droid.jrnl.common.authentication.model.AuthenticationEvent
import academy.droid.jrnl.common.authentication.model.AuthenticationSideEffect
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse
import academy.droid.jrnl.common.authentication.model.state.AuthenticationMode
import academy.droid.jrnl.common.authentication.model.state.AuthenticationState
import academy.droid.jrnl.common.di.AppDispatchers
import app.cash.turbine.test
import dev.mokkery.answering.calls
import dev.mokkery.answering.throws
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class AuthenticationViewModelTest {

    private val mockSignIn = mock<SignIn>()
    private val mockSignUp = mock<SignUp>()
    private var viewModel = AuthenticationViewModel(
        mockSignIn,
        mockSignUp,
        AppDispatchers(
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher()
        )
    )

    @Test
    fun `Sign up succeeds and sends authenticated side effect`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_UP
        )
        stubSignUp(AuthenticationDataFactory.makeAuthenticationResponse())

        viewModel.authSideEffects.test {
            viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
                assertEquals(awaitItem(), AuthenticationSideEffect.Authenticated)
            }
        }
    }

    @Test
    fun `Sign up succeeds and never shows error`() {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_UP
        )
        stubSignUp(AuthenticationDataFactory.makeAuthenticationResponse())

        viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
            assertNull(viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Sign up fails and shows error`() {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_UP
        )
        val result = AuthenticationDataFactory.makeAuthenticationResponse(success = false)
        stubSignUp(result)

        viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
            assertEquals(result.data!!.error!!.message, viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Sign up fails and never sends side effect`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_UP
        )

        val result = AuthenticationDataFactory.makeAuthenticationResponse(success = false)
        stubSignUp(result)

        viewModel.authSideEffects.test {
            viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
                expectNoEvents()
            }
        }
    }

    @Test
    fun `Sign up throws exception and shows error`() {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_UP
        )

        val exception = RuntimeException(DataFactory.randomString())
        stubSignUp(exception)

        viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
            assertEquals(exception.message, viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Sign up throws exception and never sends side effect`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_UP
        )
        stubSignUp(RuntimeException())

        viewModel.authSideEffects.test {
            viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
                expectNoEvents()
            }
        }
    }

    @Test
    fun `Sign in succeeds and sends authenticated side effect`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_IN
        )
        stubSignIn(AuthenticationDataFactory.makeAuthenticationResponse())

        viewModel.authSideEffects.test {
            viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
                assertEquals(awaitItem(), AuthenticationSideEffect.Authenticated)
            }
        }
    }

    @Test
    fun `Sign in succeeds and never shows error`() {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_IN
        )
        stubSignIn(AuthenticationDataFactory.makeAuthenticationResponse())

        viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
            assertNull(viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Sign in fails and shows error`() {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_IN
        )
        val result = AuthenticationDataFactory.makeAuthenticationResponse(success = false)
        stubSignIn(result)

        viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
            assertEquals(result.data!!.error!!.message, viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Sign in fails and never sends side effect`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_IN
        )
        val result = AuthenticationDataFactory.makeAuthenticationResponse(success = false)
        stubSignIn(result)

        viewModel.authSideEffects.test {
            viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
                expectNoEvents()
            }
        }
    }

    @Test
    fun `Sign in throws exception and shows error`() {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_IN
        )
        val exception = RuntimeException(DataFactory.randomString())
        stubSignIn(exception)

        viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
            assertEquals(exception.message, viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Sign in throws exception and never sends side effect`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            email = DataFactory.randomString(),
            password = DataFactory.randomString(),
            authenticationMode = AuthenticationMode.SIGN_IN
        )
        stubSignIn(RuntimeException())

        viewModel.authSideEffects.test {
            viewModel.handleEvent(AuthenticationEvent.Authenticate).also {
                expectNoEvents()
            }
        }
    }

    @Test
    fun `Error Dismissed`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            error = DataFactory.randomString()
        )

        viewModel.handleEvent(AuthenticationEvent.ErrorDismissed).also {
            assertNull(viewModel.uiState.value.error)
        }
    }

    @Test
    fun `Password Updated`() = runTest {
        val password = DataFactory.randomString()
        viewModel._uiState.value = AuthenticationState()

        viewModel.handleEvent(AuthenticationEvent.PasswordChanged(password)).also {
            assertEquals(password, viewModel.uiState.value.password)
        }
    }

    @Test
    fun `Email Updated`() = runTest {
        val email = DataFactory.randomString()
        viewModel._uiState.value = AuthenticationState()

        viewModel.handleEvent(AuthenticationEvent.EmailChanged(email)).also {
            assertEquals(email, viewModel.uiState.value.email)
        }
    }

    @Test
    fun `Authentication Mode Toggled`() = runTest {
        viewModel._uiState.value = AuthenticationState(
            authenticationMode = AuthenticationMode.SIGN_IN
        )

        viewModel.handleEvent(AuthenticationEvent.ToggleAuthenticationMode).also {
            assertEquals(AuthenticationMode.SIGN_UP, viewModel.uiState.value.authenticationMode)
        }

        viewModel.handleEvent(AuthenticationEvent.ToggleAuthenticationMode).also {
            assertEquals(AuthenticationMode.SIGN_IN, viewModel.uiState.value.authenticationMode)
        }
    }

    private fun stubSignUp(response: AuthenticationResponse) {
        everySuspend {
            mockSignUp.run(
                any()
            )
        } calls { response }
    }

    private fun stubSignUp(throwable: Throwable) {
        everySuspend {
            mockSignUp.run(
                any()
            )
        } throws throwable
    }

    private fun stubSignIn(response: AuthenticationResponse) {
        everySuspend {
            mockSignIn.run(
                any()
            )
        } calls { response }
    }

    private fun stubSignIn(throwable: Throwable) {
        everySuspend {
            mockSignIn.run(
                any()
            )
        } throws throwable
    }
}
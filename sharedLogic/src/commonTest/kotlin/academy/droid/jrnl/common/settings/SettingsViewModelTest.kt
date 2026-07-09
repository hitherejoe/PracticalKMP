@file:OptIn(ExperimentalCoroutinesApi::class)

package academy.droid.jrnl.common.settings

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse
import academy.droid.jrnl.common.di.AppDispatchers
import academy.droid.jrnl.common.preferences.PreferencesRepository
import academy.droid.jrnl.common.settings.interactor.UpdateEmail
import academy.droid.jrnl.common.settings.interactor.UpdatePassword
import academy.droid.jrnl.common.settings.model.SettingsEvent
import academy.droid.jrnl.common.settings.model.SettingsSideEffect
import academy.droid.jrnl.common.settings.model.state.SettingsAlert
import academy.droid.jrnl.common.settings.model.state.SettingsState
import app.cash.turbine.test
import dev.mokkery.answering.returns
import dev.mokkery.answering.throws
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class SettingsViewModelTest {

    private val mockUpdateEmail = mock<UpdateEmail>()
    private val mockUpdatePassword = mock<UpdatePassword>()
    private val mockPreferencesRepository = mock<PreferencesRepository>()
    private var viewModel = SettingsViewModel(
        mockPreferencesRepository,
        mockUpdateEmail,
        mockUpdatePassword,
        AppDispatchers(
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher(),
            UnconfinedTestDispatcher()
        )
    )

    @Test
    fun `Request update email shows alert`() = runTest {
        viewModel.handleEvent(SettingsEvent.RequestUpdateEmail).also {
            assertEquals(
                SettingsAlert.UpdateEmail,
                viewModel.uiState.value.alert
            )
        }
    }

    @Test
    fun `Request update password shows alert`() = runTest {
        viewModel.handleEvent(SettingsEvent.RequestUpdatePassword).also {
            assertEquals(
                SettingsAlert.UpdatePassword,
                viewModel.uiState.value.alert
            )
        }
    }

    @Test
    fun `Dismiss alert clears alerts`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdateEmail
        )

        viewModel.handleEvent(SettingsEvent.DismissAlert).also {
            assertNull(viewModel.uiState.value.alert)
        }
    }

    @Test
    fun `Navigate back triggers side effect`() = runTest {
        viewModel.composerSideEffects.test {
            viewModel.handleEvent(SettingsEvent.NavigateBack).also {
                assertEquals(expectMostRecentItem(), SettingsSideEffect.NavigateBack)
            }
        }
    }

    @Test
    fun `Sign-out clears preferences`() = runTest {
        everySuspend { mockPreferencesRepository.clear() } returns Unit
        viewModel.handleEvent(SettingsEvent.SignOut).also {
            verifySuspend { mockPreferencesRepository.clear() }
        }
    }

    @Test
    fun `Sign-out triggers side effect`() = runTest {
        everySuspend { mockPreferencesRepository.clear() } returns Unit
        viewModel.composerSideEffects.test {
            viewModel.handleEvent(SettingsEvent.SignOut).also {
                assertEquals(SettingsSideEffect.SignOut, awaitItem())
            }
        }
    }

    @Test
    fun `Update email passes expected data`() = runTest {
        val email = DataFactory.randomString()

        viewModel.handleEvent(SettingsEvent.UpdateEmail(email)).also {
            verifySuspend {
                mockUpdateEmail.run(UpdateEmail.Params.forEmail(email))
            }
        }
    }

    @Test
    fun `Update email succeeds and clears alert`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdateEmail
        )
        stubUpdateEmail(EntryDataFactory.makeUpdateResponse(success = true))

        viewModel.handleEvent(SettingsEvent.UpdateEmail(DataFactory.randomString())).also {
            assertNull(viewModel.uiState.value.alert)
        }
    }

    @Test
    fun `Update email fails and shows error`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdateEmail
        )
        stubUpdateEmail(EntryDataFactory.makeUpdateResponse(success = false))

        viewModel.handleEvent(SettingsEvent.UpdateEmail(DataFactory.randomString())).also {
            assertEquals(SettingsAlert.ErrorUpdatingEmail, viewModel.uiState.value.alert)
        }
    }

    @Test
    fun `Update email throws exception and shows error`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdateEmail
        )
        stubUpdateEmail(RuntimeException())

        viewModel.handleEvent(SettingsEvent.UpdateEmail(DataFactory.randomString())).also {
            assertEquals(SettingsAlert.ErrorUpdatingEmail, viewModel.uiState.value.alert)
        }
    }

    private fun stubUpdateEmail(response: UpdateResponse) {
        everySuspend {
            mockUpdateEmail.run(any())
        } returns response
    }

    private fun stubUpdateEmail(throwable: Throwable) {
        everySuspend {
            mockUpdateEmail.run(any())
        } throws throwable
    }

    @Test
    fun `Update password passes expected data`() = runTest {
        val password = DataFactory.randomString()

        viewModel.handleEvent(SettingsEvent.UpdatePassword(password)).also {
            verifySuspend {
                mockUpdatePassword.run(UpdatePassword.Params.forEmail(password))
            }
        }
    }

    @Test
    fun `Update password succeeds and clears alert`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdatePassword
        )
        stubUpdatePassword(EntryDataFactory.makeUpdateResponse(success = true))

        viewModel.handleEvent(SettingsEvent.UpdatePassword(DataFactory.randomString())).also {
            assertNull(viewModel.uiState.value.alert)
        }
    }

    @Test
    fun `Update password fails and shows error`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdatePassword
        )
        stubUpdatePassword(EntryDataFactory.makeUpdateResponse(success = false))

        viewModel.handleEvent(SettingsEvent.UpdatePassword(DataFactory.randomString())).also {
            assertEquals(SettingsAlert.ErrorUpdatingPassword, viewModel.uiState.value.alert)
        }
    }

    @Test
    fun `Update password throws exception and shows error`() = runTest {
        viewModel._state.value = SettingsState(
            alert = SettingsAlert.UpdatePassword
        )
        stubUpdatePassword(RuntimeException())

        viewModel.handleEvent(SettingsEvent.UpdatePassword(DataFactory.randomString())).also {
            assertEquals(SettingsAlert.ErrorUpdatingPassword, viewModel.uiState.value.alert)
        }
    }

    private fun stubUpdatePassword(response: UpdateResponse) {
        everySuspend {
            mockUpdatePassword.run(any())
        } returns response
    }

    private fun stubUpdatePassword(throwable: Throwable) {
        everySuspend {
            mockUpdatePassword.run(any())
        } throws throwable
    }
}
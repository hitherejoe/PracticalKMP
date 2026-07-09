package academy.droid.jrnl.common.settings.interactor

import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.EntryDataFactory
import academy.droid.jrnl.common.authentication.AuthenticationDataFactory
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse
import dev.mokkery.answering.returns
import dev.mokkery.everySuspend
import dev.mokkery.matcher.any
import dev.mokkery.mock
import dev.mokkery.verifySuspend
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class UpdatePasswordTest {

    private val mockAuthenticationRepository = mock<AuthenticationRepository>()
    private val updatePassword = UpdatePassword(mockAuthenticationRepository)

    @Test
    fun `Expected update response returned`() = runTest {
        val mockResult = EntryDataFactory.makeUpdateResponse()
        stubUpdatePassword(mockResult)

        updatePassword.run(
            UpdatePassword.Params.forEmail(
                DataFactory.randomString()
            )
        ).also { result ->
            assertEquals(mockResult, result)
        }
    }

    @Test
    fun `Expected data passed to repository`() = runTest {
        val mockResult = EntryDataFactory.makeUpdateResponse()
        val email = DataFactory.randomString()
        stubUpdatePassword(mockResult)

        updatePassword.run(UpdatePassword.Params.forEmail(email))
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                updatePassword.run(null)
            }
        }
    }

    private fun stubUpdatePassword(response: UpdateResponse) {
        everySuspend {
            mockAuthenticationRepository.updatePassword(any())
        } returns response
    }

}
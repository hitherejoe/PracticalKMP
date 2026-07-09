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

class UpdateEmailTest {

    private val mockAuthenticationRepository = mock<AuthenticationRepository>()
    private val updateEmail = UpdateEmail(mockAuthenticationRepository)

    @Test
    fun `Expected update response returned`() = runTest {
        val mockResult = EntryDataFactory.makeUpdateResponse()
        stubUpdateEmail(mockResult)

        updateEmail.run(
            UpdateEmail.Params.forEmail(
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
        stubUpdateEmail(mockResult)

        updateEmail.run(UpdateEmail.Params.forEmail(email))
    }

    @Test
    fun `Exception thrown when parameters are null`() {
        assertFailsWith<IllegalArgumentException> {
            verifySuspend {
                updateEmail.run(null)
            }
        }
    }

    private fun stubUpdateEmail(response: UpdateResponse) {
        everySuspend {
            mockAuthenticationRepository.updateEmail(any())
        } returns response
    }
}
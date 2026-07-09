package academy.droid.jrnl.common.settings.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse

open class UpdateEmail(
    private val authenticationRepository: AuthenticationRepository
) : UseCase<UpdateResponse, UpdateEmail.Params> {

    override suspend fun run(params: Params?): UpdateResponse {
        requireNotNull(params)
        return authenticationRepository.updateEmail(params.email)
    }

    data class Params(
        val email: String
    ) {
        companion object {
            fun forEmail(
                email: String
            ) = Params(email)
        }
    }
}
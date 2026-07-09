package academy.droid.jrnl.common.settings.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.UpdateResponse

open class UpdatePassword(
    private val authenticationRepository: AuthenticationRepository
) : UseCase<UpdateResponse, UpdatePassword.Params> {

    override suspend fun run(params: Params?): UpdateResponse {
        requireNotNull(params)
        return authenticationRepository.updatePassword(params.password)
    }

    data class Params(
        val password: String
    ) {
        companion object {
            fun forEmail(
                password: String
            ) = Params(
                password
            )
        }
    }
}
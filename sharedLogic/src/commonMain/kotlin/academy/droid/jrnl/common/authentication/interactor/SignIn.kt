package academy.droid.jrnl.common.authentication.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse

open class SignIn(
    private val authenticationRepository: AuthenticationRepository
) : UseCase<AuthenticationResponse, SignIn.Params> {

    override suspend fun run(params: Params?): AuthenticationResponse {
        requireNotNull(params)
        return authenticationRepository.signIn(params.email, params.password)
    }

    class Params(
        val email: String,
        val password: String
    ) {
        companion object {
            fun forAccount(
                email: String,
                password: String
            ): Params {
                return Params(email, password)
            }
        }
    }

}
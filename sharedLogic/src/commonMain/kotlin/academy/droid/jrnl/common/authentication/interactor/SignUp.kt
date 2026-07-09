package academy.droid.jrnl.common.authentication.interactor

import academy.droid.jrnl.common.interactor.UseCase
import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse

open class SignUp(
    private val authenticationRepository: AuthenticationRepository
): UseCase<AuthenticationResponse, SignUp.Params> {

    override suspend fun run(params: Params?): AuthenticationResponse {
        requireNotNull(params)
        return authenticationRepository.signUp(params.email, params.password)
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
                return Params(
                    email,
                    password
                )
            }
        }
    }
}
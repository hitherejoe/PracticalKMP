package academy.droid.jrnl.common.authentication.model.response

import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.jrnl.common.model.BaseResponse
import academy.droid.jrnl.common.authentication.model.ErrorType

data class AuthenticationResponse(
    val signInResult: AuthenticationResult? = null,
    val error: ErrorType? = null
) : BaseResponse<AuthenticationResult>(data = signInResult, errorType = error)

fun AuthenticationResult.fromRemote(): AuthenticationResponse {
    return this.error?.let {
        AuthenticationResponse(error = ErrorType.fromError(it))
    } ?: run {
        AuthenticationResponse(signInResult = this)
    }
}
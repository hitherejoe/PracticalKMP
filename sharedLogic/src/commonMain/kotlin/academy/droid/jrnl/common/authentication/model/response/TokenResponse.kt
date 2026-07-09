package academy.droid.jrnl.common.authentication.model.response

import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.jrnl.common.model.BaseResponse
import academy.droid.jrnl.common.authentication.model.ErrorType

data class TokenResponse(
    val tokenResult: TokenResult? = null,
    val error: ErrorType? = null
) : BaseResponse<TokenResult>(data = tokenResult, errorType = error)

fun TokenResult.fromRemote(): TokenResponse {
    return this.error?.let {
        TokenResponse(error = ErrorType.fromError(it))
    } ?: run {
        TokenResponse(tokenResult = this)
    }
}
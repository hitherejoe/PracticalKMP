package academy.droid.jrnl.common.authentication.model.response

import academy.droid.firebase.authentication.model.DeleteAccountResult
import academy.droid.jrnl.common.model.BaseResponse
import academy.droid.jrnl.common.authentication.model.ErrorType

class DeleteAccountResponse(
    deleteAccountResult: DeleteAccountResult? = null,
    error: ErrorType? = null
) : BaseResponse<DeleteAccountResult>(data = deleteAccountResult, errorType = error)

fun DeleteAccountResult.fromRemote(): DeleteAccountResponse {
    return this.error?.let {
        DeleteAccountResponse(error = ErrorType.fromError(it))
    } ?: run {
        DeleteAccountResponse(deleteAccountResult = this)
    }
}
package academy.droid.jrnl.common.authentication.model.response

import academy.droid.firebase.authentication.model.UpdateResult
import academy.droid.jrnl.common.model.BaseResponse
import academy.droid.jrnl.common.authentication.model.ErrorType

data class UpdateResponse(
    val updateResult: UpdateResult? = null,
    val error: ErrorType? = null
) : BaseResponse<UpdateResult>(data = updateResult, errorType = error)

fun UpdateResult.fromRemote(): UpdateResponse {
    return this.error?.let {
        UpdateResponse(error = ErrorType.fromError(it))
    } ?: run {
        UpdateResponse(updateResult = this)
    }
}
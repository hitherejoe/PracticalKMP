package academy.droid.jrnl.common.model

import academy.droid.jrnl.common.authentication.model.ErrorType

abstract class BaseResponse<T>(
    val data: T? = null,
    val errorType: ErrorType? = null
)
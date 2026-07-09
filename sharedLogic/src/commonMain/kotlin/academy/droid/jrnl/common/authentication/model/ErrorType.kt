package academy.droid.jrnl.common.authentication.model

import academy.droid.firebase.authentication.model.Error

enum class ErrorType {
    EMAIL_NOT_FOUND,
    INVALID_PASSWORD,
    USER_DISABLED,
    OPERATION_NOT_ALLOWED,
    EMAIL_EXISTS,
    TOO_MANY_ATTEMPTS_TRY_LATER,
    WEAK_PASSWORD,
    USER_NOT_FOUND,
    TOKEN_EXPIRED,
    INVALID_REFRESH_TOKEN,
    INVALID_GRANT_TYPE,
    MISSING_REFRESH_TOKEN,
    PROJECT_NUMBER_MISMATCH,
    DEFAULT_ERROR;

    companion object {

        fun fromError(error: Error): ErrorType {
            when (error.message) {
                "EMAIL_NOT_FOUND" -> return EMAIL_NOT_FOUND
                "INVALID_PASSWORD" -> return INVALID_PASSWORD
                "USER_DISABLED" -> return USER_DISABLED
                "OPERATION_NOT_ALLOWED" -> return OPERATION_NOT_ALLOWED
                "EMAIL_EXISTS" -> return EMAIL_EXISTS
                "TOO_MANY_ATTEMPTS_TRY_LATER" -> return TOO_MANY_ATTEMPTS_TRY_LATER
                "WEAK_PASSWORD" -> return WEAK_PASSWORD
                "USER_NOT_FOUND" -> return USER_NOT_FOUND
                "TOKEN_EXPIRED" -> return TOKEN_EXPIRED
                "INVALID_REFRESH_TOKEN" -> return INVALID_REFRESH_TOKEN
                "INVALID_GRANT_TYPE" -> return INVALID_GRANT_TYPE
                "MISSING_REFRESH_TOKEN" -> return MISSING_REFRESH_TOKEN
                "PROJECT_NUMBER_MISMATCH" -> return PROJECT_NUMBER_MISMATCH
                else -> return DEFAULT_ERROR
            }
        }

    }
}

package academy.droid.jrnl.common.authentication

import academy.droid.firebase.authentication.model.AuthenticationResult
import academy.droid.firebase.authentication.model.Error
import academy.droid.firebase.authentication.model.TokenResult
import academy.droid.jrnl.common.DataFactory.randomLong
import academy.droid.jrnl.common.DataFactory.randomString
import academy.droid.jrnl.common.authentication.model.ErrorType
import academy.droid.jrnl.common.authentication.model.response.AuthenticationResponse

object AuthenticationDataFactory {
    fun makeAuthenticationResponse(success: Boolean = true): AuthenticationResponse {
        return AuthenticationResponse(
            AuthenticationResult(
                randomString(),
                randomString(),
                randomString(),
                randomString(),
                randomLong().toString(),
                randomString(),
                if (success) null else Error(randomString())
            ),
            error = if (success) null else ErrorType.DEFAULT_ERROR
        )
    }

    fun makeTokenResult(success: Boolean = true): TokenResult {
        return TokenResult(
            randomString(),
            randomString(),
            randomLong().toString(),
            if (success) null else Error(randomString())
        )
    }

}
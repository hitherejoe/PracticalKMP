package academy.droid.firebase.authentication.model

import kotlinx.serialization.json.Json

object SignUpResultMockErrorResponse {
    operator fun invoke(): String = Json.encodeToString(
        AuthenticationResult.serializer(), AuthenticationResult(
            error = Error(
                message = "this is an error"
            )
        )
    )
}
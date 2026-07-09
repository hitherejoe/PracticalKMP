package academy.droid.firebase.authentication.model

import kotlinx.serialization.json.Json

object TokenResultMockErrorResponse {
    operator fun invoke(): String = Json.encodeToString(
        TokenResult.serializer(), TokenResult(
            error = Error(
                message = "this is an error"
            )
        )
    )
}
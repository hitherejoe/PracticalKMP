package academy.droid.firebase.authentication.model

import kotlinx.serialization.json.Json

object DeleteResultMockResponse {
    operator fun invoke(): String = Json.encodeToString(
        UpdateResult.serializer(), UpdateResult(
            idToken = "sdfjksdfjksdf",
            expiresIn = "3600",
            refreshToken = "sdfjksdfjksdf"
        )
    )
}
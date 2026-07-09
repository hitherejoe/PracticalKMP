package academy.droid.firebase.authentication.model

import academy.droid.firebase.authentication.DataFactory
import kotlinx.serialization.json.Json

object UpdateResultMockResponse {
    operator fun invoke(): String = Json.encodeToString(
        UpdateResult.serializer(), UpdateResult(
            idToken = DataFactory.randomString(),
            expiresIn = "3600",
            refreshToken = DataFactory.randomString()
        )
    )
}
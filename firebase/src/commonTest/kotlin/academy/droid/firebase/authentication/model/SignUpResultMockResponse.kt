package academy.droid.firebase.authentication.model

import academy.droid.firebase.authentication.DataFactory
import kotlinx.serialization.json.Json

object SignUpResultMockResponse {
    operator fun invoke(): String = Json.encodeToString(
        AuthenticationResult.serializer(), AuthenticationResult(
            kind = DataFactory.randomString(),
            idToken = DataFactory.randomString(),
            expiresIn = "3600",
            refreshToken = DataFactory.randomString(),
            email = DataFactory.randomString(),
            localId = DataFactory.randomString()
        )
    )
}
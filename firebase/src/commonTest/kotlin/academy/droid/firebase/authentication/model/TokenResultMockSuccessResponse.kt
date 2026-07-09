package academy.droid.firebase.authentication.model

import academy.droid.firebase.authentication.DataFactory
import kotlinx.serialization.json.Json

object TokenResultMockSuccessResponse {
    operator fun invoke(): String = Json.encodeToString(
        TokenResult.serializer(), TokenResult(
            id_token = DataFactory.randomString(),
            refresh_token = DataFactory.randomString(),
            expires_in = "3600"
        )
    )
}
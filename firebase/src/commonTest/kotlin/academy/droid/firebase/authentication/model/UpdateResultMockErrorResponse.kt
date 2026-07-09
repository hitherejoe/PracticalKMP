package academy.droid.firebase.authentication.model

import academy.droid.firebase.authentication.DataFactory
import kotlinx.serialization.json.Json

object UpdateResultMockErrorResponse {
    operator fun invoke(): String = Json.encodeToString(
        UpdateResult.serializer(), UpdateResult(
            error = Error(
                message = DataFactory.randomString()
            )
        )
    )
}
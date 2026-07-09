package academy.droid.firebase.authentication.model

import academy.droid.firebase.authentication.DataFactory
import kotlinx.serialization.json.Json

object DeleteAccountResultMockErrorResponse {
    operator fun invoke(): String = Json.encodeToString(
        DeleteAccountResult.serializer(), DeleteAccountResult(
            success = false,
            error = Error(
                message = DataFactory.randomString()
            )
        )
    )
}
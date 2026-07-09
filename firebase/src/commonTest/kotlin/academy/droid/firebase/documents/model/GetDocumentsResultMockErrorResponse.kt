package academy.droid.firebase.documents.model

import academy.droid.firebase.authentication.DataFactory
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

object GetDocumentsResultMockErrorResponse {
    operator fun invoke(): String = Json.encodeToString(
        MockResult.serializer(), MockResult(
            Error(
                message = DataFactory.randomString(),
                status = "404"
            )
        )
    )
}

@Serializable
data class MockResult(val error: Error)
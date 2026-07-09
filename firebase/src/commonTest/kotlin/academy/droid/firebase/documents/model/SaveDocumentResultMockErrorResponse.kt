package academy.droid.firebase.documents.model

import academy.droid.firebase.authentication.DataFactory
import academy.droid.firebase.documents.model.create.WriteDocumentResult
import kotlinx.serialization.json.Json

object SaveDocumentResultMockErrorResponse {
    operator fun invoke(): String = Json.encodeToString(
        WriteDocumentResult.serializer(), WriteDocumentResult(
            error = DataFactory.randomString()
        )
    )
}
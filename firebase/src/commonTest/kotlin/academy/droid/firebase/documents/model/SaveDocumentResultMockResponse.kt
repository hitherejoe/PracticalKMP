package academy.droid.firebase.documents.model

import academy.droid.firebase.authentication.DataFactory
import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.firebase.documents.model.create.WriteDocumentResult
import academy.droid.firebase.documents.model.document.DocumentFields
import academy.droid.firebase.documents.model.document.DocumentInformation
import academy.droid.firebase.documents.model.document.DocumentModel
import academy.droid.firebase.documents.model.document.FieldValue
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object SaveDocumentResultMockResponse {
    operator fun invoke(): String {
        return Json.encodeToString(WriteDocumentResult.serializer(),
            WriteDocumentResult(
                fields = WriteDocumentModel(
                    text = FieldValue(DataFactory.randomString()),
                    owner = FieldValue(DataFactory.randomString()),
                    createdAt = FieldValue(DataFactory.randomString()),
                    status = FieldValue(DataFactory.randomString())
                )
            ))
    }
}
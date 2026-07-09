package academy.droid.firebase.documents.model

import academy.droid.firebase.authentication.DataFactory
import academy.droid.firebase.documents.model.document.DocumentFields
import academy.droid.firebase.documents.model.document.DocumentInformation
import academy.droid.firebase.documents.model.document.DocumentModel
import academy.droid.firebase.documents.model.document.FieldValue
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object GetDocumentsResultMockResponse {
    operator fun invoke(): String {
        val items = listOf(
            DocumentModel(
                readTime = "2021-09-01T12:00:00Z",
                document = DocumentInformation(
                    name = "document1",
                    fields = DocumentFields(
                        FieldValue(DataFactory.randomString(), DataFactory.randomString()),
                        FieldValue(DataFactory.randomString(), DataFactory.randomString()),
                        FieldValue(DataFactory.randomString(), DataFactory.randomString()),
                        FieldValue(DataFactory.randomString(), DataFactory.randomString())
                    )
                )
            ),
        )
        return Json.encodeToString(items.toTypedArray())
    }
}
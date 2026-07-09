package academy.droid.jrnl.common.feed.factory

import academy.droid.firebase.documents.model.DeleteDocumentResult
import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.firebase.documents.model.create.WriteDocumentResult
import academy.droid.firebase.documents.model.document.DocumentFields
import academy.droid.firebase.documents.model.document.DocumentInformation
import academy.droid.firebase.documents.model.document.DocumentModel
import academy.droid.firebase.documents.model.document.FieldValue
import academy.droid.firebase.documents.model.documents.DocumentsResult
import academy.droid.jrnl.common.DataFactory
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.Status
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult

object DocumentsDataFactory {

    fun makeEntry(): JournalEntry {
        return JournalEntry(
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString(),
            DataFactory.randomString(),
            Status.PUBLISHED
        )
    }

    fun makeEntryList(count: Int): List<JournalEntry> {
        return (0 until count).map {
            makeEntry()
        }
    }

    fun makeEntryResponse(entry: JournalEntry? = makeEntry()): EntryResponse {
        return EntryResponse(
            if (entry == null) DataFactory.randomString() else null,
            entry
        )
    }

    fun makeDocumentsResult(): DocumentsResult {
        return DocumentsResult(
            makeDocumentModelList(5)
        )
    }

    fun makeDocumentModelList(count: Int): List<DocumentModel> {
        return (0 until count).map {
            makeDocumentModel()
        }
    }

    fun makeDocumentModel(): DocumentModel {
        return DocumentModel(
            DataFactory.randomString(),
            DocumentInformation(
                DataFactory.randomString(),
                DocumentFields(
                    FieldValue(
                        DataFactory.randomString(),
                        DataFactory.randomString()
                    ),
                    FieldValue(
                        DataFactory.randomString(),
                        DataFactory.randomString()
                    ),
                    FieldValue(
                        DataFactory.randomString(),
                        DataFactory.randomString()
                    ), FieldValue(
                        "published",
                        DataFactory.randomString()
                    )
                )
            )
        )
    }

    fun makeWriteDocumentResult(): WriteDocumentResult {
        return WriteDocumentResult(
            fields = WriteDocumentModel(
                text = FieldValue(stringValue = DataFactory.randomString()),
                owner = FieldValue(stringValue = DataFactory.randomString()),
                createdAt = FieldValue(stringValue = DataFactory.randomString()),
                status = FieldValue(stringValue = DataFactory.randomString())
            )
        )
    }

    fun makeWriteDocumentResultForError(): WriteDocumentResult {
        return WriteDocumentResult(
            fields = null,
            error = DataFactory.randomString()
        )
    }

    fun makeSaveEntryResult(success: Boolean = true): SaveEntryResult {
        return SaveEntryResult(
            success = success,
            if (!success) DataFactory.randomString() else null
        )
    }

    fun makeDeleteEntryResult(success: Boolean = true): DeleteEntryResult {
        return DeleteEntryResult(
            success = success,
            if (!success) DataFactory.randomString() else null
        )
    }

    fun makeDeleteDocumentResult(success: Boolean = true): DeleteDocumentResult {
        return DeleteDocumentResult(
            success = success
        )
    }
}
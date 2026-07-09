package academy.droid.jrnl.common.feed.model

import academy.droid.firebase.documents.model.document.DocumentModel
import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.firebase.documents.model.document.FieldValue

data class JournalEntry(
    val id: String? = null,
    val text: String = "",
    val createdAt: String? = null,
    val userId: String = "",
    val status: Status = Status.PUBLISHED
) {
    companion object {
        fun fromModel(model: DocumentModel): JournalEntry {
            val document = model.document!!
            return JournalEntry(
                document.name,
                document.fields.text.stringValue ?: "",
                document.fields.createdAt.timestampValue,
                document.fields.owner.stringValue!!,
                document.fields.status.stringValue?.let { Status.fromKey(it) } ?: Status.PUBLISHED
            )
        }

        fun toModel(model: JournalEntry): WriteDocumentModel {
            return WriteDocumentModel(
                text = FieldValue(stringValue = model.text),
                owner = FieldValue(stringValue = model.userId),
                createdAt = FieldValue(timestampValue = model.createdAt),
                status = FieldValue(stringValue = model.status.key)
            )
        }
    }
}


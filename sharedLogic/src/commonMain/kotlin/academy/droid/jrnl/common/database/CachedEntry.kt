package academy.droid.jrnl.common.database

import academy.droid.firebase.documents.model.create.WriteDocumentModel
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.Status
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "entries")
data class CachedEntry(
    @PrimaryKey val id: String = "",
    val text: String = "",
    val createdAt: String? = null,
    val userId: String = ""
)

fun WriteDocumentModel.toCached(): CachedEntry {
    return CachedEntry(
        text = this.text.stringValue!!,
        userId = this.owner?.stringValue ?: ""
    )
}

fun CachedEntry.fromCached(): JournalEntry {
    return JournalEntry(
        id = this.id,
        text = this.text,
        createdAt = this.createdAt,
        userId = this.userId
    )
}
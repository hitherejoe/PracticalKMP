package academy.droid.jrnl.common.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor

internal expect object JournalDatabaseConstructor : RoomDatabaseConstructor<JournalDatabase>

@Database(
    entities = [CachedEntry::class],
    version = 1
)
@ConstructedBy(JournalDatabaseConstructor::class)
abstract class JournalDatabase: JournalCache, RoomDatabase() {

    abstract override fun entriesDao(): EntriesDao

}
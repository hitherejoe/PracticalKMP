package academy.droid.jrnl.common.database

import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
expect class Factory {
  fun createRoomDatabase(): JournalDatabase
}

fun getRoomDatabase(builder: RoomDatabase.Builder<JournalDatabase>): JournalDatabase {
  return builder
      .fallbackToDestructiveMigrationOnDowngrade(dropAllTables = true)
      .setDriver(BundledSQLiteDriver())
      .setQueryCoroutineContext(Dispatchers.IO)
      .build()
}

internal const val dbFileName = "journal.db"
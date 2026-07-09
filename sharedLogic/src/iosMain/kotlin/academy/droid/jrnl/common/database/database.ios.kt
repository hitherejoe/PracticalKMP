package academy.droid.jrnl.common.database

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import platform.Foundation.NSHomeDirectory

actual class Factory {
    actual fun createRoomDatabase(): JournalDatabase {
        val dbFilePath = NSHomeDirectory() + "/$dbFileName"
        return Room.databaseBuilder<JournalDatabase>(
            name = dbFilePath
        ).setDriver(BundledSQLiteDriver()).build()
    }
}
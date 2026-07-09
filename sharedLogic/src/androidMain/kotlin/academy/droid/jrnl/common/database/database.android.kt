package academy.droid.jrnl.common.database

import android.app.Application
import androidx.room.Room

actual class Factory(private val app: Application) {
    actual fun createRoomDatabase(): JournalDatabase {
        val appContext = app.applicationContext
        val dbFile = appContext.getDatabasePath(dbFileName)
        return Room.databaseBuilder<JournalDatabase>(
            context = appContext,
            name = dbFile.absolutePath
        ).build()
    }
}
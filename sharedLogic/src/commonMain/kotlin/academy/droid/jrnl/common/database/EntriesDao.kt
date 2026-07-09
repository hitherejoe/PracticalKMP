package academy.droid.jrnl.common.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface EntriesDao {

    @Upsert
    suspend fun save(person: CachedEntry)

    @Upsert
    suspend fun saveAll(person: List<CachedEntry>)

    @Delete
    suspend fun delete(entry: CachedEntry)

    @Query("DELETE FROM entries")
    suspend fun deleteAll()

    @Query("SELECT * FROM entries")
    fun entries(): Flow<List<CachedEntry>>

    @Query("SELECT * FROM entries WHERE id = :id")
    suspend fun entry(id: String): CachedEntry

}
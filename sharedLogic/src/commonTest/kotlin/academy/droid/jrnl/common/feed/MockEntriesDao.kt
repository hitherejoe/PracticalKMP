package academy.droid.jrnl.common.feed

import academy.droid.jrnl.common.database.CachedEntry
import academy.droid.jrnl.common.database.EntriesDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

open class MockEntriesDao : EntriesDao {
    override suspend fun save(person: CachedEntry) { }

    override suspend fun saveAll(person: List<CachedEntry>) { }

    override suspend fun delete(entry: CachedEntry) { }

    override suspend fun deleteAll() { }

    override fun entries(): Flow<List<CachedEntry>> { return flowOf() }

    override suspend fun entry(id: String): CachedEntry { return CachedEntry() }

}
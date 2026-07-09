package academy.droid.jrnl.common.feed

import academy.droid.jrnl.common.authentication.AuthenticationRepository
import academy.droid.jrnl.common.database.CachedEntry
import academy.droid.jrnl.common.database.JournalCache
import academy.droid.jrnl.common.database.JournalDatabase
import academy.droid.jrnl.common.database.fromCached
import academy.droid.jrnl.common.database.toCached
import academy.droid.jrnl.common.feed.model.response.DeleteEntryResult
import academy.droid.jrnl.common.feed.model.response.EntriesResponse
import academy.droid.jrnl.common.feed.model.response.EntryResponse
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.response.SaveEntryResult
import academy.droid.jrnl.common.preferences.PreferencesRepository

class FeedDataRepository(
    private val documentsRepository: academy.droid.firebase.documents.DocumentsRepository,
    private val authenticationRepository: AuthenticationRepository,
    private val preferencesRepository: PreferencesRepository,
    private val database: JournalCache
) : FeedRepository {

  override suspend fun entries(): EntriesResponse {
    return preferencesRepository.accessToken.value?.let {
      authenticationRepository.validateToken()
      EntriesResponse(success = true, items = documentsRepository.getDocuments(it, preferencesRepository.userId!!)
        .documents?.map { document -> JournalEntry.fromModel(document) })
        .also {
          database.entriesDao().deleteAll()
          database.entriesDao().saveAll(it.items!!.map {
            CachedEntry(
              id = it.id!!,
              userId = it.userId,
              text = it.text,
              createdAt = it.createdAt
            )
          })
        }
    } ?: run { EntriesResponse(success = false) }
  }

  override suspend fun deleteEntry(id: String): DeleteEntryResult {
    return preferencesRepository.accessToken.value?.let {
      authenticationRepository.validateToken()
      val result = documentsRepository.deleteDocument(it, id)
      if (result.success) {
        database.entriesDao().delete(CachedEntry(id = id))
      }
      DeleteEntryResult(result.success)
    } ?: run { DeleteEntryResult(success = false) }
  }

  override suspend fun saveEntry(entry: JournalEntry): SaveEntryResult {
    return preferencesRepository.accessToken.value?.let {
      authenticationRepository.validateToken()
      val result = if (entry.id != null) {
        documentsRepository.updateDocument(it, JournalEntry.toModel(entry), entry.id)
      } else {
        documentsRepository.saveDocument(it, JournalEntry.toModel(entry))
      }
      result.fields?.let { fields ->
        database.entriesDao().save(fields.toCached())
      }
      SaveEntryResult(success = result.fields != null, message = null)
    } ?: run { SaveEntryResult(success = false) }
  }

  override suspend fun loadEntry(id: String): EntryResponse {
    return database.entriesDao().entry(id).let {
        EntryResponse(item = it.fromCached())
      }
  }
}

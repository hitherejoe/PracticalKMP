package academy.droid.jrnl.common.compose

import academy.droid.jrnl.common.compose.model.ComposeEvent
import academy.droid.jrnl.common.compose.model.ComposerSideEffect
import academy.droid.jrnl.common.compose.model.ComposerState
import academy.droid.jrnl.common.compose.interactor.LoadEntry
import academy.droid.jrnl.common.compose.interactor.SaveEntry
import academy.droid.jrnl.common.di.AppDispatchers
import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.feed.model.Status
import academy.droid.jrnl.common.model.ResourceState
import academy.droid.jrnl.common.preferences.PreferencesRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.core.component.KoinComponent
import kotlin.experimental.ExperimentalObjCName

@OptIn(ExperimentalObjCName::class)
open class ComposerViewModel(
    private val loadEntry: LoadEntry,
    private val saveEntry: SaveEntry,
    private val preferencesRepository: PreferencesRepository,
    private val dispatchers: AppDispatchers
) : KoinComponent, ViewModel() {

    internal val _uiState = MutableStateFlow(ComposerState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffects = Channel<ComposerSideEffect>(capacity = Channel.BUFFERED)
    val composerSideEffects: Flow<ComposerSideEffect>
        get() = _sideEffects.receiveAsFlow()

    fun handleEvent(feedEvent: ComposeEvent) {
        when (feedEvent) {
            is ComposeEvent.SaveEntry -> saveEntry(feedEvent.time)
            is ComposeEvent.TextChanged -> {
                _uiState.value =
                    _uiState.value.copy(
                        entry = _uiState.value.entry.copy(text = feedEvent.text),
                        canSaveEntry = feedEvent.text.isNotEmpty()
                    )
            }

            ComposeEvent.DismissError -> {
                _uiState.value = _uiState.value.copy(error = null)
            }

            ComposeEvent.CloseComposer -> {
                viewModelScope.launch(dispatchers.main) {
                    _sideEffects.send(ComposerSideEffect.CloseComposer)
                }
            }
        }
    }

    private fun saveEntry(time: String) {
        _uiState.value =
            _uiState.value.copy(state = ResourceState.LOADING, canSaveEntry = false)
        viewModelScope.launch(dispatchers.io) {
            try {
                val result =
                    saveEntry.run(
                        SaveEntry.Params.forEntry(
                            JournalEntry(
                                id = _uiState.value.entry.id,
                                userId = preferencesRepository.userId!!,
                                text = _uiState.value.entry.text,
                                createdAt = time,
                                status = Status.PUBLISHED
                            )
                        )
                    )
                withContext(dispatchers.main) {
                    if (result.success) {
                        _sideEffects.send(ComposerSideEffect.CloseComposer)
                    } else {
                        _uiState.value =
                            _uiState.value.copy(
                                state = ResourceState.IDLE,
                                error = result.message,
                                canSaveEntry = true
                            )
                    }
                }
            } catch (e: Exception) {
                _uiState.value =
                    _uiState.value.copy(
                        state = ResourceState.IDLE, error = e.message, canSaveEntry = true
                    )
            }
        }
    }

    fun loadEntry(id: String) {
        _uiState.value =
            _uiState.value.copy(state = ResourceState.LOADING, canSaveEntry = false)
        viewModelScope.launch(dispatchers.io) {
            try {
                val result = loadEntry.run(LoadEntry.Params.forEntry(id))
                withContext(dispatchers.main) {
                    result.item?.let {
                        _uiState.value =
                            _uiState.value.copy(
                                state = ResourceState.SUCCESS, entry = it, canSaveEntry = true
                            )
                    }
                        ?: run {
                            _uiState.value =
                                _uiState.value.copy(
                                    state = ResourceState.IDLE,
                                    error = result.error,
                                    canSaveEntry = true
                                )
                        }
                }
            } catch (e: Exception) {
                withContext(dispatchers.main) {
                    _uiState.value =
                        _uiState.value.copy(
                            state = ResourceState.IDLE, error = e.message, canSaveEntry = true
                        )
                }
            }
        }
    }
}

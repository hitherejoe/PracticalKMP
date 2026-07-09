package academy.droid.jrnl.common.feed

import academy.droid.jrnl.common.di.AppDispatchers
import academy.droid.jrnl.common.feed.interactor.DeleteEntry
import academy.droid.jrnl.common.feed.interactor.GetJournalEntries
import academy.droid.jrnl.common.feed.model.state.FeedAlert
import academy.droid.jrnl.common.feed.model.FeedEvent
import academy.droid.jrnl.common.feed.model.FeedSideEffect
import academy.droid.jrnl.common.feed.model.state.FeedState
import academy.droid.jrnl.common.model.ResourceState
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
open class FeedViewModel(
    private val getJournalEntries: GetJournalEntries,
    private val deleteEntry: DeleteEntry,
    private val dispatchers: AppDispatchers
) : KoinComponent, ViewModel() {

    internal val _state = MutableStateFlow(FeedState())
    val uiState = _state.asStateFlow()

    private val _sideEffects = Channel<FeedSideEffect>(capacity = Channel.BUFFERED)
    val feedSideEffects: Flow<FeedSideEffect>
        get() = _sideEffects.receiveAsFlow()

    fun loadEntries() {
        _state.value = _state.value.copy(state = ResourceState.LOADING)
        viewModelScope.launch(dispatchers.io) {
            try {
                val result = getJournalEntries.run()
                withContext(dispatchers.main) {
                    if (result.items != null) {
                        _state.value = _state.value.copy(
                            items = result.items,
                            state = ResourceState.SUCCESS
                        )
                    } else {
                        _state.value = _state.value.copy(state = ResourceState.ERROR)
                    }
                }
            } catch (e: Exception) {
                withContext(dispatchers.main) {
                    _state.value = _state.value.copy(state = ResourceState.ERROR)
                }
            }
        }
    }

    fun handleEvent(feedEvent: FeedEvent) {
        when (feedEvent) {
            is FeedEvent.DeleteItem -> deleteEntry(feedEvent.id)
            is FeedEvent.RequestDeleteItem -> requestDeleteEntry(feedEvent.id)
            is FeedEvent.EditItem -> {
                viewModelScope.launch(dispatchers.main) {
                    _sideEffects.send(FeedSideEffect.OpenComposer(feedEvent.id))
                }
            }

            is FeedEvent.CreateItem -> {
                viewModelScope.launch(dispatchers.main) {
                    _sideEffects.send(FeedSideEffect.OpenComposer())
                }
            }

            is FeedEvent.Refresh -> {
                loadEntries()
            }

            FeedEvent.DismissAlert -> dismissAlert()
        }
    }

    private fun dismissAlert() {
        _state.value = _state.value.copy(alert = null)
    }

    private fun requestDeleteEntry(id: String) {
        _state.value = _state.value.copy(alert = FeedAlert.DeleteItem(id))
    }

    private fun deleteEntry(id: String) {
        _state.value = _state.value.copy(state = ResourceState.LOADING)
        viewModelScope.launch(dispatchers.io) {
            try {
                val result =
                    deleteEntry.run(DeleteEntry.Params.forEntry(id))
                withContext(dispatchers.main) {
                    if (result.success) {
                        val entries = uiState.value.items
                        _state.value =
                            _state.value.copy(
                                state = ResourceState.SUCCESS,
                                items =
                                entries
                                    ?.toMutableList()
                                    .apply { this?.removeAll { it.id == id } }
                                    ?.toList() ?: emptyList())
                    } else {
                        _state.value = _state.value.copy(
                            state = ResourceState.IDLE,
                            alert = FeedAlert.Error(result.message)
                        )
                    }
                }
            } catch (e: Exception) {
                withContext(dispatchers.main) {
                    _state.value = _state.value.copy(
                        state = ResourceState.IDLE,
                        alert = FeedAlert.Error(e.message)
                    )
                }
            }
        }
    }
}

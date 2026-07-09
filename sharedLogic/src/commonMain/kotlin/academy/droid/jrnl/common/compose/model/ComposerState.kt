package academy.droid.jrnl.common.compose.model

import academy.droid.jrnl.common.feed.model.JournalEntry
import academy.droid.jrnl.common.model.ResourceState

data class ComposerState(
    val state: ResourceState = ResourceState.IDLE,
    val entry: JournalEntry = JournalEntry(),
    val canSaveEntry: Boolean = false,
    val error: String? = null
)

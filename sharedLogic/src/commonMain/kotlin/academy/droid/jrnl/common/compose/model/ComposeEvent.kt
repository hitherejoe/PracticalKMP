package academy.droid.jrnl.common.compose.model

sealed class ComposeEvent {
    data class TextChanged(val text: String): ComposeEvent()

    data class SaveEntry(val time: String): ComposeEvent()

    data object DismissError: ComposeEvent()

    data object CloseComposer: ComposeEvent()
}

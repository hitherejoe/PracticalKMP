package academy.droid.jrnl.common.compose.model

sealed class ComposerSideEffect {

    data object CloseComposer: ComposerSideEffect()

}
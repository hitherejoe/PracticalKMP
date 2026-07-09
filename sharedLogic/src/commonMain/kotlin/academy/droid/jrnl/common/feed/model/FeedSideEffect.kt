package academy.droid.jrnl.common.feed.model

sealed class FeedSideEffect {

    data class OpenComposer(val id: String? = null): FeedSideEffect()

}
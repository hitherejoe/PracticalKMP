package academy.droid.jrnl.common.feed.model

sealed class FeedEvent {
    data class RequestDeleteItem(val id: String) : FeedEvent()
    data class DeleteItem(val id: String) : FeedEvent()
    data class EditItem(val id: String) : FeedEvent()
    data object CreateItem : FeedEvent()
    data object DismissAlert : FeedEvent()
    data object Refresh : FeedEvent()
}

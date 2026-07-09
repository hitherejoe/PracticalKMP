package academy.droid.jrnl.common.feed.model.state

sealed class FeedAlert {
  data class DeleteItem(val id: String) : FeedAlert()

  data class Error(val message: String?) : FeedAlert()
}

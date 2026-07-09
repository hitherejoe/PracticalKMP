package academy.droid.jrnl.common.feed.model.response

data class DeleteEntryResult(
    val success: Boolean,
    val message: String? = null
)
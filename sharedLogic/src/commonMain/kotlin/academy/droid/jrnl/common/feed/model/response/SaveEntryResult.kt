package academy.droid.jrnl.common.feed.model.response

data class SaveEntryResult(
    val success: Boolean,
    val message: String? = null
)
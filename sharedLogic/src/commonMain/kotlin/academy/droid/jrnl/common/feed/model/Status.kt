package academy.droid.jrnl.common.feed.model

enum class Status(val key: String) {
    PUBLISHED("published"), TRASH("trash");

    companion object {
        fun fromKey(key: String) = entries.first { it.key == key }
    }
}
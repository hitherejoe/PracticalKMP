package academy.droid.jrnl.common.preferences

import kotlinx.coroutines.flow.StateFlow

interface PreferencesRepository {
    val accessToken: StateFlow<String?>
    fun setAccessToken(token: String?)
    var emailAddress: String?
    var userId: String?
    var refreshToken: String?
    var expiry: Long
    fun clear()
}

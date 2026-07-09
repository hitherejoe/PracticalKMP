package academy.droid.jrnl.common.preferences

import com.russhwolf.settings.Settings
import com.russhwolf.settings.long
import com.russhwolf.settings.nullableString
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class PreferencesRepositoryImpl(
    private val settings: Settings
) : PreferencesRepository {

    private val _accessToken = MutableStateFlow(settings.getStringOrNull("access_token"))
    override val accessToken: StateFlow<String?> = _accessToken.asStateFlow()

    override fun setAccessToken(token: String?) {
        if (token != null) {
            settings.putString("access_token", token)
        } else {
            settings.remove("access_token")
        }
        _accessToken.value = token
    }

    override var emailAddress by settings.nullableString(key = "email_address")
    override var userId by settings.nullableString(key = "user_id")
    override var refreshToken by settings.nullableString(key = "refresh_token")
    override var expiry by settings.long(key = "expiry", -1L)

    override fun clear() {
        settings.clear()
        setAccessToken(null)
    }
}

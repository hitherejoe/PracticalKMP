package academy.droid.jrnl.common.settings

import academy.droid.jrnl.common.authentication.model.response.AuthenticationResult

interface SettingsRepository {

    suspend fun updateEmail(apiKey: String, email: String): AuthenticationResult
    suspend fun updatePassword(apiKey: String, email: String): AuthenticationResult

}
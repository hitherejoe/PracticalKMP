package academy.droid.jrnl.common.settings.model

sealed class SettingsEvent {

    data object SignOut: SettingsEvent()

    data object RequestUpdateEmail: SettingsEvent()

    data object RequestUpdatePassword: SettingsEvent()

    data object DismissAlert: SettingsEvent()

    data object NavigateBack: SettingsEvent()

    data class UpdateEmail(val email: String): SettingsEvent()

    data class UpdatePassword(val password: String): SettingsEvent()
}

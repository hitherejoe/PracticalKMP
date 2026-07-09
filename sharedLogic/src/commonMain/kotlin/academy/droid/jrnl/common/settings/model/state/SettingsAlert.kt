package academy.droid.jrnl.common.settings.model.state

sealed class SettingsAlert {

  data object UpdateEmail : SettingsAlert()

  data object UpdatePassword : SettingsAlert()

  data object ErrorUpdatingEmail: SettingsAlert()

  data object ErrorUpdatingPassword: SettingsAlert()
}

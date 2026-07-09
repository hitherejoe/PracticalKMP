package academy.droid.jrnl.common.settings.model

sealed class SettingsSideEffect {

    object NavigateBack : SettingsSideEffect()

    object SignOut : SettingsSideEffect()

}
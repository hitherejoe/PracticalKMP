package academy.droid.jrnl.settings

import academy.droid.jrnl.common.settings.model.SettingsEvent
import academy.droid.jrnl.common.settings.model.state.SettingsAlert
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SettingsContent(
    modifier: Modifier = Modifier,
    alert: SettingsAlert? = null,
    handleEvent: (event: SettingsEvent) -> Unit
) {
    Box(modifier = modifier) {
        SettingsList(
            modifier = Modifier.fillMaxSize(),
            onUpdateEmail = {
                handleEvent(SettingsEvent.RequestUpdateEmail)
            },
            onUpdatePassword = {
                handleEvent(SettingsEvent.RequestUpdatePassword)
            },
            signOut = {
                handleEvent(SettingsEvent.SignOut)
            }
        )
        alert?.let {
            SettingsAlert(it, emailUpdate = {
                handleEvent(SettingsEvent.UpdateEmail(it))
            }, passwordUpdate = {
                handleEvent(SettingsEvent.UpdatePassword(it))
            }, onDismiss = {
                handleEvent(SettingsEvent.DismissAlert)
            })
        }
    }
}
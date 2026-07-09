package academy.droid.jrnl.settings

import academy.droid.jrnl.common.settings.model.state.SettingsAlert
import academy.droid.jrnl.design.ErrorAlert
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

@Composable
fun SettingsAlert(
    alert: SettingsAlert,
    onDismiss: () -> Unit,
    emailUpdate: (email: String) -> Unit,
    passwordUpdate: (password: String) -> Unit
) {
    when (alert) {
        SettingsAlert.UpdateEmail -> {
            InputDialog(
                stringResource(id = R.string.title_update_email),
                { emailUpdate(it) },
                onDismiss
            )
        }

        SettingsAlert.UpdatePassword -> {
            InputDialog(
                stringResource(id = R.string.title_update_password),
                { passwordUpdate(it) },
                onDismiss
            )
        }

        SettingsAlert.ErrorUpdatingEmail ->
            ErrorAlert(
                error = stringResource(id = R.string.message_error_update_email),
                dismissError = onDismiss
            )

        SettingsAlert.ErrorUpdatingPassword ->
            ErrorAlert(
                error = stringResource(
                    id = R.string.message_error_update_password
                ),
                dismissError = onDismiss
            )
    }
}
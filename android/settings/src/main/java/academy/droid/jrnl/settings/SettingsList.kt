package academy.droid.jrnl.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
fun SettingsList(
    modifier: Modifier = Modifier,
    onUpdateEmail: () -> Unit,
    onUpdatePassword: () -> Unit,
    signOut: () -> Unit,
) {
    Column(modifier = modifier.verticalScroll(rememberScrollState())) {
        SettingItem(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.label_update_email),
            onClick = onUpdateEmail
        )

        SettingItem(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.label_update_password),
            onClick = onUpdatePassword)

        SettingItem(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.label_privacy_policy),
            onClick = {})

        SettingItem(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.label_terms),
            onClick = {})

        SettingItem(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.label_delete_account),
            onClick = {})

        SettingItem(
            modifier = Modifier.fillMaxWidth(),
            text = stringResource(R.string.label_sign_out),
            onClick = signOut)

    }
}
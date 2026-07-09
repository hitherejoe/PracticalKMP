package academy.droid.jrnl.entries.alert

import academy.droid.jrnl.entries.R
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
fun DeleteEntryDialog(
    modifier: Modifier,
    deleteEntry: () -> Unit,
    dismissError: () -> Unit
) {
    AlertDialog(
        modifier = modifier,
        onDismissRequest = {
            dismissError()
        },
        dismissButton = {
            TextButton(onClick = {
                dismissError()
            }) {
                Text(text = stringResource(R.string.negative_delete_item))
            }
        },
        confirmButton = {
            TextButton(onClick = {
                deleteEntry()
            }) {
                Text(text = stringResource(R.string.positive_delete_item))
            }
        },
        title = {
            Text(text = stringResource(R.string.title_request_delete_item))
        },
        text = {
            Text(text = stringResource(R.string.message_request_delete_item))
        }
    )
}

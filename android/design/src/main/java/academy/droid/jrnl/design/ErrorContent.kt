package academy.droid.jrnl.design

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun ErrorState(
    modifier: Modifier = Modifier,
    title: String? = null,
    action: String? = null,
    actionHandler: (() -> Unit)? = null
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = title ?: stringResource(R.string.error_entries_title))
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { actionHandler?.invoke() }) {
            Text(
                text = action ?: stringResource(R.string.error_entries_action)
            )
        }
    }
}

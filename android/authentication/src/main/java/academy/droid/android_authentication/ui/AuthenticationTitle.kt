package academy.droid.android_authentication.ui

import academy.droid.android_authentication.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun AuthenticationTitle(
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier,
        color = MaterialTheme.colorScheme.onPrimary,
        text = stringResource(R.string.title_authentication)
    )
}

@Preview(showBackground = true)
@Composable
fun AuthenticationTitle_Preview() {
    JrnlTheme {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(16.dp)
        ) {
            AuthenticationTitle()
        }
    }
}
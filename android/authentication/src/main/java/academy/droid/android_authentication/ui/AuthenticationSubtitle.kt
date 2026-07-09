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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun AuthenticationSubtitle(
    modifier: Modifier = Modifier
) {
    Text(stringResource(R.string.subtitle_authentication),
        modifier = modifier
            .padding(horizontal = 16.dp),
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        color = MaterialTheme.colorScheme.onPrimaryContainer
    )
}

@Preview(showBackground = true)
@Composable
fun AuthenticationSubtitle_Preview() {
    JrnlTheme {
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .padding(16.dp)
        ) {
            AuthenticationSubtitle()
        }
    }
}
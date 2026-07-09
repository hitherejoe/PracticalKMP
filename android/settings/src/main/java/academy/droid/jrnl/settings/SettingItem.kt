package academy.droid.jrnl.settings

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingItem(modifier: Modifier = Modifier, text: String, onClick: () -> Unit) {
    Surface(modifier = modifier, onClick = onClick) {
        Text(modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 24.dp), text = text)
    }
}
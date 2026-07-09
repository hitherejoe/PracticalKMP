@file:OptIn(ExperimentalMaterial3Api::class)

package academy.droid.jrnl.settings

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
fun SettingsToolbar(
    modifier: Modifier = Modifier, onNavigateUp: () -> Unit
) {
    TopAppBar(modifier = modifier, title = {
        Text(stringResource(R.string.title_settings))
    }, navigationIcon = {
        IconButton(onClick = {
            onNavigateUp()
        }) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null
            )
        }
    })
}
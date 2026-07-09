@file:OptIn(ExperimentalMaterial3Api::class)

package academy.droid.jrnl.composer

import academy.droid.jrnl.common.compose.model.ComposerState
import academy.droid.jrnl.common.model.ResourceState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource

@Composable
fun ComposerTopBar(
    modifier: Modifier = Modifier,
    state: ComposerState,
    onSave: () -> Unit,
    onClose: () -> Unit
) {
    TopAppBar(
        modifier = modifier,
        title = {
            Text(
                if (state.entry.id == null) stringResource(R.string.new_entry) else stringResource(
                    R.string.edit_entry
                )
            )
        },
        actions = {
            TextButton(
                onClick = {
                    onSave()
                },
                enabled =
                    state.entry.text.isNotEmpty() && state.state != ResourceState.LOADING
            ) {
                Text(stringResource(id = R.string.save).uppercase())
            }
        },
        navigationIcon = {
            IconButton(onClick = { onClose() }) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null
                )
            }
        })
}
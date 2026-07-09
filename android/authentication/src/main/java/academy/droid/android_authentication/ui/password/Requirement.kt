package academy.droid.android_authentication.ui.password

import academy.droid.android_authentication.R
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun Requirement(
    modifier: Modifier = Modifier,
    message: String,
    satisfied: Boolean
) {
    val requirementStatus = if (satisfied) {
        stringResource(R.string.password_requirement_satisfied, message)
    } else {
        stringResource(R.string.password_requirement_needed, message)
    }
    Row(
        modifier = modifier
            .padding(6.dp)
            .semantics(mergeDescendants = true) {
                text = AnnotatedString(requirementStatus)
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        val tint = if (satisfied) {
            MaterialTheme.colorScheme.primary
        } else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
        Icon(
            modifier = Modifier.size(12.dp),
            imageVector = Icons.Default.Check,
            contentDescription = null,
            tint = tint
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            modifier = Modifier.clearAndSetSemantics {  },
            fontSize = 12.sp,
            text = message,
            color = tint
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RequirementNotSatisfied_Preview() {
    JrnlTheme {
        Requirement(
            message = "This is not satisfied",
            satisfied = false
        )
    }
}

@Preview(showBackground = true)
@Composable
fun RequirementSatisfied_Preview() {
    JrnlTheme {
        Requirement(
            message = "This is satisfied",
            satisfied = true
        )
    }
}
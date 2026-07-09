package academy.droid.android_authentication.ui.password

import academy.droid.android_authentication.R
import academy.droid.jrnl.common.authentication.model.state.PasswordRequirement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import academy.droid.jrnl.design.JrnlTheme

@Composable
fun PasswordRequirements(
    modifier: Modifier = Modifier,
    satisfiedRequirements: List<PasswordRequirement>
) {
    Column(modifier = modifier) {
        PasswordRequirement.entries.forEach { requirement ->
            Requirement(
                message =
                    stringResource(
                        when (requirement) {
                            PasswordRequirement.CAPITAL_LETTER -> {
                                R.string.requirement_capital
                            }

                            PasswordRequirement.NUMBER -> {
                                R.string.requirement_digit
                            }

                            PasswordRequirement.EIGHT_CHARACTERS -> {
                                R.string.requirement_characters
                            }
                        }
                    ),
                satisfied = satisfiedRequirements.contains(requirement)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PasswordRequirements_Preview() {
    JrnlTheme {
        PasswordRequirements(
            satisfiedRequirements = listOf(
                PasswordRequirement.CAPITAL_LETTER,
                PasswordRequirement.EIGHT_CHARACTERS
            )
        )
    }
}
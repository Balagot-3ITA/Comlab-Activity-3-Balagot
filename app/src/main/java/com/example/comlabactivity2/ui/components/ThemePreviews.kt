package com.example.comlabactivity2.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.comlabactivity2.ui.theme.AppTheme
import androidx.compose.material3.Text

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
annotation class ThemePreviews

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Your name"
                )
                KitTextField(
                    value = "Juan",
                    onValueChange = {},
                    label = "Your name",
                    errorMessage = "Maximum 20 characters"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitCard(
                    title = "Collapsed card",
                    subtitle = "Tap to expand",
                    expanded = false,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Pending) }
                ) {
                    Text("Details")
                }
                KitCard(
                    title = "Expanded card",
                    subtitle = "Details are showing",
                    expanded = true,
                    onExpandedChange = {},
                    trailing = { StatusChip(Status.Active) }
                ) {
                    Text("Details")
                }
            }
        }
    }
}
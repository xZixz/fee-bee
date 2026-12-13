package com.cardes.designsystem.component

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.cardes.designsystem.theme.FeeBeeTheme
import com.cardes.designsystem.theme.Spacing

@Composable
fun CategoryChip(
    modifier: Modifier = Modifier,
    text: String,
    emoji: String,
) {
    Row(
        modifier = modifier
            .background(
                shape = FeeBeeTheme.shapes.pill,
                color = MaterialTheme.colorScheme.tertiaryContainer,
            )
            .padding(vertical = Spacing.xs, horizontal = Spacing.s),
    ) {
        Text(
            text = emoji,
            style = MaterialTheme.typography.bodySmall,
        )
        Spacer(Modifier.width(Spacing.xs))
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onTertiary,
        )
    }
}

@Preview(
    name = "Light Mode",
    showBackground = true,
)
@Preview(
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Composable
private fun CategoryChipPreview() {
    FeeBeeTheme {
        Surface {
            CategoryChip(
                text = "Food",
                emoji = "😊",
            )
        }
    }
}

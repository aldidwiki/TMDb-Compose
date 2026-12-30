package com.aldiprahasta.tmdb.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aldiprahasta.tmdb.ui.theme.DiscoverPreview

@Composable
internal fun DiscoverFilterChip(
        label: String,
        selected: Boolean,
        onClick: () -> Unit,
        modifier: Modifier = Modifier,
        enabled: Boolean = true,
        clickRole: Role = Role.Button,
        icon: ImageVector? = null,
        accentOutline: Boolean = false
) {
    val colors = MaterialTheme.colorScheme
    val outlineColor = if (selected || accentOutline) colors.primary else colors.outline
    Surface(
            onClick = onClick,
            enabled = enabled,
            modifier = modifier.semantics {
                this.selected = selected
                role = clickRole
            },
            shape = RoundedCornerShape(24.dp),
            color = if (selected) colors.primary else colors.surface,
            contentColor = when {
                selected -> colors.onPrimary
                accentOutline -> colors.primary
                else -> colors.onSurfaceVariant
            },
            border = BorderStroke(1.dp, outlineColor)
    ) {
        Row(
                modifier = Modifier.heightIn(min = 32.dp).padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) Icon(icon, contentDescription = null, modifier = Modifier.size(14.dp))
            Text(label, style = MaterialTheme.typography.labelMedium, textAlign = TextAlign.Center)
        }
    }
}

@Preview(widthDp = 390)
@Composable
private fun DiscoverFilterChipPreview() {
    DiscoverPreview {
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            DiscoverFilterChip(label = "Movies", selected = true, onClick = {})
            DiscoverFilterChip(label = "TV Shows", selected = false, onClick = {})
        }
    }
}

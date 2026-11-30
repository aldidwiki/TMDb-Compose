package com.aldiprahasta.tmdb.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.ui.theme.DiscoverPreview

@Composable
internal fun SearchField(
        state: TextFieldState,
        onSearch: () -> Unit,
        modifier: Modifier = Modifier,
        @StringRes placeholder: Int = R.string.search_hint
) {
    val colors = MaterialTheme.colorScheme
    val fieldLabel = stringResource(placeholder)
    val isEmpty = state.text.isEmpty()

    BasicTextField(
            state = state,
            modifier = modifier.fillMaxWidth().semantics { contentDescription = fieldLabel },
            lineLimits = TextFieldLineLimits.SingleLine,
            textStyle = MaterialTheme.typography.labelLarge.copy(color = colors.onSurface),
            cursorBrush = SolidColor(colors.primary),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            onKeyboardAction = { onSearch() },
            decorator = { input ->
                Surface(
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, colors.outline),
                        color = colors.surface
                ) {
                    Row(
                            modifier = Modifier.heightIn(min = 48.dp).padding(start = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                                imageVector = Icons.Outlined.Search,
                                contentDescription = null,
                                tint = colors.onSurfaceVariant,
                                modifier = Modifier.size(18.dp)
                        )
                        Box(modifier = Modifier.weight(1f).padding(end = if (isEmpty) 14.dp else 0.dp)) {
                            if (isEmpty) {
                                Text(
                                        text = fieldLabel,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = colors.onSurfaceVariant
                                )
                            }
                            input()
                        }
                        if (!isEmpty) {
                            IconButton(onClick = { state.clearText() }) {
                                Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = stringResource(R.string.search_clear),
                                        tint = colors.onSurfaceVariant,
                                        modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
    )
}

@Preview(widthDp = 390)
@Composable
private fun SearchFieldPreview() {
    DiscoverPreview {
        SearchField(state = rememberTextFieldState(initialText = "tom"), onSearch = {})
    }
}

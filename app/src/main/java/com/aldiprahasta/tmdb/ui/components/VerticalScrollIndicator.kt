package com.aldiprahasta.tmdb.ui.components

import androidx.compose.foundation.ScrollIndicatorState
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.nonInteractiveScrollbar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
internal fun Modifier.verticalScrollIndicator(state: ScrollIndicatorState?): Modifier {
    if (state == null) return this

    return nonInteractiveScrollbar(
            state = state,
            orientation = Orientation.Vertical,
            thumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
            trackColor = MaterialTheme.colorScheme.outlineVariant,
            fadeDelayMillis = 800,
            mainAxisTrackInset = 8.dp,
            crossAxisTrackInset = 6.dp
    )
}

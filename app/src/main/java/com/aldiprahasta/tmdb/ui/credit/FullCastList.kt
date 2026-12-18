package com.aldiprahasta.tmdb.ui.credit

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import com.aldiprahasta.tmdb.ui.components.DiscoverPersonAvatar
import com.aldiprahasta.tmdb.ui.components.DiscoverStatus
import com.aldiprahasta.tmdb.ui.components.SearchField
import com.aldiprahasta.tmdb.ui.components.verticalScrollIndicator
import com.aldiprahasta.tmdb.ui.theme.DiscoverPreview
import java.text.NumberFormat
import kotlinx.coroutines.flow.drop

@Composable
internal fun FullCastList(
        contentTitle: String,
        isTv: Boolean,
        cast: List<CastDomainModel>,
        onPersonClicked: (Int) -> Unit,
        onPersonLongPressed: (CastDomainModel) -> Unit,
        modifier: Modifier = Modifier
) {
    val type = stringResource(if (isTv) R.string.detail_series_type else R.string.search_type_movie)
    val searchState = rememberTextFieldState()
    val listState = rememberLazyListState()
    val focusManager = LocalFocusManager.current
    val query = searchState.text.toString().trim()
    val filteredCast = remember(cast, query) { cast.filterFullCast(query) }

    LaunchedEffect(searchState, listState) {
        snapshotFlow { searchState.text.toString().trim() }.drop(1).collect {
            listState.requestScrollToItem(0)
        }
    }

    Column(modifier = modifier) {
        Column(
                modifier = Modifier.fillMaxWidth().padding(start = 16.dp, top = 12.dp, end = 16.dp, bottom = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                if (contentTitle.isNotBlank()) {
                    Text(contentTitle, style = MaterialTheme.typography.titleMedium)
                }
                Text(
                        text = stringResource(
                                R.string.detail_cast_count,
                                type,
                                NumberFormat.getIntegerInstance().format(filteredCast.size)
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (cast.isNotEmpty()) {
                SearchField(
                        state = searchState,
                        onSearch = { focusManager.clearFocus() },
                        placeholder = R.string.detail_cast_search_hint
                )
            }
        }

        LazyColumn(
                modifier = Modifier.weight(1f).fillMaxWidth().verticalScrollIndicator(listState.scrollIndicatorState),
                state = listState,
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 20.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when {
                cast.isEmpty() -> item {
                    DiscoverStatus(stringResource(R.string.detail_cast_empty), Modifier.fillMaxWidth())
                }
                filteredCast.isEmpty() -> item { FullCastSearchEmpty() }
                else -> items(filteredCast) { person ->
                    FullCastCard(
                            person = person,
                            isTv = isTv,
                            onClick = { onPersonClicked(person.id) },
                            onLongClick = { onPersonLongPressed(person) }
                    )
                }
            }
        }
    }
}

internal fun List<CastDomainModel>.filterFullCast(query: String): List<CastDomainModel> {
    val term = query.trim()
    if (term.isEmpty()) return this
    return filter { person ->
        person.name.contains(term, ignoreCase = true) || person.characterName.contains(term, ignoreCase = true)
    }
}

@Composable
private fun FullCastSearchEmpty() {
    Column(
            modifier = Modifier.fillMaxWidth().padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
                text = stringResource(R.string.detail_cast_no_matches),
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.Center
        )
        Text(
                text = stringResource(R.string.detail_cast_no_matches_description),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun FullCastCard(person: CastDomainModel, isTv: Boolean, onClick: () -> Unit, onLongClick: () -> Unit) {
    Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            color = MaterialTheme.colorScheme.surface
    ) {
        Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = 72.dp).combinedClickable(
                        role = Role.Button,
                        onClick = onClick,
                        onLongClickLabel = stringResource(R.string.detail_cast_show_age),
                        onLongClick = onLongClick
                ).padding(horizontal = 12.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            DiscoverPersonAvatar(person.name, person.imagePath, Modifier.size(52.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(person.name, style = MaterialTheme.typography.labelLarge)
                if (person.characterName.isNotBlank()) {
                    Text(
                            text = person.characterName,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                person.totalEpisodeCount?.takeIf { isTv }?.let { count ->
                    Text(
                            text = pluralStringResource(R.plurals.detail_episode_count, count, count),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Preview(widthDp = 390)
@Composable
private fun FullCastCardPreview() {
    DiscoverPreview {
        FullCastCard(
                person = castPreviewSample,
                isTv = true,
                onClick = {},
                onLongClick = {}
        )
    }
}

@Preview(widthDp = 390, heightDp = 270)
@Composable
private fun FullCastListPreview() {
    DiscoverPreview {
        FullCastList(
                contentTitle = "The Last of Us",
                isTv = true,
                cast = listOf(castPreviewSample),
                onPersonClicked = {},
                onPersonLongPressed = {}
        )
    }
}

@Preview(widthDp = 390)
@Composable
private fun FullCastSearchEmptyPreview() {
    DiscoverPreview { FullCastSearchEmpty() }
}

private val castPreviewSample: CastDomainModel
    get() = CastDomainModel(
            id = 1,
            name = "Pedro Pascal",
            characterName = "Joel Miller",
            imagePath = null,
            order = 0,
            mediaType = null,
            releaseDate = null,
            totalEpisodeCount = 9
    )

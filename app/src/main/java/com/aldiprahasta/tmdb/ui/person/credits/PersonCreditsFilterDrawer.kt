package com.aldiprahasta.tmdb.ui.person.credits

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import com.aldiprahasta.tmdb.domain.model.GenreDomainModel
import com.aldiprahasta.tmdb.ui.components.DiscoverBottomSheet
import com.aldiprahasta.tmdb.ui.components.DiscoverFilterChip
import com.aldiprahasta.tmdb.ui.theme.DiscoverPreview
import com.aldiprahasta.tmdb.utils.UiState

internal val PersonCreditsFilterSaver = listSaver<PersonCreditsFilter, Any>(
        save = { listOf(it.type.name) + it.genreIds },
        restore = {
            PersonCreditsFilter(
                    type = PersonCreditType.valueOf(it.first() as String),
                    genreIds = it.drop(1).filterIsInstance<Int>().toSet()
            )
        }
)

@Composable
internal fun PersonCreditsFilterDrawer(
        credits: List<CastDomainModel>,
        appliedFilters: PersonCreditsFilter,
        movieGenres: UiState<List<GenreDomainModel>>,
        tvGenres: UiState<List<GenreDomainModel>>,
        onRetryGenres: (PersonCreditType) -> Unit,
        onDismiss: () -> Unit,
        onApply: (PersonCreditsFilter) -> Unit
) {
    var draft by rememberSaveable(appliedFilters, stateSaver = PersonCreditsFilterSaver) {
        mutableStateOf(appliedFilters)
    }
    val options = remember(credits, draft.type, movieGenres, tvGenres) {
        credits.creditGenreOptions(
                type = draft.type,
                movieGenres = (movieGenres as? UiState.Success)?.data.orEmpty(),
                tvGenres = (tvGenres as? UiState.Success)?.data.orEmpty()
        )
    }
    val genreStates = when (draft.type) {
        PersonCreditType.MOVIES -> listOf(movieGenres)
        PersonCreditType.TV -> listOf(tvGenres)
        PersonCreditType.ALL -> listOf(movieGenres, tvGenres)
    }

    DiscoverBottomSheet(
            title = stringResource(R.string.person_filter_credits),
            description = stringResource(R.string.person_filter_credits_description),
            onDismiss = onDismiss
    ) {
        PersonCreditsFilterContent(
                draft = draft,
                genres = options,
                loading = genreStates.any { it is UiState.Loading },
                failed = genreStates.any { it is UiState.Error },
                onTypeSelected = { draft = draft.withType(it, credits) },
                onGenreSelected = { id ->
                    draft = draft.copy(genreIds = if (id in draft.genreIds) draft.genreIds - id else draft.genreIds + id)
                },
                onRetryGenres = { onRetryGenres(draft.type) },
                onReset = { draft = PersonCreditsFilter() },
                onApply = { onApply(draft) }
        )
    }
}

@Composable
private fun PersonCreditsFilterContent(
        draft: PersonCreditsFilter,
        genres: List<GenreDomainModel>,
        loading: Boolean,
        failed: Boolean,
        onTypeSelected: (PersonCreditType) -> Unit,
        onGenreSelected: (Int) -> Unit,
        onRetryGenres: () -> Unit,
        onReset: () -> Unit,
        onApply: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(stringResource(R.string.explore_content_type), style = MaterialTheme.typography.labelLarge)
        FlowRow(
                modifier = Modifier.fillMaxWidth().selectableGroup(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            PersonCreditType.entries.forEach { type ->
                DiscoverFilterChip(
                        label = stringResource(when (type) {
                            PersonCreditType.MOVIES -> R.string.explore_tab_movies
                            PersonCreditType.TV -> R.string.explore_tab_shows
                            PersonCreditType.ALL -> R.string.explore_tab_all
                        }),
                        selected = draft.type == type,
                        onClick = { onTypeSelected(type) },
                        modifier = Modifier.widthIn(min = 76.dp),
                        clickRole = Role.RadioButton
                )
            }
        }
        Text(stringResource(R.string.explore_genre), style = MaterialTheme.typography.labelLarge)
        if (genres.isNotEmpty()) {
            FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                genres.forEach { genre ->
                    DiscoverFilterChip(
                            label = genre.name,
                            selected = genre.id in draft.genreIds,
                            onClick = { onGenreSelected(genre.id) },
                            modifier = Modifier.widthIn(min = 72.dp)
                    )
                }
            }
        }
        if (loading) {
            Text(stringResource(R.string.explore_genres_loading), style = MaterialTheme.typography.bodySmall)
        }
        if (failed) {
            Text(stringResource(R.string.explore_genres_error), style = MaterialTheme.typography.bodySmall)
            TextButton(onClick = onRetryGenres) { Text(stringResource(R.string.discover_retry)) }
        }
        if (genres.isEmpty() && !loading && !failed) {
            Text(stringResource(R.string.person_credits_no_genres), style = MaterialTheme.typography.bodySmall)
        }
        Row(
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                    onClick = onReset,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary)
            ) {
                Text(stringResource(R.string.explore_filter_reset))
            }
            Button(onClick = onApply, modifier = Modifier.weight(1f), shape = RoundedCornerShape(12.dp)) {
                Text(stringResource(R.string.explore_filter_apply))
            }
        }
    }
}

@Preview(widthDp = 390)
@Composable
private fun PersonCreditsFilterPreview() {
    DiscoverPreview {
        PersonCreditsFilterContent(
                draft = PersonCreditsFilter(genreIds = setOf(18)),
                genres = listOf(GenreDomainModel(18, "Drama"), GenreDomainModel(10765, "Sci-Fi & Fantasy")),
                loading = false,
                failed = false,
                onTypeSelected = {},
                onGenreSelected = {},
                onRetryGenres = {},
                onReset = {},
                onApply = {}
        )
    }
}

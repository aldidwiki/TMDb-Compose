package com.aldiprahasta.tmdb.ui.person.credits

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import com.aldiprahasta.tmdb.ui.components.DiscoverFilterChip
import com.aldiprahasta.tmdb.ui.components.DiscoverStatus
import com.aldiprahasta.tmdb.ui.components.DiscoverTopBar
import com.aldiprahasta.tmdb.ui.components.ImageType
import com.aldiprahasta.tmdb.ui.components.LoadingScreen
import com.aldiprahasta.tmdb.ui.components.MovieArtwork
import com.aldiprahasta.tmdb.ui.components.SearchField
import com.aldiprahasta.tmdb.ui.components.verticalScrollIndicator
import com.aldiprahasta.tmdb.ui.person.isScreenCredit
import com.aldiprahasta.tmdb.ui.person.personPreviewSample
import com.aldiprahasta.tmdb.ui.theme.DiscoverPreview
import com.aldiprahasta.tmdb.ui.theme.DiscoverTheme
import com.aldiprahasta.tmdb.utils.Constant
import com.aldiprahasta.tmdb.utils.UiState
import org.koin.androidx.compose.koinViewModel

@Composable
fun PersonCreditsScreen(
        personName: String,
        onBackPressed: () -> Unit,
        onCreditClicked: (Int, String?) -> Unit,
        modifier: Modifier = Modifier
) {
    val viewModel: PersonCreditsViewModel = koinViewModel()
    val credits by viewModel.credits.collectAsStateWithLifecycle()
    val screenCredits = remember(credits) {
        (credits as? UiState.Success)?.data.orEmpty().filter { it.isScreenCredit }
    }
    val searchState = rememberTextFieldState()
    val focusManager = LocalFocusManager.current
    var filters by rememberSaveable(stateSaver = PersonCreditsFilterSaver) { mutableStateOf(PersonCreditsFilter()) }
    var showFilter by rememberSaveable { mutableStateOf(false) }

    DiscoverTheme {
        Scaffold(
                modifier = modifier.fillMaxSize().imePadding(),
                containerColor = MaterialTheme.colorScheme.background,
                topBar = {
                    DiscoverTopBar(stringResource(R.string.person_all_credits), onBackPressed) {
                        DiscoverFilterChip(
                                label = stringResource(R.string.explore_filter),
                                selected = filters != PersonCreditsFilter(),
                                onClick = {
                                    focusManager.clearFocus()
                                    showFilter = true
                                },
                                modifier = Modifier.padding(end = 20.dp).widthIn(min = 100.dp),
                                enabled = screenCredits.isNotEmpty(),
                                icon = Icons.Default.FilterList,
                                accentOutline = true
                        )
                    }
                }
        ) { innerPadding ->
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                Surface(color = MaterialTheme.colorScheme.surface) {
                    Column(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (personName.isNotBlank()) {
                            Text(personName, style = MaterialTheme.typography.headlineSmall)
                        }
                        Text(
                                text = stringResource(R.string.person_credits_subtitle),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                SearchField(
                        state = searchState,
                        onSearch = { focusManager.clearFocus() },
                        modifier = Modifier.padding(start = 20.dp, top = 16.dp, end = 20.dp, bottom = 8.dp),
                        placeholder = R.string.person_credits_search_hint
                )

                when (credits) {
                    UiState.Loading -> LoadingScreen(Modifier.fillMaxSize())
                    is UiState.Error -> DiscoverStatus(
                            message = stringResource(R.string.person_credits_error),
                            onRetry = viewModel::retry,
                            modifier = Modifier.fillMaxSize()
                    )
                    is UiState.Success -> {
                        PersonCreditsResults(
                                credits = screenCredits,
                                query = searchState.text.toString().trim(),
                                filters = filters,
                                onClearSearch = { searchState.clearText() },
                                onResetFilters = { filters = PersonCreditsFilter() },
                                onCreditClicked = onCreditClicked
                        )
                    }
                }
            }
        }

        if (showFilter && credits is UiState.Success) {
            val movieGenres by viewModel.movieGenres.collectAsStateWithLifecycle()
            val tvGenres by viewModel.tvGenres.collectAsStateWithLifecycle()
            PersonCreditsFilterDrawer(
                    credits = screenCredits,
                    appliedFilters = filters,
                    movieGenres = movieGenres,
                    tvGenres = tvGenres,
                    onRetryGenres = viewModel::retryGenres,
                    onDismiss = { showFilter = false },
                    onApply = {
                        filters = it
                        showFilter = false
                    }
            )
        }
    }
}

@Composable
private fun PersonCreditsResults(
        credits: List<CastDomainModel>,
        query: String,
        filters: PersonCreditsFilter,
        onClearSearch: () -> Unit,
        onResetFilters: () -> Unit,
        onCreditClicked: (Int, String?) -> Unit
) {
    val results = remember(credits, query, filters) { credits.filterPersonCredits(query, filters) }
    when {
        credits.isEmpty() && query.isEmpty() -> DiscoverStatus(stringResource(R.string.person_no_credits), Modifier.fillMaxSize())
        results.isEmpty() -> PersonCreditsEmpty(
                searching = query.isNotEmpty(),
                onAction = if (query.isNotEmpty()) onClearSearch else onResetFilters
        )
        else -> key(query, filters) {
            val listState = rememberLazyListState()
            LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize().verticalScrollIndicator(listState.scrollIndicatorState),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(results) { credit ->
                    PersonCreditCard(credit, onClick = { onCreditClicked(credit.id, credit.mediaType) })
                }
            }
        }
    }
}

@Composable
private fun PersonCreditsEmpty(searching: Boolean, onAction: () -> Unit) {
    Box(Modifier.fillMaxSize().padding(20.dp), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                    text = stringResource(R.string.person_credits_no_matches),
                    style = MaterialTheme.typography.titleSmall,
                    textAlign = TextAlign.Center
            )
            TextButton(onClick = onAction) {
                Text(stringResource(if (searching) R.string.person_credits_clear_search else R.string.explore_filter_reset))
            }
        }
    }
}

@Composable
private fun PersonCreditCard(credit: CastDomainModel, onClick: () -> Unit) {
    val year = credit.releaseDate?.takeLast(4)?.takeIf { it.length == 4 && it.all(Char::isDigit) }
    val title = year?.let { stringResource(R.string.person_credit_with_year, credit.name, it) } ?: credit.name
    val isTv = credit.mediaType == Constant.TV_MEDIA_TYPE
    val type = stringResource(if (isTv) R.string.search_category_tv else R.string.search_type_movie)
    val episodes = credit.totalEpisodeCount?.takeIf { isTv && it > 0 }
    val metadata = if (episodes != null) {
        stringResource(
                R.string.search_result_subtitle,
                type,
                pluralStringResource(R.plurals.person_credit_episodes, episodes, episodes)
        )
    } else type

    Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
                modifier = Modifier.heightIn(min = 108.dp).padding(10.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
        ) {
            MovieArtwork(
                    imagePath = credit.imagePath,
                    imageType = ImageType.POSTER,
                    modifier = Modifier.width(56.dp).height(84.dp).clip(RoundedCornerShape(5.dp))
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                        text = title,
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                )
                if (credit.characterName.isNotBlank()) {
                    Text(
                            text = stringResource(R.string.person_credit_role, credit.characterName),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                        text = metadata,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}


@Preview(widthDp = 390)
@Composable
private fun PersonCreditCardPreview() {
    DiscoverPreview {
        PersonCreditCard(credit = personPreviewSample.credits.first(), onClick = {})
    }
}

@Preview(widthDp = 390)
@Composable
private fun PersonCreditsEmptyPreview() {
    DiscoverPreview {
        PersonCreditsEmpty(searching = true, onAction = {})
    }
}

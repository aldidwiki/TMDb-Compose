package com.aldiprahasta.tmdb.ui.explore

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.stringResource
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.ExploreQuery
import com.aldiprahasta.tmdb.domain.model.ExploreTab
import com.aldiprahasta.tmdb.ui.components.DiscoverBottomSheet
import com.aldiprahasta.tmdb.ui.components.DiscoverOptionsSheet

@Composable
internal fun ExploreSortDrawer(query: ExploreQuery, onDismiss: () -> Unit, onEvent: (ExploreEvent) -> Unit) {
    DiscoverOptionsSheet(
            title = stringResource(R.string.explore_sort),
            description = stringResource(
                    if (query.tab == ExploreTab.PEOPLE) R.string.explore_sort_people_description else R.string.explore_sort_description
            ),
            applyLabel = stringResource(R.string.explore_sort_apply),
            options = query.tab.sorts(),
            appliedOption = query.order,
            optionLabel = { stringResource(it.label) },
            onDismiss = onDismiss,
            onApply = {
                onEvent(ExploreEvent.ApplySort(it))
                onDismiss()
            }
    )
}

@Composable
internal fun ExploreFilterDrawer(state: ExploreState, onDismiss: () -> Unit, onEvent: (ExploreEvent) -> Unit) {
    var draft by remember(state.query.filters) { mutableStateOf(state.query.filters) }
    var showYearPicker by remember { mutableStateOf(false) }
    val isPeople = state.tab == ExploreTab.PEOPLE

    if (showYearPicker) {
        ExploreYearPicker(
                years = draft.years,
                onDismiss = { showYearPicker = false },
                onApply = { year ->
                    draft = draft.copy(years = year)
                    showYearPicker = false
                }
        )
        return
    }

    DiscoverBottomSheet(
            title = stringResource(state.tab.filterTitle),
            description = stringResource(
                    if (isPeople) R.string.explore_filter_people_description else R.string.explore_filter_description
            ),
            onDismiss = onDismiss
    ) {
        ExploreFilterOptions(
                state = state,
                draft = draft,
                onDraftChanged = { draft = it },
                onChooseYear = { showYearPicker = true },
                onDismiss = onDismiss,
                onEvent = onEvent
        )
    }
}

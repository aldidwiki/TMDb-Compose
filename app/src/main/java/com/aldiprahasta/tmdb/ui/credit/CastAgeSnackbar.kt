package com.aldiprahasta.tmdb.ui.credit

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalResources
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import com.aldiprahasta.tmdb.domain.usecase.GetCastAge
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import org.koin.compose.koinInject
import timber.log.Timber

@Composable
internal fun rememberCastAgeAction(
        contentId: Int,
        isTv: Boolean,
        releaseDate: String?,
        snackbarHost: SnackbarHostState
): (CastDomainModel) -> Unit {
    val getCastAge = koinInject<GetCastAge>()
    val resources = LocalResources.current
    val scope = rememberCoroutineScope()
    var lookup by remember { mutableStateOf<Job?>(null) }

    return { cast ->
        lookup?.cancel()
        lookup = scope.launch {
            val age = try {
                withTimeoutOrNull(12_000) {
                    if (isTv) getCastAge.forTv(contentId, cast.id, cast.roleCreditId)
                    else getCastAge.forMovie(cast.id, releaseDate)
                }
            } catch (error: CancellationException) {
                throw error
            } catch (error: Exception) {
                Timber.e(error)
                null
            }
            val message = when {
                age == null -> resources.getString(R.string.detail_cast_age_unavailable)
                isTv -> resources.getQuantityString(R.plurals.detail_cast_age_at_episode, age, cast.name, age)
                else -> resources.getQuantityString(R.plurals.detail_cast_age_at_movie_release, age, cast.name, age)
            }
            snackbarHost.showSnackbar(message, duration = SnackbarDuration.Short)
        }
    }
}

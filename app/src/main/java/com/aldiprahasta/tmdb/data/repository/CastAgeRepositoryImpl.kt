package com.aldiprahasta.tmdb.data.repository

import android.util.LruCache
import com.aldiprahasta.tmdb.data.source.remote.network.RemoteService
import com.aldiprahasta.tmdb.data.source.remote.response.TvRoleEpisodeResponse
import com.aldiprahasta.tmdb.data.source.remote.response.TvRoleSeasonResponse
import com.aldiprahasta.tmdb.domain.repository.CastAgeRepository
import com.aldiprahasta.tmdb.utils.parseCastDate

class CastAgeRepositoryImpl(private val service: RemoteService) : CastAgeRepository {
    private val birthdays = LruCache<Int, String>(100)
    private val appearances = LruCache<String, String>(100)

    override suspend fun birthday(personId: Int): String? =
            birthdays.get(personId) ?: service.getCastBirthday(personId).birthday
                    ?.takeIf { parseCastDate(it) != null }
                    ?.also { birthdays.put(personId, it) }

    override suspend fun firstTvAppearance(seriesId: Int, personId: Int, roleCreditId: String): String? {
        appearances.get(roleCreditId)?.let { return it }
        val media = service.getTvRoleCredit(roleCreditId).media ?: return null
        return firstRecordedEpisodeDate(
                episodes = media.episodes.orEmpty(),
                seasons = media.seasons.orEmpty(),
                loadSeasonEpisodes = { season ->
                    service.getTvSeasonDetail(seriesId, season)?.episodes.orEmpty().map { episode ->
                        TvRoleEpisodeResponse(season, episode.episodeNumber, episode.airDate)
                    }
                },
                hasRoleCredit = { season, episode ->
                    val credits = service.getEpisodeCast(seriesId, season, episode)
                    val cast = credits.cast.orEmpty() + credits.guestStars.orEmpty()
                    cast.any { it.id == personId && it.creditId == roleCreditId }
                }
        )?.also { appearances.put(roleCreditId, it) }
    }
}

internal suspend fun firstRecordedEpisodeDate(
        episodes: List<TvRoleEpisodeResponse>,
        seasons: List<TvRoleSeasonResponse>,
        loadSeasonEpisodes: suspend (Int) -> List<TvRoleEpisodeResponse>,
        hasRoleCredit: suspend (Int, Int) -> Boolean
): String? {
    var earliest = episodes.mapNotNull { episode ->
        episode.airDate?.takeIf { parseCastDate(it) != null }
    }.minOrNull()

    for (season in seasons.distinctBy { it.seasonNumber }.sortedBy { it.airDate.orEmpty() }) {
        val number = season.seasonNumber ?: continue
        val seasonDate = season.airDate?.takeIf { parseCastDate(it) != null }
        if (seasonDate != null && earliest?.let { seasonDate >= it } == true) continue

        val candidates = loadSeasonEpisodes(number).mapNotNull { episode ->
            val date = episode.airDate?.takeIf { parseCastDate(it) != null }
            val episodeNumber = episode.episodeNumber
            if (date != null && episodeNumber != null) date to episodeNumber else null
        }.sortedBy { it.first }

        for ((date, episodeNumber) in candidates) {
            if (earliest?.let { date >= it } == true) break
            if (hasRoleCredit(number, episodeNumber)) {
                earliest = date
                break
            }
        }
    }
    return earliest
}

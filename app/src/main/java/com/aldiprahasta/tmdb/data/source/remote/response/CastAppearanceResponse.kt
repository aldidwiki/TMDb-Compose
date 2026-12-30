package com.aldiprahasta.tmdb.data.source.remote.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CastBirthdayResponse(val birthday: String? = null)

@Serializable
data class TvRoleCreditResponse(val media: TvRoleMediaResponse? = null)

@Serializable
data class TvRoleMediaResponse(
        val episodes: List<TvRoleEpisodeResponse>? = null,
        val seasons: List<TvRoleSeasonResponse>? = null
)

@Serializable
data class TvRoleEpisodeResponse(
        @SerialName("season_number") val seasonNumber: Int? = null,
        @SerialName("episode_number") val episodeNumber: Int? = null,
        @SerialName("air_date") val airDate: String? = null
)

@Serializable
data class TvRoleSeasonResponse(
        @SerialName("season_number") val seasonNumber: Int? = null,
        @SerialName("air_date") val airDate: String? = null
)

@Serializable
data class EpisodeCastResponse(
        val cast: List<EpisodeCastMemberResponse>? = null,
        @SerialName("guest_stars") val guestStars: List<EpisodeCastMemberResponse>? = null
)

@Serializable
data class EpisodeCastMemberResponse(
        val id: Int? = null,
        @SerialName("credit_id") val creditId: String? = null
)

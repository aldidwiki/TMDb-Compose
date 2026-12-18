package com.aldiprahasta.tmdb.domain.repository

interface CastAgeRepository {
    suspend fun birthday(personId: Int): String?
    suspend fun firstTvAppearance(seriesId: Int, personId: Int, roleCreditId: String): String?
}

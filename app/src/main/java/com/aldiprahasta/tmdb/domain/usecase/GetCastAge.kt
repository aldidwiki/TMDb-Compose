package com.aldiprahasta.tmdb.domain.usecase

import com.aldiprahasta.tmdb.domain.repository.CastAgeRepository
import com.aldiprahasta.tmdb.utils.castAgeOn

class GetCastAge(private val repository: CastAgeRepository) {
    suspend fun forMovie(personId: Int, releaseDate: String?): Int? {
        if (releaseDate.isNullOrBlank()) return null
        return castAgeOn(repository.birthday(personId), releaseDate)
    }

    suspend fun forTv(seriesId: Int, personId: Int, roleCreditId: String?): Int? {
        if (roleCreditId.isNullOrBlank()) return null
        val birthday = repository.birthday(personId) ?: return null
        return castAgeOn(birthday, repository.firstTvAppearance(seriesId, personId, roleCreditId))
    }
}

package com.aldiprahasta.tmdb.ui.person.credits

import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import com.aldiprahasta.tmdb.domain.model.GenreDomainModel
import com.aldiprahasta.tmdb.ui.person.isScreenCredit
import com.aldiprahasta.tmdb.utils.Constant

internal enum class PersonCreditType(private val mediaType: String?) {
    MOVIES(Constant.MOVIE_MEDIA_TYPE),
    TV(Constant.TV_MEDIA_TYPE),
    ALL(null);

    fun includes(credit: CastDomainModel): Boolean =
            if (mediaType == null) credit.isScreenCredit else credit.mediaType == mediaType
}

internal data class PersonCreditsFilter(
        val type: PersonCreditType = PersonCreditType.ALL,
        val genreIds: Set<Int> = emptySet()
) {
    fun withType(type: PersonCreditType, credits: List<CastDomainModel>): PersonCreditsFilter =
            copy(type = type, genreIds = genreIds.intersect(credits.creditGenreIds(type)))
}

internal fun List<CastDomainModel>.filterPersonCredits(
        query: String,
        filters: PersonCreditsFilter
): List<CastDomainModel> {
    val term = query.trim()
    return filter { credit ->
        filters.type.includes(credit) &&
                (filters.genreIds.isEmpty() || credit.genreIds.orEmpty().any { it in filters.genreIds }) &&
                (term.isEmpty() || credit.name.contains(term, ignoreCase = true) ||
                        credit.characterName.contains(term, ignoreCase = true))
    }
}

internal fun List<CastDomainModel>.creditGenreOptions(
        type: PersonCreditType,
        movieGenres: List<GenreDomainModel>,
        tvGenres: List<GenreDomainModel>
): List<GenreDomainModel> = buildList<GenreDomainModel> {
    if (type != PersonCreditType.TV) {
        val used = this@creditGenreOptions.creditGenreIds(PersonCreditType.MOVIES)
        addAll(movieGenres.filter { it.id in used })
    }
    if (type != PersonCreditType.MOVIES) {
        val used = this@creditGenreOptions.creditGenreIds(PersonCreditType.TV)
        addAll(tvGenres.filter { it.id in used })
    }
}.distinctBy { it.id }.sortedBy { it.name }

private fun List<CastDomainModel>.creditGenreIds(type: PersonCreditType): Set<Int> = asSequence()
        .filter(type::includes)
        .flatMap { it.genreIds.orEmpty() }
        .toSet()

package com.aldiprahasta.tmdb.ui.person.credits

import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import com.aldiprahasta.tmdb.domain.model.GenreDomainModel
import com.aldiprahasta.tmdb.utils.Constant
import org.junit.Assert.assertEquals
import org.junit.Test

class PersonCreditsFilterTest {
    private val movie = credit(1, "Dune", "Lady Jessica", Constant.MOVIE_MEDIA_TYPE, listOf(18, 878))
    private val show = credit(2, "Silo", "Juliette Nichols", Constant.TV_MEDIA_TYPE, listOf(18, 10765))
    private val unratedGenre = credit(3, "Untitled", "Self", Constant.TV_MEDIA_TYPE, null)
    private val credits = listOf(movie, show, unratedGenre)
    private val drama = GenreDomainModel(18, "Drama")
    private val scienceFiction = GenreDomainModel(878, "Science Fiction")
    private val scienceFictionAndFantasy = GenreDomainModel(10765, "Sci-Fi & Fantasy")
    private val movieGenres = listOf(drama, scienceFiction, GenreDomainModel(35, "Comedy"))
    private val tvGenres = listOf(drama, scienceFictionAndFantasy, GenreDomainModel(99, "Documentary"))

    @Test
    fun offersOnlyGenresFromCreditsOfTheSelectedType() {
        assertEquals(listOf(drama, scienceFiction), credits.creditGenreOptions(PersonCreditType.MOVIES, movieGenres, tvGenres))
        assertEquals(listOf(drama, scienceFictionAndFantasy), credits.creditGenreOptions(PersonCreditType.TV, movieGenres, tvGenres))
        assertEquals(
                listOf(drama, scienceFictionAndFantasy, scienceFiction),
                credits.creditGenreOptions(PersonCreditType.ALL, movieGenres, tvGenres)
        )
    }

    @Test
    fun searchMatchesTitleOrCharacterWithinAppliedFilters() {
        val tv = PersonCreditsFilter(type = PersonCreditType.TV, genreIds = setOf(18))
        assertEquals(listOf(show), credits.filterPersonCredits("  juLIETTE ", tv))
        assertEquals(listOf(show), credits.filterPersonCredits("silo", tv))
        assertEquals(emptyList<CastDomainModel>(), credits.filterPersonCredits("jessica", tv))
        assertEquals(listOf(show), credits.filterPersonCredits("", tv))
    }

    @Test
    fun anySelectedGenreCanMatchAndCreditsKeepTheirOrder() {
        val filters = PersonCreditsFilter(genreIds = setOf(878, 10765))
        assertEquals(listOf(movie, show), credits.filterPersonCredits("", filters))
        assertEquals(credits, credits.filterPersonCredits(" ", PersonCreditsFilter()))
    }

    @Test
    fun switchingTypeDropsGenresMissingFromThatTypesCredits() {
        val filters = PersonCreditsFilter(genreIds = setOf(18, 878, 10765))
        assertEquals(
                PersonCreditsFilter(type = PersonCreditType.TV, genreIds = setOf(18, 10765)),
                filters.withType(PersonCreditType.TV, credits)
        )
    }

    private fun credit(id: Int, name: String, character: String, mediaType: String, genreIds: List<Int>?) =
            CastDomainModel(
                    id = id,
                    name = name,
                    characterName = character,
                    imagePath = null,
                    order = 0,
                    mediaType = mediaType,
                    releaseDate = null,
                    totalEpisodeCount = null,
                    genreIds = genreIds
            )
}

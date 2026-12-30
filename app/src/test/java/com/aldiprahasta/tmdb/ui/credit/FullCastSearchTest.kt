package com.aldiprahasta.tmdb.ui.credit

import com.aldiprahasta.tmdb.domain.model.CastDomainModel
import org.junit.Assert.assertEquals
import org.junit.Test

class FullCastSearchTest {
    private val rebecca = castMember(1, "Rebecca Ferguson", "Lady Jessica")
    private val javier = castMember(2, "Javier Bardem", "Stilgar")
    private val cast = listOf(rebecca, javier)

    @Test
    fun findsActorOrCharacterIgnoringCaseAndSurroundingSpaces() {
        assertEquals(listOf(rebecca), cast.filterFullCast("  FERGUSON "))
        assertEquals(listOf(rebecca), cast.filterFullCast("jessica"))
        assertEquals(listOf(javier), cast.filterFullCast("STILGAR"))
    }

    @Test
    fun preservesCreditOrderAndReturnsAllCastForBlankQuery() {
        assertEquals(cast, cast.filterFullCast(" "))
        assertEquals(cast, cast.filterFullCast("a"))
    }

    @Test
    fun unmatchedQueryReturnsNoCast() {
        assertEquals(emptyList<CastDomainModel>(), cast.filterFullCast("Gandalf"))
        assertEquals(emptyList<CastDomainModel>(), emptyList<CastDomainModel>().filterFullCast("Jess"))
    }

    private fun castMember(id: Int, name: String, character: String) = CastDomainModel(
            id = id,
            name = name,
            characterName = character,
            imagePath = null,
            order = id,
            mediaType = null,
            releaseDate = null,
            totalEpisodeCount = null
    )
}

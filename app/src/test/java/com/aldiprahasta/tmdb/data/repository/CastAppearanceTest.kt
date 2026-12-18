package com.aldiprahasta.tmdb.data.repository

import com.aldiprahasta.tmdb.data.source.remote.response.TvRoleEpisodeResponse
import com.aldiprahasta.tmdb.data.source.remote.response.TvRoleSeasonResponse
import com.aldiprahasta.tmdb.utils.castAgeOn
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CastAppearanceTest {
    @Test
    fun `first valid credited episode is selected by date`() = runBlocking {
        val episodes = listOf(
                TvRoleEpisodeResponse(6, 10, "2016-06-26"),
                TvRoleEpisodeResponse(6, 7, "2016-06-05"),
                TvRoleEpisodeResponse(6, 6, "2016-02-30")
        )
        val appearance = firstRecordedEpisodeDate(episodes, emptyList(), { error("No seasons expected") }) { _, _ ->
            error("Episode credits already establish the date")
        }
        assertEquals("2016-06-05", appearance)
    }

    @Test
    fun `earlier season requires a matching episode credit and later seasons can be skipped`() = runBlocking {
        val checked = mutableListOf<Int>()
        val appearance = firstRecordedEpisodeDate(
                listOf(TvRoleEpisodeResponse(0, 4, "2022-07-01")),
                listOf(TvRoleSeasonResponse(3, "2023-01-01"), TvRoleSeasonResponse(2, "2022-01-01")),
                { season ->
                    assertEquals(2, season)
                    listOf(TvRoleEpisodeResponse(2, 2, "2022-02-01"), TvRoleEpisodeResponse(2, 1, "2022-01-01"))
                }
        ) { _, episode ->
            checked += episode
            episode == 2
        }

        assertEquals("2022-02-01", appearance)
        assertEquals(listOf(1, 2), checked)
    }

    @Test
    fun `season premiere alone is insufficient and episode dates can be missing`() = runBlocking {
        val appearance = firstRecordedEpisodeDate(
                listOf(TvRoleEpisodeResponse(0, 1, null)),
                listOf(TvRoleSeasonResponse(1, "2022-01-01")),
                { listOf(TvRoleEpisodeResponse(1, 1, "2022-01-01")) },
                { _, _ -> false }
        )
        assertNull(appearance)
    }

    @Test
    fun `age uses the actual birthday and rejects invalid or missing dates`() {
        assertEquals(27, castAgeOn("1995-12-27", "2023-12-26"))
        assertEquals(28, castAgeOn("1995-12-27", "2023-12-27"))
        assertEquals(23, castAgeOn("2000-03-01", "2024-02-29"))
        assertNull(castAgeOn("1995-12-27", "1994-12-27"))
        assertNull(castAgeOn("1995-12-27", null))
        assertNull(castAgeOn("1995-02-30", "2023-12-27"))
    }
}

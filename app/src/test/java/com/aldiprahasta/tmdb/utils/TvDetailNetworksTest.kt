package com.aldiprahasta.tmdb.utils

import com.aldiprahasta.tmdb.data.source.remote.response.tv.TvDetailResponse
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TvDetailNetworksTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun `networks preserve API order and keep names when a logo is missing`() {
        val detail = decodeTvDetail(
                """,
                "networks": [
                    {"id": 49, "name": "HBO", "logo_path": "/hbo.png", "origin_country": "US"},
                    {"id": 2552, "name": "Apple TV", "logo_path": "/apple.png"},
                    {"id": 6, "name": "NBC", "logo_path": null},
                    {"id": 19, "name": "FOX", "logo_path": " "},
                    {"id": 16, "name": "CBS"},
                    {"id": 99, "name": " ", "logo_path": "/unnamed.png"}
                ]
                """.trimIndent()
        ).mapTvDetailResponseToContentDetailDomainModel()

        assertEquals(listOf("HBO", "Apple TV", "NBC", "FOX", "CBS"), detail.networks.map { it.name })
        assertEquals(listOf("/hbo.png", "/apple.png", null, null, null), detail.networks.map { it.logoPath })
    }

    @Test
    fun `missing null and empty networks map to an empty list`() {
        val networkFields = listOf("", """, "networks": null""", """, "networks": []""")

        networkFields.forEach { field ->
            val detail = decodeTvDetail(field).mapTvDetailResponseToContentDetailDomainModel()

            assertTrue(detail.networks.isEmpty())
        }
    }

    private fun decodeTvDetail(networkField: String): TvDetailResponse = json.decodeFromString(
            """
            {
                "id": 100,
                "name": "Sample show",
                "first_air_date": null,
                "overview": null,
                "number_of_episodes": null,
                "poster_path": null,
                "backdrop_path": null,
                "genres": null,
                "original_name": null,
                "popularity": null,
                "vote_average": null,
                "number_of_seasons": null,
                "last_air_date": null,
                "vote_count": null,
                "homepage": null,
                "status": null,
                "videos": null,
                "aggregate_credits": null,
                "seasons": null
                $networkField
            }
            """.trimIndent()
    )
}

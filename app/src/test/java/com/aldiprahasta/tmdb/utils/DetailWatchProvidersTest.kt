package com.aldiprahasta.tmdb.utils

import com.aldiprahasta.tmdb.data.source.remote.response.movie.MovieDetailResponse
import com.aldiprahasta.tmdb.data.source.remote.response.tv.TvDetailResponse
import com.aldiprahasta.tmdb.domain.model.ContentDetailDomainModel
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DetailWatchProvidersTest {
    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun `movie and TV include all Indonesian options once per provider`() {
        val details = decodeDetails(
                """,
                "watch/providers": {"results": {
                    "ID": {
                        "link": "https://www.themoviedb.org/movie/100/watch?locale=ID",
                        "flatrate": [{"provider_id": 8, "provider_name": "Netflix", "logo_path": "/netflix.jpg"}],
                        "free": [{"provider_id": 1, "provider_name": "Free service", "logo_path": "/free.jpg"}],
                        "ads": [{"provider_id": 2, "provider_name": "Ad-supported service", "logo_path": "/ads.jpg"}],
                        "rent": [{"provider_id": 3, "provider_name": "Rent service", "logo_path": "/rent.jpg"}],
                        "buy": [
                            {"provider_id": 3, "provider_name": "Rent service", "logo_path": "/rent.jpg"},
                            {"provider_id": 4, "provider_name": "Buy service", "logo_path": "/buy.jpg"}
                        ]
                    },
                    "US": {"flatrate": [{"provider_id": 10, "provider_name": "US only", "logo_path": "/us.jpg"}]}
                }}
                """.trimIndent()
        )

        details.forEach { detail ->
            assertEquals(
                    listOf("Netflix", "Free service", "Ad-supported service", "Rent service", "Buy service"),
                    detail.watchProviders.map { it.name }
            )
            assertEquals(
                    listOf("/netflix.jpg", "/free.jpg", "/ads.jpg", "/rent.jpg", "/buy.jpg"),
                    detail.watchProviders.map { it.logoPath }
            )
        }
    }

    @Test
    fun `missing regional data and other countries produce no provider logos`() {
        val providerFields = listOf(
                "",
                """, "watch/providers": null""",
                """, "watch/providers": {"results": {}}""",
                """, "watch/providers": {"results": {"ID": {"flatrate": [], "rent": null}}}""",
                """, "watch/providers": {"results": {"US": {"flatrate": [
                    {"provider_id": 8, "provider_name": "Netflix", "logo_path": "/netflix.jpg"}
                ]}}}"""
        )

        providerFields.forEach { field ->
            assertTrue(decodeDetails(field).all { it.watchProviders.isEmpty() })
        }
    }

    @Test
    fun `only providers with usable logos appear and a later valid logo can supply a duplicate`() {
        val details = decodeDetails(
                """,
                "watch/providers": {"results": {"ID": {
                    "flatrate": [
                        {"provider_id": 8, "provider_name": "Netflix", "logo_path": null},
                        {"provider_id": 2, "provider_name": "No logo", "logo_path": " "}
                    ],
                    "rent": [{"provider_id": 8, "provider_name": "Netflix", "logo_path": "/netflix.jpg"}]
                }}}
                """.trimIndent()
        )

        details.forEach { detail ->
            assertEquals(listOf("Netflix"), detail.watchProviders.map { it.name })
        }
    }

    private fun decodeDetails(providerField: String): List<ContentDetailDomainModel> {
        val payload = """
            {
                "id": 100,
                "name": "Sample series",
                "title": "Sample movie",
                "first_air_date": null,
                "last_air_date": null,
                "release_date": null,
                "release_dates": null,
                "overview": null,
                "number_of_episodes": null,
                "number_of_seasons": null,
                "poster_path": null,
                "backdrop_path": null,
                "genres": null,
                "original_name": null,
                "original_title": null,
                "popularity": null,
                "vote_average": null,
                "vote_count": null,
                "runtime": null,
                "homepage": null,
                "status": null,
                "videos": null,
                "credits": null,
                "aggregate_credits": null,
                "seasons": null
                $providerField
            }
        """.trimIndent()
        return listOf(
                json.decodeFromString<MovieDetailResponse>(payload).mapMovieDetailResponseToMovieDetailDomainModel(),
                json.decodeFromString<TvDetailResponse>(payload).mapTvDetailResponseToContentDetailDomainModel()
        )
    }
}

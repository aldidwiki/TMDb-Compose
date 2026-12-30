package com.aldiprahasta.tmdb.navigation

import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.aldiprahasta.tmdb.utils.MediaType

interface TMDbDestinations {
    val route: String
}

object Dashboard : TMDbDestinations {
    override val route: String = "dashboard"
}

object Explore : TMDbDestinations {
    override val route: String = "explore"
}

object GenreMovieListing : TMDbDestinations {
    override val route: String = "genre_movie_listing"
    const val GENRE_ID_ARG = "genre_id"
    const val GENRE_NAME_ARG = "genre_name"
    val routeWithArgs = "$route/{$GENRE_ID_ARG}/{$GENRE_NAME_ARG}"
    val arguments = listOf(
            navArgument(GENRE_ID_ARG) {
                type = NavType.IntType
            },
            navArgument(GENRE_NAME_ARG) {
                type = NavType.StringType
            }
    )
}

object Search : TMDbDestinations {
    override val route: String = "search"
}

object Favorite : TMDbDestinations {
    override val route: String = "favorite"
}

object ImageGallery : TMDbDestinations {
    override val route: String = "image_preview"
    const val CONTENT_ID_ARG = "content_id"
    const val CONTENT_NAME_ARG = "content_name"
    const val CONTENT_TYPE_ARG = "content_type"
    val routeWithArgs = "$route/{$CONTENT_ID_ARG}?name={$CONTENT_NAME_ARG}&type={$CONTENT_TYPE_ARG}"
    val arguments = listOf(
            navArgument(CONTENT_ID_ARG) {
                type = NavType.IntType
            },
            navArgument(CONTENT_NAME_ARG) {
                type = NavType.StringType
                defaultValue = ""
            },
            navArgument(CONTENT_TYPE_ARG) {
                type = NavType.StringType
                defaultValue = MediaType.PERSON_TYPE.name
            }
    )
}

object ContentDetail : TMDbDestinations {
    override val route: String = "content_detail"
    const val CONTENT_ID_ARG = "content_id"
    const val CONTENT_TYPE_ARG = "content_type"
    val routeWithArgs = "$route/{$CONTENT_ID_ARG}/{$CONTENT_TYPE_ARG}"
    val arguments = listOf(
            navArgument(CONTENT_ID_ARG) {
                type = NavType.IntType
            },
            navArgument(CONTENT_TYPE_ARG) {
                type = NavType.StringType
            }
    )
}

object TvSeasonDetail : TMDbDestinations {
    override val route: String = "tv_season_detail"
    const val TV_ID_ARG = "tv_id_arg"
    const val TV_SEASON_NUMBER_ARG = "tv_season_number_arg"
    val routeWithArgs = "$route/{$TV_ID_ARG}/{$TV_SEASON_NUMBER_ARG}"
    val arguments = listOf(
            navArgument(TV_ID_ARG) {
                type = NavType.IntType
            },
            navArgument(TV_SEASON_NUMBER_ARG) {
                type = NavType.IntType
            }
    )
}

object PersonDetail : TMDbDestinations {
    override val route: String = "person_detail"
    const val PERSON_ID_ARG = "person_id"
    val routeWithArgs = "$route/{$PERSON_ID_ARG}"
    val arguments = listOf(navArgument(PERSON_ID_ARG) {
        type = NavType.IntType
    })
}

object PersonCredits : TMDbDestinations {
    override val route: String = "person_credits"
    const val PERSON_ID_ARG = "person_id"
    const val PERSON_NAME_ARG = "person_name"
    val routeWithArgs = "$route/{$PERSON_ID_ARG}?name={$PERSON_NAME_ARG}"
    val arguments = listOf(
            navArgument(PERSON_ID_ARG) { type = NavType.IntType },
            navArgument(PERSON_NAME_ARG) {
                type = NavType.StringType
                defaultValue = ""
            }
    )
}

object CreditDetail : TMDbDestinations {
    override val route: String = "credit_detail"
    const val CONTENT_ID_ARG = "content_id"
    const val CONTENT_TYPE_ARG = "content_type"
    const val CONTENT_TITLE_ARG = "content_title"
    const val RELEASE_DATE_ARG = "release_date"
    val routeWithArgs = "$route/{$CONTENT_ID_ARG}/{$CONTENT_TYPE_ARG}?title={$CONTENT_TITLE_ARG}&releaseDate={$RELEASE_DATE_ARG}"
    val arguments = listOf(
            navArgument(CONTENT_ID_ARG) {
                type = NavType.IntType
            },
            navArgument(CONTENT_TYPE_ARG) {
                type = NavType.StringType
            },
            navArgument(CONTENT_TITLE_ARG) {
                type = NavType.StringType
                defaultValue = ""
            },
            navArgument(RELEASE_DATE_ARG) {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            }
    )
}

object SimilarContentListing : TMDbDestinations {
    override val route: String = "similar_content"
    const val CONTENT_ID_ARG = "content_id"
    const val CONTENT_TYPE_ARG = "content_type"
    const val CONTENT_TITLE_ARG = "content_title"
    const val GENRES_ARG = "genres"
    val routeWithArgs = "$route/{$CONTENT_ID_ARG}/{$CONTENT_TYPE_ARG}?title={$CONTENT_TITLE_ARG}&genres={$GENRES_ARG}"
    val arguments = listOf(
            navArgument(CONTENT_ID_ARG) { type = NavType.IntType },
            navArgument(CONTENT_TYPE_ARG) { type = NavType.StringType },
            navArgument(CONTENT_TITLE_ARG) {
                type = NavType.StringType
                defaultValue = ""
            },
            navArgument(GENRES_ARG) {
                type = NavType.StringType
                defaultValue = ""
            }
    )
}

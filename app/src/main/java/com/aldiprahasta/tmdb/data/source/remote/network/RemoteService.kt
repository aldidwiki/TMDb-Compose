package com.aldiprahasta.tmdb.data.source.remote.network

import com.aldiprahasta.tmdb.data.source.remote.response.CastBirthdayResponse
import com.aldiprahasta.tmdb.data.source.remote.response.CreditResponse
import com.aldiprahasta.tmdb.data.source.remote.response.EpisodeCastResponse
import com.aldiprahasta.tmdb.data.source.remote.response.ExploreResponse
import com.aldiprahasta.tmdb.data.source.remote.response.GenreResponse
import com.aldiprahasta.tmdb.data.source.remote.response.ImageResponse
import com.aldiprahasta.tmdb.data.source.remote.response.SimilarResponse
import com.aldiprahasta.tmdb.data.source.remote.response.TvRoleCreditResponse
import com.aldiprahasta.tmdb.data.source.remote.response.VideoResponse
import com.aldiprahasta.tmdb.data.source.remote.response.movie.MovieDetailResponse
import com.aldiprahasta.tmdb.data.source.remote.response.movie.MovieResponse
import com.aldiprahasta.tmdb.data.source.remote.response.person.PersonResponse
import com.aldiprahasta.tmdb.data.source.remote.response.search.SearchResponse
import com.aldiprahasta.tmdb.data.source.remote.response.tv.TvDetailResponse
import com.aldiprahasta.tmdb.data.source.remote.response.tv.TvSeasonResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.QueryMap

interface RemoteService {
    @GET("discover/{kind}")
    suspend fun discoverExploreContent(
            @Path("kind") kind: String,
            @Query("page") page: Int,
            @QueryMap filters: Map<String, String>
    ): ExploreResponse

    @GET("{kind}/{list}")
    suspend fun getExploreList(
            @Path("kind") kind: String,
            @Path("list") list: String,
            @Query("page") page: Int,
            @Query("region") region: String? = null,
            @Query("timezone") timezone: String? = null
    ): ExploreResponse

    @GET("trending/person/week")
    suspend fun getExploreTrendingPeople(@Query("page") page: Int): ExploreResponse

    @GET("trending/movie/day")
    suspend fun getTrendingMovies(): MovieResponse?

    @GET("movie/now_playing")
    suspend fun getNowPlayingMovies(@Query("region") region: String): MovieResponse?

    @GET("discover/movie")
    suspend fun getMoviesByGenre(
            @Query("with_genres") genreId: Int,
            @Query("sort_by") sort: String,
            @Query("page") page: Int,
            @Query("primary_release_year") releaseYear: Int?,
            @Query("vote_average.gte") minimumRating: Int?
    ): MovieResponse

    @GET("movie/{movie_id}/videos")
    suspend fun getMovieVideos(@Path("movie_id") movieId: Int): VideoResponse?

    @GET("movie/{movie_id}?append_to_response=release_dates,credits,videos,watch/providers")
    suspend fun getMovieDetail(@Path("movie_id") movieId: Int): MovieDetailResponse?

    @GET("person/{person_id}?append_to_response=external_ids,combined_credits")
    suspend fun getPersonDetail(@Path("person_id") personId: Int): PersonResponse?

    @GET("person/{person_id}")
    suspend fun getCastBirthday(@Path("person_id") personId: Int): CastBirthdayResponse

    @GET("credit/{credit_id}")
    suspend fun getTvRoleCredit(@Path("credit_id") creditId: String): TvRoleCreditResponse

    @GET("tv/{tv_id}/season/{season_number}/episode/{episode_number}/credits")
    suspend fun getEpisodeCast(
            @Path("tv_id") tvId: Int,
            @Path("season_number") seasonNumber: Int,
            @Path("episode_number") episodeNumber: Int
    ): EpisodeCastResponse

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCredits(@Path("movie_id") movieId: Int): CreditResponse?

    @GET("movie/{movie_id}/similar")
    suspend fun getSimilarMovies(@Path("movie_id") movieId: Int, @Query("page") page: Int): SimilarResponse

    @GET("person/{person_id}/combined_credits")
    suspend fun getPersonCredits(@Path("person_id") personId: Int): CreditResponse?

    @GET("tv/{tv_id}?append_to_response=videos,aggregate_credits,watch/providers")
    suspend fun getTvDetail(@Path("tv_id") tvId: Int): TvDetailResponse?

    @GET("tv/{tv_id}/aggregate_credits")
    suspend fun getTvCredits(@Path("tv_id") tvId: Int): CreditResponse?

    @GET("tv/{tv_id}/similar")
    suspend fun getSimilarShows(@Path("tv_id") tvId: Int, @Query("page") page: Int): SimilarResponse

    @GET("tv/{tv_id}/season/{season_number}")
    suspend fun getTvSeasonDetail(
            @Path("tv_id") tvId: Int,
            @Path("season_number") seasonNumber: Int
    ): TvSeasonResponse?

    @GET("search/multi")
    suspend fun getSearchResults(
            @Query("query") query: String,
            @Query("page") page: Int
    ): SearchResponse

    @GET("search/movie")
    suspend fun searchMovies(
            @Query("query") query: String,
            @Query("page") page: Int
    ): SearchResponse

    @GET("search/tv")
    suspend fun searchTv(
            @Query("query") query: String,
            @Query("page") page: Int
    ): SearchResponse

    @GET("search/person")
    suspend fun searchPeople(
            @Query("query") query: String,
            @Query("page") page: Int
    ): SearchResponse

    @GET("genre/movie/list")
    suspend fun getMovieGenres(): GenreResponse?

    @GET("genre/tv/list")
    suspend fun getTvGenres(): GenreResponse?

    @GET("movie/{movie_id}/images")
    suspend fun getMovieImages(@Path("movie_id") movieId: Int): ImageResponse?

    @GET("tv/{tv_id}/images")
    suspend fun getTvImages(@Path("tv_id") tvId: Int): ImageResponse?

    @GET("person/{person_id}/images")
    suspend fun getPersonImages(@Path("person_id") personId: Int): ImageResponse?
}

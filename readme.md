# TMDb App

TMDb is an Android app for browsing movies, TV shows, and people using [The Movie Database API](https://www.themoviedb.org/documentation/api). Find a title, see where it’s available in Indonesia, or follow a cast member to their other roles.

## Discover movies, TV shows, and people

Home shows trending movies, films now playing, and genres. Open a genre to sort its movies or narrow the list by release year and minimum rating. The trailer picker opens the selected video on YouTube.

| Home | Trailer picker | Browse by genre |
| :---: | :---: | :---: |
| ![Home with Trending Now, Now Playing, and Browse by Genre](screenshots/codex/home.jpeg) | ![Trailer picker with three videos to choose from](screenshots/codex/trailer.jpeg) | ![Action movies with sort, release year, and rating controls](screenshots/codex/genre.jpeg) |

Explore brings movies, TV shows, and people together and has a tab for each. Movie and TV filters include genre, year, and minimum rating. The People tab can filter by department and whether someone is known for movie or TV work.

| Explore all | Explore movies | Explore TV shows |
| :---: | :---: | :---: |
| ![Explore All showing a film, a TV series, and a person](screenshots/codex/explore-all.jpeg) | ![Movies tab with Now Playing, Top Rated, and Upcoming options](screenshots/codex/explore-movies.jpeg) | ![TV Shows tab with TV browsing categories and results](screenshots/codex/explore-tv.jpeg) |

| Explore people | Movie filters | Sort movies |
| :---: | :---: | :---: |
| ![People tab showing names and departments](screenshots/codex/explore-people.jpeg) | ![Movie filter panel with genre, year, and minimum rating](screenshots/codex/explore-filters.jpeg) | ![Explore movie sort options](screenshots/codex/explore-sort.jpeg) |

## Search and favorites

Search across movies, TV shows, and people, then select a category to narrow the results. Save any of these to Favorites and sort your saved items by newest or oldest addition.

| Search | Favorites | Sort favorites |
| :---: | :---: | :---: |
| ![Search results for Dune with the Movies category selected](screenshots/codex/search.jpeg) | ![Favorites list containing a movie, a TV show, and a person](screenshots/codex/favorites.jpeg) | ![Favorites sort options ordered by when items were added](screenshots/codex/favorites-sort.jpeg) |

## Movie and TV details

Read the overview, check the rating, watch trailers, and browse similar titles. On a TV show, select a season to preview episodes or open its full episode list.

| Movie details | TV show details | Similar movies |
| :---: | :---: | :---: |
| ![Dune Part Two details with backdrop, rating, and overview](screenshots/codex/movie-detail.jpeg) | ![The Last of Us details with rating and overview](screenshots/codex/tv-detail.jpeg) | ![More like Dune Part Two with similar movie results](screenshots/codex/similar.jpeg) |

| Seasons | Episode list |
| :---: | :---: |
| ![The Last of Us season selector and episode preview](screenshots/codex/tv-seasons.jpeg) | ![Full episode list for The Last of Us season one](screenshots/codex/episodes.jpeg) |

When TMDB has provider data for Indonesia, the app shows provider logos under Where to Watch in Movie info or Series info.

| Where to Watch for a movie | Where to Watch for a TV show |
| :---: | :---: |
| ![Dune Part Two movie info with Indonesian watch providers](screenshots/codex/movie-watch.jpeg) | ![The Last of Us series info with Indonesian watch providers](screenshots/codex/tv-watch.jpeg) |

## Cast and credits

Search Full Cast by actor or character. Touch and hold a cast member to see their age at the film’s release or when their first credited episode aired, when that information is available.

| Full Cast | Character search | Cast age |
| :---: | :---: | :---: |
| ![Full Cast list for Dune Part Two](screenshots/codex/full-cast.jpeg) | ![Full Cast filtered to Zendaya by searching for Chani](screenshots/codex/full-cast-search.jpeg) | ![Message showing Zendaya’s age when Dune Part Two was released](screenshots/codex/cast-age.jpeg) |

Person profiles include biographies, personal details, and a Known for section. In All credits, search by title or character and filter by content type and genre.

| Person profile | Credits search | Credits filters |
| :---: | :---: | :---: |
| ![Zendaya’s profile, photo, and biography](screenshots/codex/person.jpeg) | ![Zendaya’s credits filtered by the character name Chani](screenshots/codex/person-credits.jpeg) | ![Credits filter panel with Movies and Adventure selected](screenshots/codex/person-credits-filters.jpeg) |

## Photos

Tap a movie or TV show’s cover image to browse backdrops. Tap the photo on a person’s profile to browse their pictures. Open any image in the full-screen viewer to zoom in.

| Movie backdrops | Full-screen viewer | Person gallery |
| :---: | :---: | :---: |
| ![Gallery grid of Dune Part Two backdrops](screenshots/codex/movie-photos.jpeg) | ![Dune Part Two backdrop open in the full-screen photo viewer](screenshots/codex/photo-viewer.jpeg) | ![Gallery grid of Zendaya’s profile photos](screenshots/codex/person-photos.jpeg) |

## Built with

- [Kotlin](https://kotlinlang.org/) and [Jetpack Compose](https://developer.android.com/jetpack/compose) for the Android app and UI
- [Retrofit](https://square.github.io/retrofit/) for API requests, [Koin](https://insert-koin.io/) for dependency injection, and [Room](https://developer.android.com/training/data-storage/room) for local storage
- [Coil](https://coil-kt.github.io/coil/compose/) for artwork, [Paging 3](https://developer.android.com/topic/libraries/architecture/paging/v3-overview) for paged lists, and [Lottie](https://lottiefiles.com/plugins/android) for animations
- [Firebase Crashlytics](https://firebase.google.com/docs/crashlytics) and [Firebase Analytics](https://firebase.google.com/docs/analytics)

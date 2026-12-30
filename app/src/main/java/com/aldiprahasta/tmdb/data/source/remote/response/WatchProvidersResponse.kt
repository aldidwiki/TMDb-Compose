package com.aldiprahasta.tmdb.data.source.remote.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WatchProvidersResponse(
        val results: Map<String, RegionalWatchProvidersResponse>? = null
)

@Serializable
data class RegionalWatchProvidersResponse(
        val flatrate: List<WatchProviderResponse>? = null,
        val free: List<WatchProviderResponse>? = null,
        val ads: List<WatchProviderResponse>? = null,
        val rent: List<WatchProviderResponse>? = null,
        val buy: List<WatchProviderResponse>? = null
)

@Serializable
data class WatchProviderResponse(
        @SerialName("provider_id")
        val id: Int? = null,
        @SerialName("provider_name")
        val name: String? = null,
        @SerialName("logo_path")
        val logoPath: String? = null
)

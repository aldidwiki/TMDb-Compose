package com.aldiprahasta.tmdb.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import coil3.compose.SubcomposeAsyncImageContent
import coil3.request.ImageRequest
import coil3.size.Size
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.WatchProviderDomainModel

@Composable
internal fun WhereToWatch(providers: List<WatchProviderDomainModel>, onLogoError: (Int) -> Unit) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
                text = stringResource(R.string.detail_where_to_watch),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        FlowRow(
                horizontalArrangement = Arrangement.spacedBy(20.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
                itemVerticalAlignment = Alignment.CenterVertically
        ) {
            providers.forEach { provider ->
                key(provider.id) { ProviderLogo(provider, onLogoError = { onLogoError(provider.id) }) }
            }
        }
    }
}

@Composable
private fun ProviderLogo(provider: WatchProviderDomainModel, onLogoError: () -> Unit) {
    val logoHeight = 26.dp
    SubcomposeAsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                    .data("https://image.tmdb.org/t/p/w154/${provider.logoPath.trimStart('/')}")
                    .size(Size.ORIGINAL)
                    .build(),
            contentDescription = provider.name,
            contentScale = ContentScale.Fit,
            onError = { onLogoError() },
            loading = {},
            error = {},
            success = { state ->
                val image = state.result.image
                val aspectRatio = image.width.toFloat() / image.height
                SubcomposeAsyncImageContent(Modifier.height(logoHeight).width(logoHeight * aspectRatio))
            }
    )
}

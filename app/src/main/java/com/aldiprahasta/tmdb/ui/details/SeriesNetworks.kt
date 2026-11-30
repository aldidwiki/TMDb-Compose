package com.aldiprahasta.tmdb.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.Placeable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.dp
import coil3.compose.SubcomposeAsyncImage
import coil3.compose.SubcomposeAsyncImageContent
import coil3.request.ImageRequest
import coil3.size.Size
import com.aldiprahasta.tmdb.R
import com.aldiprahasta.tmdb.domain.model.TvNetworkDomainModel

@Composable
internal fun SeriesNetworks(networks: List<TvNetworkDomainModel>) {
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
                text = stringResource(R.string.detail_networks),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        NetworkLogoRows(networks)
    }
}

@Composable
private fun NetworkLogoRows(networks: List<TvNetworkDomainModel>) {
    Layout(
            contents = listOf(
                    { networks.forEach { NetworkLogo(it) } },
                    {
                        repeat((networks.size - 1).coerceAtLeast(0)) {
                            VerticalDivider(
                                    modifier = Modifier.height(14.dp),
                                    thickness = 1.dp,
                                    color = MaterialTheme.colorScheme.outline
                            )
                        }
                    }
            )
    ) { (logos, dividers), constraints ->
        val childConstraints = constraints.copy(minWidth = 0, minHeight = 0)
        val spacing = 10.dp.roundToPx()
        val rowSpacing = 6.dp.roundToPx()
        val dividerWidth = 1.dp.roundToPx()
        val gap = 2 * spacing + dividerWidth
        val rows = mutableListOf(mutableListOf<Placeable>())
        var rowWidth = 0
        var maxRowWidth = 0

        logos.forEach { logo ->
            val placeable = logo.measure(childConstraints)
            if (rows.last().isNotEmpty() && rowWidth + gap + placeable.width > constraints.maxWidth) {
                rows.add(mutableListOf())
                rowWidth = 0
            }
            val row = rows.last()
            rowWidth += if (row.isEmpty()) placeable.width else gap + placeable.width
            row.add(placeable)
            maxRowWidth = maxOf(maxRowWidth, rowWidth)
        }

        val rowHeights = rows.map { row -> row.maxOfOrNull { it.height } ?: 0 }
        val dividerCount = (logos.size - rows.size).coerceAtLeast(0)
        val measuredDividers = dividers.take(dividerCount).map { it.measure(childConstraints) }
        layout(
                constraints.constrainWidth(maxRowWidth),
                constraints.constrainHeight(rowHeights.sum() + (rows.size - 1) * rowSpacing)
        ) {
            var dividerIndex = 0
            var y = 0
            rows.forEachIndexed { rowIndex, row ->
                val rowHeight = rowHeights[rowIndex]
                var x = 0
                row.forEachIndexed { index, logo ->
                    if (index > 0) {
                        val divider = measuredDividers[dividerIndex++]
                        divider.placeRelative(x + spacing, y + (rowHeight - divider.height) / 2)
                        x += gap
                    }
                    logo.placeRelative(x, y + (rowHeight - logo.height) / 2)
                    x += logo.width
                }
                y += rowHeight + rowSpacing
            }
        }
    }
}

@Composable
private fun NetworkLogo(network: TvNetworkDomainModel) {
    val logoPath = network.logoPath
    if (logoPath == null || LocalInspectionMode.current) {
        NetworkName(network.name)
        return
    }

    val logoHeight = 16.dp
    SubcomposeAsyncImage(
            model = ImageRequest.Builder(LocalContext.current)
                    .data("https://image.tmdb.org/t/p/w154/${logoPath.trimStart('/')}")
                    .size(Size.ORIGINAL)
                    .build(),
            contentDescription = network.name,
            contentScale = ContentScale.Fit,
            loading = { NetworkName(network.name) },
            error = { NetworkName(network.name) },
            success = { state ->
                val image = state.result.image
                val aspectRatio = image.width.toFloat() / image.height
                SubcomposeAsyncImageContent(Modifier.height(logoHeight).width(logoHeight * aspectRatio))
            }
    )
}

@Composable
private fun NetworkName(name: String) {
    Text(text = name, style = MaterialTheme.typography.labelLarge)
}

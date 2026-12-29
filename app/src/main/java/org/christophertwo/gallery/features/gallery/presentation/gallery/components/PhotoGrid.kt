package org.christophertwo.gallery.features.gallery.presentation.gallery.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import org.christophertwo.gallery.R
import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto

@Composable
fun PhotoGrid(
    photos: List<DevicePhoto>,
    modifier: Modifier = Modifier,
) {
    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 8.dp, top = 8.dp, end = 8.dp, bottom = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalItemSpacing = 8.dp,
    ) {
        items(
            items = photos,
            key = { photo -> photo.id },
        ) { photo ->
            PictureComponent(
                imageUri = photo.uri,
                contentDescription = photo.displayName
                    ?: stringResource(R.string.photo_content_description, photo.id),
                aspectRatio = photo.aspectRatio.coerceIn(0.65f, 1.5f),
                modifier = Modifier.clip(RoundedCornerShape(12.dp)),
            )
        }
    }
}

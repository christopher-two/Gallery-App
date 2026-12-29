package org.christophertwo.gallery.features.gallery.presentation.gallery.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import org.christophertwo.gallery.R
import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.GalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OpenSettingsGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.RefreshGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.RequestPermissionsGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.state.GalleryState

@Composable
fun GalleryContent(
    state: GalleryState,
    onIntent: (GalleryIntent) -> Unit,
) {
    Scaffold { padding ->
        when (state.mediaAccess) {
            MediaAccess.Denied -> PhotoAccessDeniedContent(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                isPermanentlyDenied = state.isPermanentlyDenied,
                onRequestPermission = { onIntent(RequestPermissionsGalleryIntent) },
                onOpenSettings = { onIntent(OpenSettingsGalleryIntent) },
            )

            MediaAccess.Full, MediaAccess.Partial -> Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
            ) {
                GalleryHeader(photoCount = state.photos.size)

                if (state.mediaAccess == MediaAccess.Partial) {
                    PartialAccessBanner(
                        onManageAccess = { onIntent(RequestPermissionsGalleryIntent) }
                    )
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    when {
                        state.isLoading && state.photos.isEmpty() -> LoadingGrid()

                        state.errorMessage != null && state.photos.isEmpty() -> GalleryMessage(
                            title = stringResource(R.string.gallery_error_title),
                            message = stringResource(R.string.gallery_error_message),
                            actionLabel = stringResource(R.string.gallery_retry),
                            onAction = { onIntent(RefreshGalleryIntent) },
                        )

                        state.photos.isEmpty() -> GalleryMessage(
                            title = stringResource(R.string.gallery_empty_title),
                            message = stringResource(R.string.gallery_empty_message),
                        )

                        else -> PhotoGrid(photos = state.photos)
                    }
                }
            }
        }
    }
}

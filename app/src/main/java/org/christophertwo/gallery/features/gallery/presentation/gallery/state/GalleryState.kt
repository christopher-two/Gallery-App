package org.christophertwo.gallery.features.gallery.presentation.gallery.state

import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto
import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess

data class GalleryState(
    val photos: List<DevicePhoto> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val mediaAccess: MediaAccess = MediaAccess.Denied,
    val isPermanentlyDenied: Boolean = false,
)

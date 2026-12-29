package org.christophertwo.gallery.features.gallery.presentation.gallery.effect

data class LaunchPermissionRequestEffect(
    val permissions: List<String>,
) : GalleryEffect

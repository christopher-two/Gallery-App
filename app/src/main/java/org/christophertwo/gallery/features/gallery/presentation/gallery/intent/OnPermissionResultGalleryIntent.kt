package org.christophertwo.gallery.features.gallery.presentation.gallery.intent

data class OnPermissionResultGalleryIntent(
    val shouldShowRationale: Boolean,
) : GalleryIntent

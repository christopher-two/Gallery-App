package org.christophertwo.gallery.features.gallery.presentation.gallery

import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess
import org.christophertwo.gallery.features.gallery.domain.repository.MediaPermissionRepository

class FakeMediaPermissionRepository(
    private val mediaAccess: MediaAccess
) : MediaPermissionRepository {
    override fun getMediaAccess(): MediaAccess = mediaAccess

    override fun getRequiredPermissions(): List<String> =
        listOf("android.permission.READ_MEDIA_IMAGES")
}

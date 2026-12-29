package org.christophertwo.gallery.features.gallery.domain.repository

import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess

interface MediaPermissionRepository {
    fun getMediaAccess(): MediaAccess
    fun getRequiredPermissions(): List<String>
}

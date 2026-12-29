package org.christophertwo.gallery.features.gallery.domain.usecase

import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess
import org.christophertwo.gallery.features.gallery.domain.repository.MediaPermissionRepository

class GetMediaAccessUseCase(
    private val repository: MediaPermissionRepository
) {
    operator fun invoke(): MediaAccess = repository.getMediaAccess()
}

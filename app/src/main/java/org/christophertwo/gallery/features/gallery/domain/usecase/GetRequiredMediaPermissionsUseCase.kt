package org.christophertwo.gallery.features.gallery.domain.usecase

import org.christophertwo.gallery.features.gallery.domain.repository.MediaPermissionRepository

class GetRequiredMediaPermissionsUseCase(
    private val repository: MediaPermissionRepository
) {
    operator fun invoke(): List<String> = repository.getRequiredPermissions()
}

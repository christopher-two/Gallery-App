package org.christophertwo.gallery.features.gallery.domain.usecase

import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto
import org.christophertwo.gallery.features.gallery.domain.repository.DevicePhotosRepository

class GetDevicePhotosUseCase(
    private val repository: DevicePhotosRepository
) {
    suspend operator fun invoke(): List<DevicePhoto> = repository.getDevicePhotos()
}

package org.christophertwo.gallery.features.gallery.presentation.gallery

import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto
import org.christophertwo.gallery.features.gallery.domain.repository.DevicePhotosRepository

class FakeDevicePhotosRepository(
    private val result: Result<List<DevicePhoto>>
) : DevicePhotosRepository {
    override suspend fun getDevicePhotos(): List<DevicePhoto> = result.getOrThrow()
}

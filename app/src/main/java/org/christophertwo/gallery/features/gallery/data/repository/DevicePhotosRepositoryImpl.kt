package org.christophertwo.gallery.features.gallery.data.repository

import org.christophertwo.gallery.features.gallery.data.local.MediaStoreDataSource
import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto
import org.christophertwo.gallery.features.gallery.domain.repository.DevicePhotosRepository

class DevicePhotosRepositoryImpl(
    private val dataSource: MediaStoreDataSource
) : DevicePhotosRepository {
    override suspend fun getDevicePhotos(): List<DevicePhoto> = dataSource.getPhotos()
}

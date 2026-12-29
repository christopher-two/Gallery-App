package org.christophertwo.gallery.features.gallery.domain.repository

import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto

interface DevicePhotosRepository {
    suspend fun getDevicePhotos(): List<DevicePhoto>
}

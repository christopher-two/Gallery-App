package org.christophertwo.gallery.features.gallery.domain.model

data class DevicePhoto(
    val id: Long,
    val uri: String,
    val displayName: String?,
    val mimeType: String?,
    val width: Int,
    val height: Int,
    val sizeBytes: Long,
    val dateTaken: Long?,
    val dateAdded: Long,
    val bucketId: String?,
    val albumName: String?,
) {
    val aspectRatio: Float
        get() = if (width > 0 && height > 0) width.toFloat() / height.toFloat() else 1f
}

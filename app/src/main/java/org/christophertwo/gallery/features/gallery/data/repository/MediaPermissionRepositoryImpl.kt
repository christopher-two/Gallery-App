package org.christophertwo.gallery.features.gallery.data.repository

import android.Manifest
import android.content.Context
import android.os.Build
import org.christophertwo.gallery.core.utils.MediaPermissions
import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess
import org.christophertwo.gallery.features.gallery.domain.repository.MediaPermissionRepository

class MediaPermissionRepositoryImpl(
    private val context: Context
) : MediaPermissionRepository {
    override fun getMediaAccess(): MediaAccess = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            MediaPermissions.isPermissionGranted(context, Manifest.permission.READ_MEDIA_IMAGES) ->
            MediaAccess.Full

        Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE &&
            MediaPermissions.isPermissionGranted(
                context,
                Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED,
            ) -> MediaAccess.Partial

        Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU &&
            MediaPermissions.isPermissionGranted(
                context,
                Manifest.permission.READ_EXTERNAL_STORAGE,
            ) -> MediaAccess.Full

        else -> MediaAccess.Denied
    }

    override fun getRequiredPermissions(): List<String> = MediaPermissions.requiredPermissions()
}

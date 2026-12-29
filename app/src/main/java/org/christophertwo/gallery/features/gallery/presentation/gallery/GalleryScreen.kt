package org.christophertwo.gallery.features.gallery.presentation.gallery

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christophertwo.gallery.core.utils.MediaPermissions
import org.christophertwo.gallery.features.gallery.presentation.gallery.components.GalleryContent
import org.christophertwo.gallery.features.gallery.presentation.gallery.effect.LaunchPermissionRequestEffect
import org.christophertwo.gallery.features.gallery.presentation.gallery.effect.OpenAppSettingsEffect
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OnPermissionResultGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OnResumeGalleryIntent

@Composable
fun GalleryScreen(
    viewModel: GalleryViewModel,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions()
    ) {
        viewModel.onIntent(
            OnPermissionResultGalleryIntent(
                shouldShowRationale = MediaPermissions.shouldShowRationale(context),
            )
        )
    }

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is LaunchPermissionRequestEffect -> permissionLauncher.launch(
                    effect.permissions.toTypedArray()
                )

                is OpenAppSettingsEffect -> MediaPermissions.openAppSettings(context)
            }
        }
    }

    DisposableEffect(lifecycleOwner, viewModel) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.onIntent(
                    OnResumeGalleryIntent(
                        shouldShowRationale = MediaPermissions.shouldShowRationale(context),
                    )
                )
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    GalleryContent(
        state = state,
        onIntent = viewModel::onIntent,
    )
}

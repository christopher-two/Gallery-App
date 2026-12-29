package org.christophertwo.gallery.features.gallery.presentation.gallery

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess
import org.christophertwo.gallery.features.gallery.domain.usecase.GetDevicePhotosUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetMediaAccessUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetRequiredMediaPermissionsUseCase
import org.christophertwo.gallery.features.gallery.presentation.gallery.effect.GalleryEffect
import org.christophertwo.gallery.features.gallery.presentation.gallery.effect.LaunchPermissionRequestEffect
import org.christophertwo.gallery.features.gallery.presentation.gallery.effect.OpenAppSettingsEffect
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.GalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OnPermissionResultGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OnResumeGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OpenSettingsGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.RefreshGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.RequestPermissionsGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.state.GalleryState

class GalleryViewModel(
    private val getDevicePhotosUseCase: GetDevicePhotosUseCase,
    private val getMediaAccessUseCase: GetMediaAccessUseCase,
    private val getRequiredMediaPermissionsUseCase: GetRequiredMediaPermissionsUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(
        GalleryState(mediaAccess = getMediaAccessUseCase())
    )
    val state: StateFlow<GalleryState> = _state.asStateFlow()

    private val _effects = Channel<GalleryEffect>(Channel.BUFFERED)
    val effects: Flow<GalleryEffect> = _effects.receiveAsFlow()

    private var hasRequestedPermission = false
    private var refreshJob: Job? = null

    fun onIntent(intent: GalleryIntent) {
        when (intent) {
            is RefreshGalleryIntent -> refresh()

            is OnResumeGalleryIntent -> handleResume(intent.shouldShowRationale)

            is RequestPermissionsGalleryIntent -> _effects.trySend(
                LaunchPermissionRequestEffect(getRequiredMediaPermissionsUseCase())
            )

            is OnPermissionResultGalleryIntent -> handlePermissionResult(
                intent.shouldShowRationale
            )

            is OpenSettingsGalleryIntent -> _effects.trySend(OpenAppSettingsEffect)
        }
    }

    private fun handleResume(shouldShowRationale: Boolean) {
        updateMediaAccess(shouldShowRationale)
        if (_state.value.mediaAccess != MediaAccess.Denied) {
            refresh()
        }
    }

    private fun handlePermissionResult(shouldShowRationale: Boolean) {
        hasRequestedPermission = true
        updateMediaAccess(shouldShowRationale)
        if (_state.value.mediaAccess != MediaAccess.Denied) {
            refresh()
        }
    }

    private fun updateMediaAccess(shouldShowRationale: Boolean) {
        val mediaAccess = getMediaAccessUseCase()
        val isPermanentlyDenied = hasRequestedPermission &&
            mediaAccess == MediaAccess.Denied &&
            !shouldShowRationale

        _state.update {
            it.copy(
                mediaAccess = mediaAccess,
                isPermanentlyDenied = isPermanentlyDenied,
            )
        }
    }

    private fun refresh() {
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            val showLoading = _state.value.photos.isEmpty()
            _state.update { it.copy(isLoading = showLoading, errorMessage = null) }

            try {
                val photos = getDevicePhotosUseCase()
                _state.update {
                    it.copy(
                        photos = photos,
                        isLoading = false,
                        errorMessage = null,
                    )
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("GalleryViewModel", "No se pudieron cargar las fotos del dispositivo", e)
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Error loading device photos",
                    )
                }
            }
        }
    }
}

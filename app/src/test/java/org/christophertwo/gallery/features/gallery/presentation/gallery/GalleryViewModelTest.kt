package org.christophertwo.gallery.features.gallery.presentation.gallery

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.christophertwo.gallery.features.gallery.domain.model.DevicePhoto
import org.christophertwo.gallery.features.gallery.domain.model.MediaAccess
import org.christophertwo.gallery.features.gallery.domain.usecase.GetDevicePhotosUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetMediaAccessUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetRequiredMediaPermissionsUseCase
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OnPermissionResultGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.OnResumeGalleryIntent
import org.christophertwo.gallery.features.gallery.presentation.gallery.intent.RefreshGalleryIntent
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class GalleryViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun refreshLoadsDevicePhotos() = runTest(dispatcher) {
        val photos = listOf(samplePhoto(id = 1), samplePhoto(id = 2))
        val viewModel = createViewModel(
            photosResult = Result.success(photos),
            mediaAccess = MediaAccess.Full,
        )

        viewModel.onIntent(RefreshGalleryIntent)
        advanceUntilIdle()

        assertEquals(photos, viewModel.state.value.photos)
        assertFalse(viewModel.state.value.isLoading)
        assertNull(viewModel.state.value.errorMessage)
    }

    @Test
    fun refreshHandlesRepositoryError() = runTest(dispatcher) {
        val viewModel = createViewModel(
            photosResult = Result.failure(IllegalStateException("Permission denied")),
            mediaAccess = MediaAccess.Full,
        )

        viewModel.onIntent(RefreshGalleryIntent)
        advanceUntilIdle()

        assertTrue(viewModel.state.value.photos.isEmpty())
        assertFalse(viewModel.state.value.isLoading)
        assertNotNull(viewModel.state.value.errorMessage)
    }

    @Test
    fun resumeWithAccessLoadsPhotos() = runTest(dispatcher) {
        val photos = listOf(samplePhoto(id = 5))
        val viewModel = createViewModel(
            photosResult = Result.success(photos),
            mediaAccess = MediaAccess.Full,
        )

        viewModel.onIntent(OnResumeGalleryIntent(shouldShowRationale = false))
        advanceUntilIdle()

        assertEquals(photos, viewModel.state.value.photos)
        assertEquals(MediaAccess.Full, viewModel.state.value.mediaAccess)
    }

    @Test
    fun deniedPermissionWithoutRationaleMarksPermanentlyDenied() = runTest(dispatcher) {
        val viewModel = createViewModel(
            photosResult = Result.success(emptyList()),
            mediaAccess = MediaAccess.Denied,
        )

        viewModel.onIntent(OnPermissionResultGalleryIntent(shouldShowRationale = false))
        advanceUntilIdle()

        assertEquals(MediaAccess.Denied, viewModel.state.value.mediaAccess)
        assertTrue(viewModel.state.value.isPermanentlyDenied)
        assertTrue(viewModel.state.value.photos.isEmpty())
    }

    @Test
    fun devicePhotoUsesFallbackAspectRatioWhenDimensionsAreMissing() {
        val photo = samplePhoto(id = 1).copy(width = 0, height = 0)

        assertEquals(1f, photo.aspectRatio)
    }

    private fun createViewModel(
        photosResult: Result<List<DevicePhoto>>,
        mediaAccess: MediaAccess,
    ): GalleryViewModel {
        val permissionRepository = FakeMediaPermissionRepository(mediaAccess)
        return GalleryViewModel(
            getDevicePhotosUseCase = GetDevicePhotosUseCase(
                FakeDevicePhotosRepository(photosResult)
            ),
            getMediaAccessUseCase = GetMediaAccessUseCase(permissionRepository),
            getRequiredMediaPermissionsUseCase = GetRequiredMediaPermissionsUseCase(
                permissionRepository
            ),
        )
    }

    private fun samplePhoto(id: Long) = DevicePhoto(
        id = id,
        uri = "content://media/external/images/media/$id",
        displayName = "photo_$id.jpg",
        mimeType = "image/jpeg",
        width = 4000,
        height = 3000,
        sizeBytes = 2_000_000L,
        dateTaken = 1_700_000_000_000L,
        dateAdded = 1_700_000_000L,
        bucketId = "camera",
        albumName = "Camera",
    )
}

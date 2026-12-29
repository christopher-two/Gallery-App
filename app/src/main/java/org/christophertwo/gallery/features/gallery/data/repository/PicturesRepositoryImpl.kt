package org.christophertwo.gallery.features.gallery.data.repository

import android.util.Log
import org.christophertwo.gallery.features.gallery.data.remote.PicturesNetwork
import org.christophertwo.gallery.features.gallery.domain.model.unsplash.UnsplashPhoto
import org.christophertwo.gallery.features.gallery.domain.repository.PicturesRepository

class PicturesRepositoryImpl(
    private val network: PicturesNetwork
) : PicturesRepository {
    override suspend fun getPictures(): List<UnsplashPhoto> {
        return try {
            network.getPictures()
        } catch (e: Exception) {
            Log.e("PicturesRepository", "getPictures: ${e.message}")
            emptyList()
        }
    }

    override suspend fun getPicture(id: String): UnsplashPhoto {
        TODO("Not yet implemented")
    }

    override suspend fun searchPictures(query: String): List<UnsplashPhoto> {
        TODO("Not yet implemented")
    }
}

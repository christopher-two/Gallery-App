package org.christophertwo.gallery.features.gallery.domain.repository

import org.christophertwo.gallery.features.gallery.domain.model.unsplash.UnsplashPhoto

interface PicturesRepository {
    suspend fun getPictures(): List<UnsplashPhoto>
    suspend fun getPicture(id: String): UnsplashPhoto
    suspend fun searchPictures(query: String): List<UnsplashPhoto>
}

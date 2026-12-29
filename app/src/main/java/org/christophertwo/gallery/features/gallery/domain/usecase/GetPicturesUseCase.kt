package org.christophertwo.gallery.features.gallery.domain.usecase

import org.christophertwo.gallery.features.gallery.domain.model.unsplash.UnsplashPhoto
import org.christophertwo.gallery.features.gallery.domain.repository.PicturesRepository

class GetPicturesUseCase(
    private val repository: PicturesRepository
) {
    suspend operator fun invoke(): List<UnsplashPhoto> = repository.getPictures()
}

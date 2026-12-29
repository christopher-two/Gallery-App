package org.christophertwo.gallery.features.gallery.domain.model.unsplash

import kotlinx.serialization.Serializable

@Serializable
data class ProfileImage(
    val small: String,
    val medium: String,
    val large: String
)

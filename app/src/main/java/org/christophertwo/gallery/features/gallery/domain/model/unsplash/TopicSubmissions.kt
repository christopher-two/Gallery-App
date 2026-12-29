package org.christophertwo.gallery.features.gallery.domain.model.unsplash

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TopicSubmissions(
    @SerialName("people")
    val people: People? = null
)

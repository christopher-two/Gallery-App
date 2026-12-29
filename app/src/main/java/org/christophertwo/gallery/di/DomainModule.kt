package org.christophertwo.gallery.di

import org.christophertwo.gallery.features.gallery.domain.usecase.GetDevicePhotosUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetMediaAccessUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetPicturesUseCase
import org.christophertwo.gallery.features.gallery.domain.usecase.GetRequiredMediaPermissionsUseCase
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

object DomainModule {
    val module: Module
        get() = module {
            factoryOf(::GetPicturesUseCase)
            factoryOf(::GetDevicePhotosUseCase)
            factoryOf(::GetMediaAccessUseCase)
            factoryOf(::GetRequiredMediaPermissionsUseCase)
        }
}

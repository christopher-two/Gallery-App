package org.christophertwo.gallery.di

import org.christophertwo.gallery.features.gallery.presentation.gallery.GalleryViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

object ViewModelModule {
    val module: Module
        get() = module {
            viewModelOf(::GalleryViewModel)
        }
}

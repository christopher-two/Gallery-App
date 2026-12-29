package org.christophertwo.gallery.di

import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.christophertwo.gallery.features.gallery.data.local.MediaStoreDataSource
import org.christophertwo.gallery.features.gallery.data.remote.PicturesNetwork
import org.christophertwo.gallery.features.gallery.data.repository.DevicePhotosRepositoryImpl
import org.christophertwo.gallery.features.gallery.data.repository.MediaPermissionRepositoryImpl
import org.christophertwo.gallery.features.gallery.data.repository.PicturesRepositoryImpl
import org.christophertwo.gallery.features.gallery.domain.repository.DevicePhotosRepository
import org.christophertwo.gallery.features.gallery.domain.repository.MediaPermissionRepository
import org.christophertwo.gallery.features.gallery.domain.repository.PicturesRepository
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

object DataModule {
    val module: Module
        get() = module {
            single<HttpClient> {
                HttpClient {
                    expectSuccess = true
                    install(ContentNegotiation) {
                        json(
                            Json {
                                prettyPrint = true
                                isLenient = true
                                ignoreUnknownKeys = true
                                encodeDefaults = true
                                coerceInputValues = true
                            }
                        )
                    }
                }
            }
            singleOf(::PicturesNetwork)
            singleOf(::PicturesRepositoryImpl).bind(PicturesRepository::class)

            single { MediaStoreDataSource(androidContext()) }
            singleOf(::DevicePhotosRepositoryImpl).bind(DevicePhotosRepository::class)

            single { MediaPermissionRepositoryImpl(androidContext()) }
                .bind(MediaPermissionRepository::class)
        }
}

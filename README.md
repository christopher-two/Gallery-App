# Gallery

<p align="center">
  <img src="app/src/main/ic_app_logo-playstore.png" alt="Logo de Gallery" width="140" />
</p>

<p align="center">
  <strong>Galería de fotos local para Android, rápida, privada y con Material 3 dinámico.</strong>
</p>

<p align="center">
  <img alt="Estado" src="https://img.shields.io/badge/estado-finalizado-brightgreen?style=flat-square" />
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?style=flat-square&logo=kotlin&logoColor=white" />
  <img alt="Android" src="https://img.shields.io/badge/Android-API%2037-3DDC84?style=flat-square&logo=android&logoColor=white" />
  <img alt="Compose BOM" src="https://img.shields.io/badge/Compose%20BOM-2026.12.00-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white" />
  <img alt="Arquitectura" src="https://img.shields.io/badge/arquitectura-Clean%20%2B%20MVI-blueviolet?style=flat-square" />
</p>

<p align="center">
  <a href="https://github.com/christopher-two/Gallery-App/releases/latest">
    <img alt="Descargar APK" src="https://img.shields.io/badge/Descargar-APK%20v1.0.0-2ea44f?style=for-the-badge&logo=android&logoColor=white" />
  </a>
</p>

> [!IMPORTANT]
> **Proyecto finalizado.** Gallery concluyó su desarrollo en la versión **1.0.0** en diciembre de 2026. No se añadirán nuevas funcionalidades ni mantenimiento continuo. El repositorio se conserva como proyecto terminado y de referencia.

---

## Captura actual

<p align="center">
  <img src="docs/screenshots/gallery.png" alt="Captura actual de Gallery mostrando la galería local con 8 fotos de prueba" width="320" />
</p>

<p align="center">
  <em>Captura actual de la app (versión 1.0.0) ejecutándose en un emulador Android 17 (API 37). Las imágenes mostradas son fotografías de prueba generadas para la captura; no son fotos personales.</em>
</p>

---

## Descripción

**Gallery** es una aplicación Android nativa que muestra las fotografías almacenadas en el dispositivo usando `MediaStore`. Está diseñada para funcionar completamente en local: las fotos se leen directamente del dispositivo y nunca se envían a servidores externos.

La interfaz sigue Material 3 con tema dinámico generado mediante MaterialKolor, una cuadrícula escalonada adaptable y soporte completo para los permisos modernos de almacenamiento de Android 13, 14, 15, 16 y 17.

## Características

- Galería local de imágenes obtenidas mediante `MediaStore`.
- Soporte de permisos por versión de Android:
  - Android 12L y anteriores: `READ_EXTERNAL_STORAGE`.
  - Android 13+: `READ_MEDIA_IMAGES`.
  - Android 14+: acceso completo o parcial con `READ_MEDIA_VISUAL_USER_SELECTED`.
- Acceso parcial: aviso visible y botón **Administrar** para cambiar las fotos seleccionadas.
- Estados de carga con placeholders animados, estado vacío y error con reintento.
- Actualización automática de la galería al volver a la app o cambiar los permisos.
- Contador de fotos y cuadrícula escalonada de dos columnas con relaciones de aspecto reales.
- Tema Material 3 dinámico con paleta monocromática generada a partir de un color semilla.
- Carga de imágenes locales con Coil 3 y soporte de URIs `content://`.
- Arquitectura Clean + MVI, inyección de dependencias con Koin y tests unitarios.

## Stack tecnológico

| Área | Tecnología |
| --- | --- |
| Lenguaje | Kotlin 2.5.0 |
| Build | Gradle 9.9.4 · Android Gradle Plugin 9.5.3 |
| SDK | `compileSdk` 37.1 · `targetSdk` 37 · `minSdk` 30 (Android 11+) |
| UI | Jetpack Compose (BOM 2026.12.00) · Material 3 |
| Navegación | Navigation Compose 2.10.2 |
| Tema dinámico | MaterialKolor 6.1.0 |
| Imágenes | Coil 3.7.0 |
| DI | Koin 4.2.2 |
| Red | Ktor 3.6.3 · kotlinx.serialization 1.13.0 |
| Concurrencia | Kotlinx Coroutines 1.11.0 |
| Tests | JUnit 4.13.2 · kotlinx-coroutines-test 1.11.0 |
| Java | 17 |

## Arquitectura

El proyecto sigue **Clean Architecture** dividida por features y **MVI** en la capa de presentación.

### Reglas aplicadas

- Cada feature se organiza en `data`, `domain` y `presentation`.
- Las interfaces de repositorio viven en `domain` y sus implementaciones en `data`.
- Los ViewModels dependen exclusivamente de casos de uso, nunca de repositorios.
- MVI real: `state`, `intent` y `effect` como elementos separados.
- Flujo unidireccional: `UI → Intent → ViewModel → State/Effect → UI`.
- Un archivo por clase, interfaz, objeto, estado, intención, efecto, modelo y componente UI.
- Componentes de UI agrupados en la carpeta `components`.

### Estructura del proyecto

```text
app/src/main/java/org/christophertwo/gallery/
├── Application.kt
├── MainActivity.kt
├── core/
│   ├── navigation/
│   │   ├── Navigation.kt
│   │   └── RoutesApp.kt
│   ├── ui/theme/
│   │   └── Theme.kt
│   └── utils/
│       └── MediaPermissions.kt
├── di/
│   ├── DataModule.kt
│   ├── DomainModule.kt
│   └── ViewModelModule.kt
└── features/gallery/
    ├── data/
    │   ├── local/MediaStoreDataSource.kt
    │   ├── remote/PicturesNetwork.kt
    │   └── repository/
    │       ├── DevicePhotosRepositoryImpl.kt
    │       ├── MediaPermissionRepositoryImpl.kt
    │       └── PicturesRepositoryImpl.kt
    ├── domain/
    │   ├── model/
    │   │   ├── DevicePhoto.kt
    │   │   ├── MediaAccess.kt
    │   │   └── unsplash/ (un archivo por modelo)
    │   ├── repository/
    │   │   ├── DevicePhotosRepository.kt
    │   │   ├── MediaPermissionRepository.kt
    │   │   └── PicturesRepository.kt
    │   └── usecase/
    │       ├── GetDevicePhotosUseCase.kt
    │       ├── GetMediaAccessUseCase.kt
    │       ├── GetPicturesUseCase.kt
    │       └── GetRequiredMediaPermissionsUseCase.kt
    └── presentation/gallery/
        ├── GalleryScreen.kt
        ├── GalleryViewModel.kt
        ├── state/GalleryState.kt
        ├── intent/
        ├── effect/
        └── components/ (un componente por archivo)
```

### Flujo MVI

1. La pantalla emite `GalleryIntent` ante acciones del usuario o eventos del ciclo de vida.
2. `GalleryViewModel` procesa la intención y actualiza `GalleryState` o emite un `GalleryEffect` de una sola vez.
3. La UI observa el estado con `collectAsStateWithLifecycle` y consume los efectos mediante un `Channel`.
4. Los efectos actuales son solicitar permisos (`LaunchPermissionRequestEffect`) y abrir los ajustes de la app (`OpenAppSettingsEffect`).

## Permisos y privacidad

Gallery **no sube fotos ni datos a Internet**. Las imágenes se consultan en `MediaStore` y se muestran directamente desde sus URIs locales.

| Versión de Android | Permiso solicitado |
| --- | --- |
| Android 11 – 12L (API 30 – 32) | `READ_EXTERNAL_STORAGE` |
| Android 13 (API 33) | `READ_MEDIA_IMAGES` |
| Android 14+ (API 34+) | `READ_MEDIA_IMAGES` + `READ_MEDIA_VISUAL_USER_SELECTED` |

En Android 14 o superior el usuario puede conceder acceso completo o acceso parcial a fotos seleccionadas. Gallery detecta ambos estados y permite administrar la selección desde la propia app.

## Requisitos

- Android 11 (API 30) o superior.
- Para compilar: JDK 17 o superior, Android SDK Platform 37.1 y Android SDK Build-Tools 36.0.0+.

## Descarga e instalación

La versión final está disponible como **APK release firmado** en GitHub Releases:

**[Descargar Gallery 1.0.0](https://github.com/christopher-two/Gallery-App/releases/latest)**

Instalación manual:

1. Descarga `Gallery-1.0.0-release.apk` desde la sección de releases.
2. Habilita la instalación de aplicaciones de origen desconocido si el dispositivo lo solicita.
3. Instala el APK y concede acceso a las fotos cuando la app lo solicite.

Instalación por ADB:

```bash
adb install Gallery-1.0.0-release.apk
```

> Si tienes instalada una versión debug con la misma aplicación, desinstálala antes de instalar el APK release porque usan claves de firma distintas.

## Compilación

Clona el repositorio y compila con el wrapper incluido:

```bash
git clone https://github.com/christopher-two/Gallery-App.git
cd Gallery-App
./gradlew assembleDebug
```

Comandos útiles:

```bash
# Compilar APK de debug
./gradlew assembleDebug

# Ejecutar tests unitarios
./gradlew testDebugUnitTest

# Compilar todo (debug/release), tests, lint y APK de tests instrumentados
./gradlew build assembleDebugAndroidTest

# Generar APK release sin firmar
./gradlew assembleRelease
```

El proyecto tiene habilitados la caché de configuración, la caché de build y la ejecución en paralelo de Gradle.

## Tests

- Tests unitarios de `GalleryViewModel` con repositorios falsos:
  - Carga correcta de fotos del dispositivo.
  - Manejo de errores del repositorio.
  - Recarga al volver a la app.
  - Detección de permiso denegado permanentemente.
  - Relación de aspecto por defecto cuando faltan dimensiones.
- `./gradlew testDebugUnitTest` pasa correctamente.
- Flujo de permisos verificado en emulador Android 17:
  - Acceso completo con visualización de fotos.
  - Acceso parcial con aviso y gestión de selección.

## Estado del proyecto

**Finalizado.** Gallery completó su desarrollo con la versión **1.0.0** (diciembre de 2026). No se planean nuevas versiones, características ni mantenimiento activo.

## Autor

**Christopher Two** — [GitHub](https://github.com/christopher-two)

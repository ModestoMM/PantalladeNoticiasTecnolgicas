Pantalla de Noticias Tecnológicas

Resumen

Esta aplicación muestra una lista de noticias tecnológicas en Android usando Jetpack Compose. Está diseñada como una pequeña app de ejemplo para consumir una API REST (o un JSON simulado) y mostrar artículos con título y descripción.

Funcionalidad

- Carga y muestra una lista de noticias (artículos) desde un servicio REST o JSON simulado.
- Indicador de carga mientras se realiza la petición.
- Manejo básico de errores y presentación de mensajes.
- Arquitectura basada en ViewModel + StateFlow para la UI reactiva.

Checklist de lo que incluye este repositorio

- [x] Presentación de la UI con Jetpack Compose (`NewsView`, `ArticleRowView`).
- [x] `NewsViewModel` que expone `articles`, `loading` y `error` como `StateFlow`.
- [x] Servicio de datos que puede ser implementado con Retrofit o con un JSON local para simular la respuesta.
- [x] Ejemplo de uso de `viewModelScope.launch`, `Dispatchers.IO` y `delay` para simular latencia de red.

Arquitectura y archivos clave

- app/src/main/java/com/example/pantalladenoticiastecnolgicas/presentation/
  - `NewsView.kt` — Composables para lista de noticias y fila de artículo.
  - `NewsViewModel.kt` — Lógica para cargar artículos y exponer estados.

- app/src/main/java/com/example/pantalladenoticiastecnolgicas/data/
  - `model/Article.kt` — Modelo de datos que implementa `Parcelable` o `Serializable`.
  - `service/NewsService.kt` — Cliente que obtiene la lista de artículos (puede usar Retrofit o respuesta simulada).

Dependencias recomendadas

Para una implementación típica con Retrofit y Jetpack Compose, estas son las dependencias que normalmente se usan. Ajusta versiones según `gradle/libs.versions.toml` de tu proyecto.

- Kotlin Coroutines
- Retrofit + Converter Gson (o Moshi)
- OkHttp (para logging/interceptores opcionales)
- Jetpack Compose UI
- Lifecycle (ViewModel, runtime)
- Coil (opcional, para cargar imágenes)

Ejemplo de entradas (si usas `libs.versions.toml` en `gradle/libs.versions.toml`):

En lugar de editar `build.gradle.kts` directamente, agrega en `gradle/libs.versions.toml` unas dependencias como estas (ejemplo):

[[libraries]]
name = "kotlinx-coroutines-android"
module = "org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3"

[[libraries]]
name = "retrofit"
module = "com.squareup.retrofit2:retrofit:2.9.0"

[[libraries]]
name = "retrofit-gson"
module = "com.squareup.retrofit2:converter-gson:2.9.0"

[[libraries]]
name = "okhttp-logging"
module = "com.squareup.okhttp3:logging-interceptor:4.11.0"

[[libraries]]
name = "coil-compose"
module = "io.coil-kt:coil-compose:2.4.0"

[[libraries]]
name = "lifecycle-viewmodel-compose"
module = "androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2"

Luego en tu `app/build.gradle.kts` usa las referencias del TOML, por ejemplo:

implementation(libs.kotlinx.coroutines.android)
implementation(libs.retrofit)
implementation(libs.retrofit.gson)
implementation(libs.okhttp.logging)
implementation(libs.coil.compose)
implementation(libs.lifecycle.viewmodel.compose)

Notas sobre `@GET()` en Retrofit

Si tu endpoint ya devuelve exactamente la lista de noticias en la raíz (por ejemplo `https://api.ejemplo.com/news`), entonces en la interfaz de Retrofit define la ruta completa relativa o vacía según la configuración del `baseUrl`:

- Si `baseUrl = "https://api.ejemplo.com/"` y el endpoint es `/news`, usa `@GET("news")`.
- Si tu `baseUrl` ya es `https://api.ejemplo.com/news/` y no necesitas ruta adicional, puedes usar `@GET("")` o `@GET` con una cadena vacía (aunque lo más claro es definir `@GET("news")` y mantener `baseUrl` en el dominio base).

Problema común: `import androidx.lifecycle.viewmodel.compose.viewModel` no se encuentra

- Asegúrate de tener la dependencia `androidx.lifecycle:lifecycle-viewmodel-compose` en tu configuración.
- Si usas `libs.versions.toml`, agrega la entrada y referencia `implementation(libs.lifecycle.viewmodel.compose)`.
- Sin esa dependencia el símbolo no se resuelve.

Cómo ejecutar la app

1. Abre el proyecto con Android Studio (recomendado Arctic/Chipmunk o posterior).
2. Gradle sync (File > Sync Project with Gradle Files).
3. Ejecuta en un emulador o dispositivo físico.

Pruebas y debug

- Para simular un JSON local puedes crear un archivo en `assets/` o en `res/raw/` y leerlo desde `NewsService` cuando estés en modo debug.
- También puedes usar `MockWebServer` (de OkHttp) para pruebas de integración.

Siguientes pasos recomendados

- Si quieres, puedo:
  - Añadir un ejemplo de `NewsService` con Retrofit + Gson usando coroutines.
  - Implementar la simulación de JSON local y mostrar cómo cambiar entre modo real/simulado.
  - Corregir el import y añadir la dependencia al TOML (si quieres que lo haga, dime y lo implemento).

Contacto

Si quieres que haga cambios concretos (por ejemplo añadir Retrofit, arreglar el import faltante o implementar MockWebServer), dime cuál y lo edito directamente en el repo.

# Kotlin-Pokedex: guía de esta copia

Esta es una copia de [mrcsxsiq/Kotlin-Pokedex](https://github.com/mrcsxsiq/Kotlin-Pokedex), copyright © 2019 Marcos Paulo Farias. Se conservan la [licencia MIT](LICENSE) y el [README original](README.md), que acredita el diseño a Saepul Nahwan. El [cambio propio de esta copia](https://github.com/Flopycation/Kotlin-Pokedex/commit/df8f0ef552c706791df386b4023595992dd9612f) actualiza el plugin de Android, el wrapper de Gradle y la configuración del JDK del IDE; no añade funcionalidades de la aplicación.

## Qué hace y qué queda incompleto

Tiene un módulo `app/` con actividades y fragmentos XML, View Binding, Navigation, ViewModels, LiveData y Koin. La cuadrícula obtiene `pokemon.json` de una revisión fijada de un Gist externo, lo interpreta con Retrofit y Gson y lo guarda mediante Room. Incluye inicio, cuadrícula y fichas con descripción, estadísticas y evolución cuando hay datos. No utiliza PokéAPI ni Jetpack Compose en esta rama.

La rama de reparación incorpora búsqueda local por nombre/número y filtro por generaciones I–VIII, con contador y estado vacío. La lógica pura superó 16 casos locales; la conexión con la interfaz y la compilación Android están pendientes. Noticias utiliza contenido de muestra y movimientos es un esqueleto. En la primera carga necesita acceso al Gist. Esta rama de revisión incluye estados de carga y error y botón de reintento; los datos ya guardados se conservan cuando falla la actualización. Las pruebas de ViewModel están escritas, pero falta ejecutarlas con Gradle y comprobar la interfaz en Android.

## Cómo usarlo

- Abrir la raíz en Android Studio compatible con AGP 7.4.1, usar JDK 11 para Gradle e instalar la plataforma Android SDK 31. El wrapper fija Gradle 7.5 y el proyecto usa Kotlin 1.6.21. El dispositivo debe tener Android 6.0 (API 23) o posterior.
- Sincronizar Gradle y ejecutar `app`. Desde la raíz: `./gradlew :app:assembleDebug` y, con el dispositivo disponible, `./gradlew :app:installDebug`. En Windows usar `gradlew.bat`. El APK de depuración suele quedar en `app/build/outputs/apk/debug/app-debug.apk`.
- Hace falta red para descargar dependencias y para la primera carga. Android Studio puede configurar la ruta del SDK; también se admite `sdk.dir` en la configuración local. No se validó la compilación ni la ejecución en un emulador para esta guía.

## Riesgos de compilación — 15/12/2026

La pareja AGP 7.4.1 / Gradle 7.5 cumple el mínimo de Android Developers. Kotlin Gradle Plugin 1.6.21, sin embargo, queda fuera del intervalo de compatibilidad plena publicado por [JetBrains](https://kotlinlang.org/docs/gradle-configure-project.html#apply-the-plugin) para esta combinación. No demuestra que la aplicación falle: se requiere una compilación real antes de decidir una migración.

El workflow de esta revisión configura compilación debug, JUnit, Android Lint, ktlint, comprobación de firma y registro de tamaño del APK. No hay ejecución de Actions acreditada todavía. Para distinguir esas comprobaciones, ejecutar también `./gradlew --no-daemon :app:testDebugUnitTest :app:assembleDebug` en un entorno con JDK 11, SDK 31 y dependencias disponibles.

El módulo app alinea MockK y su agente JVM en 1.12.4 y actualiza Room 2.4.0-alpha03 a 2.4.3 estable. Las dependencias efectivamente resueltas y la compilación no se han verificado. Revisar con `dependencyInsight` antes de cambiar versiones.

## Qué mejorar

1. Ejecutar el análisis Kotlin de CI con JDK 11, SDK 31 y acciones fijadas por SHA, y compilar el APK y ejecutar las pruebas unitarias. El 15/12/2026 se contrastó el wrapper de Gradle 7.5 y su huella de distribución con los originales oficiales; no equivale a una compilación validada. Probar carga inicial sin red, error, reintento y caché. Una respuesta vacía se trata actualmente como error.
2. Validar búsqueda y filtro de generaciones en Android. Sustituir los marcadores de noticias y movimientos por funcionalidad definida o documentarlos como ejemplos.
3. Actualizar dependencias y revisar el permiso global para tráfico HTTP. El endpoint de datos configurado utiliza HTTPS, pero las direcciones de imágenes proceden del catálogo externo. El 15/12/2026 no se pudo recuperar el catálogo fijado; por tanto, no se ha validado que todas las imágenes funcionen con HTTPS ni retirado el permiso. Mantener la atribución y comprobar por separado los derechos de los recursos que no cubre la licencia de código.

**Lenguaje:** Kotlin sigue siendo la elección adecuada para esta aplicación Android. Los archivos Kotlin se encuentran bajo `src/main/java`, pero eso no convierte el proyecto en Java. Conviene corregir los flujos incompletos y mejorar las pruebas antes de cambiar de lenguaje o de tecnología de interfaz.

## Estado de integración del 15/12/2026

La rama de reparación conserva `master` sin cambios. No se ha medido rendimiento ni tamaño final. Se mantiene la interfaz XML, sin añadir dependencias de interfaz. No se debe integrar hasta pasar las pruebas de Gradle y comprobar carga, búsqueda, filtro, ficha y reintento en Android. No se ha cerrado el riesgo de tráfico HTTP del catálogo externo.

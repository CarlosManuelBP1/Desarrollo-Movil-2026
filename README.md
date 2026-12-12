# Desarrollo Móvil 2026

Talleres de Programación para Dispositivos Móviles — Universidad de Caldas.

**Estudiante:** Carlos Manuel Botero Patiño.

Este repositorio reúne los proyectos Android y Kotlin de consola. Cada proyecto conserva su propia carpeta y configuración Gradle: para ejecutarlo, abre su carpeta en Android Studio o IntelliJ, no la raíz del repositorio.

## Talleres

| Taller | Proyecto | Documentación |
|---|---|---|
| Kotlin básico: siete ejercicios | [KotlinBasico](KotlinBasico/) | [README](KotlinBasico/README.md) |
| Clase 01: presentación personal | [MyApplication](MyApplication/) | [Análisis](MyApplication/ANALISIS.md) |
| Clase 02: fundamentos de Kotlin | [TallerClase02Kotlin](TallerClase02Kotlin/) | [Análisis](TallerClase02Kotlin/ANALISIS.md) |
| Clase 03: funciones, inventario y lambdas | [TallerClase03Kotlin](TallerClase03Kotlin/) | [Reflexión](TallerClase03Kotlin/README.md) · [Respuestas](TallerClase03Kotlin/RESPUESTAS.md) |
| Clase 04: ciclo de vida | [CicloDeVidaDemo](CicloDeVidaDemo/) | [Análisis](CicloDeVidaDemo/ANALISIS.md) |
| Clase 05: perfil con Compose | [PerfilUsuario](PerfilUsuario/) | [Análisis](PerfilUsuario/ANALISIS.md) · [Evidencias](PerfilUsuario/capturas/) |
| Clase 06: catálogo y navegación | [Parcial1](Parcial1/) | [Análisis](Parcial1/ANALISIS.md) |
| Clase 08: catálogo MVVM | [CatalogoMVVM](CatalogoMVVM/) | [Análisis MVVM](CatalogoMVVM/ANALISIS_MVVM.md) |

## Prácticas adicionales

- [MyApplication2](MyApplication2/): variables y estado interactivo.
- [Talleres](Talleres/): resultados de Kotlin básico en una aplicación Android.
- [Unscramble](basic-android-kotlin-compose-training-unscramble-starter/): juego de palabras con ViewModel. Conserva su licencia original.

## Documentos y evidencias

- [Enunciados de los talleres](enunciados/), sin Clase 10.
- [Informe de verificación existente](VERIFICACION.md).
- [Pruebas del perfil en emulador](PerfilUsuario/VERIFICACION_EMULADOR.md).
- Los análisis, respuestas, README y capturas de cada proyecto se conservan como estaban al consolidar.

Las reflexiones y evidencias pendientes, el cuestionario externo de 15 preguntas y la revisión por pares se completarán manualmente. No se realizaron nuevas compilaciones ni pruebas para esta consolidación: el informe de verificación corresponde al trabajo previo.

## Uso

En proyectos Android, abre la carpeta del proyecto, configura tu SDK/JDK local y sincroniza Gradle. En los proyectos de consola, ejecuta desde su carpeta `gradlew.bat run` (Windows) o `sh gradlew run` (Linux/macOS). Consulta cada README para más detalles.

Todo el código se versiona en **este único repositorio**. Las instrucciones anteriores que proponían repositorios separados en los documentos conservados son históricas; no se debe ejecutar git init dentro de cada proyecto.

Se excluyen Clase 10, respaldos, APK, cachés, credenciales, configuraciones locales y resultados de compilación. Los originales en D:\Moviles Talleres no se modificaron.

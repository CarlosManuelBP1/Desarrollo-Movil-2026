# Organización de los talleres

Cada carpeta de la tabla es un proyecto independiente. Abrir la carpeta que contiene `settings.gradle.kts`, no la carpeta general `Moviles Talleres`.

| Entrega | Carpeta | Nombre sugerido para GitHub |
|---|---|---|
| Kotlin básico: 7 ejercicios | [KotlinBasico](KotlinBasico) | kotlin-basico-carlos-botero |
| Clase 01: primera app y presentación | [MyApplication](MyApplication) | clase01-presentacion |
| Clase 02: variables, nulabilidad y control de flujo | [TallerClase02Kotlin](TallerClase02Kotlin) | clase02-fundamentos-kotlin |
| Clase 03: funciones, envío, inventario y lambdas | [TallerClase03Kotlin](TallerClase03Kotlin) | clase03-kotlin-evaluativo |
| Clase 04: ciclo de vida | [CicloDeVidaDemo](CicloDeVidaDemo) | clase04-ciclo-de-vida |
| Clase 05: perfil Compose | [PerfilUsuario](PerfilUsuario) | clase05-perfil-compose |
| Clase 06: lista y navegación | [Parcial1](Parcial1) | clase06-catalogo-navegacion |
| Clase 08: MVVM | [CatalogoMVVM](CatalogoMVVM) | clase08-catalogo-mvvm |

Clase 10 queda excluida por petición del estudiante.

## Prácticas adicionales conservadas

- `MyApplication2`: ejemplo interactivo de variables. No sustituye TallerClase02Kotlin.
- `Talleres`: aplicación Android con resultados de los siete ejercicios. Para entregar el archivo de consola usar KotlinBasico.
- `basic-android-kotlin-compose-training-unscramble-starter`: juego Unscramble. No sustituye el catálogo MVVM de Clase 08.

## Qué falta para una entrega académica completa

El código y las comprobaciones técnicas se distinguen del trabajo personal. Consultar `VERIFICACION.md` para los resultados efectivamente obtenidos, sin asumir que todas las pruebas de ejecución ya se hicieron.

- Completar las reflexiones, predicciones y evidencias experimentales indicadas en cada ANALISIS.md. Si una predicción se escribe después de conocer la solución, señalarlo honestamente.
- Clase 01: comparación Android/iOS, razones para usar Kotlin e investigación de Google completadas con las respuestas del estudiante y una fuente verificada. Faltan las capturas indicadas en su análisis.
- Clase 03: mini-retro completada con las respuestas del estudiante. Falta el documento `Taller_Evaluativo_Kotlin_ABWC_Unit1-2.docx/pdf`, al que el PDF remite las 15 preguntas; RESPUESTAS.md señala este pendiente. Falta también la revisión por pares.
- Revisar los datos personales de ejemplo antes de entregar.
- Las capturas generadas en pruebas son evidencias reales del emulador; no sustituyen todos los experimentos de los PDF.

## Cómo subir cada proyecto

1. Elegir una fila de la tabla y abrir esa carpeta.
2. Revisar el README, las fuentes, el análisis y las capturas.
3. Crear un repositorio vacío en GitHub para esa entrega.
4. Desde la carpeta del proyecto, ejecutar `git init`, `git add .`, `git commit -m "Entrega inicial"`, `git branch -M main`.
5. Configurar el remoto del repositorio recién creado y ejecutar `git push -u origin main`.

Cada proyecto tiene .gitignore. No agregar a GitHub `local.properties`, `.gradle`, `.idea`, `build` ni los respaldos. Conservar `gradlew`, `gradlew.bat` y `gradle/wrapper`.

No se han creado repositorios remotos ni publicado cambios automáticamente.

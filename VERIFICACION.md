# Verificación técnica — 12 de diciembre de 2026

Se verificaron las fuentes con JBR 25 de Android Studio, Gradle 9.5 y el SDK Android 37 instalado. No se publicó ningún repositorio.

| Proyecto | Resultado | Tests JUnit ejecutados | Fallos |
|---|---|---:|---:|
| MyApplication | APK debug generado | 1 | 0 |
| MyApplication2 | APK debug generado | 1 | 0 |
| Talleres | APK debug generado | 1 | 0 |
| CicloDeVidaDemo | APK debug generado | 1 | 0 |
| Parcial1 | APK debug generado | 1 | 0 |
| PerfilUsuario | APK debug generado | 0 | 0 |
| CatalogoMVVM | APK debug generado | 2 | 0 |
| basic-android-kotlin-compose-training-unscramble-starter | APK debug generado | 2 | 0 |
| KotlinBasico | Programa de consola ejecutado | 0 | 0 |
| TallerClase02Kotlin | Programa de consola ejecutado | 4 | 0 |
| TallerClase03Kotlin | Programa de consola ejecutado | 4 | 0 |

## Alcance de las pruebas

Las pruebas nuevas verifican límites de notas e IMC, promedio vacío y decimal, entrada inválida, tarifas de envío, inventario sin ventas inválidas, carga y favoritos del ViewModel, y lógica de Unscramble. Los proyectos originales también conservan sus pruebas de plantilla; pasar esas pruebas no equivale a una revisión exhaustiva de la interfaz. KotlinBasico se ejecutó completo y no tiene una suite JUnit propia.

PerfilUsuario se probó además en el emulador API 36: apertura, contador=5 conservado al rotar, nombre vacío y actualización de logros. Ver PerfilUsuario/VERIFICACION_EMULADOR.md y sus cuatro capturas. No se certifican pruebas manuales completas de todas las aplicaciones.

## Pendientes académicos

Completar las reflexiones personales, los experimentos comparativos con bugs temporales y las capturas pendientes indicadas en cada análisis. Para Clase 03 falta el documento externo que contiene las 15 preguntas; no se inventaron. Clase 10 está excluida.

Actualización documental: se incorporaron las respuestas del estudiante a la comparación e investigación de Clase 01 y a la mini-retro de Clase 03. Se verificó en Android Developers el uso de Kotlin por Google, incluido Maps. Estos apartados ya no están pendientes. Se corrigió la redacción y se precisó la distinción entre lenguajes, entornos de desarrollo y dispositivos compatibles, sin añadir experiencias personales no relatadas por el estudiante. No se modificó el código de las aplicaciones.

## Organización

Consultar LEEME_ORGANIZACION.md para la relación entre talleres, carpetas y repositorios. Los originales se preservaron en _respaldo_antes_de_organizar_20261212.

## Comprobación adicional del catálogo MVVM

El APK se instaló y MainActivity abrió en el emulador (am start: Status ok). No se completó una prueba manual de navegación/favoritos ni se obtuvo una captura de esa ejecución; esos comportamientos cuentan con la revisión de código y la prueba de ViewModel indicada arriba.

## Entregables guardados

Se compararon 377 archivos de los proyectos con las fuentes probadas: no hubo diferencias. Los ocho APK debug están en APKs_Prueba; son archivos para instalar y probar, separados de los repositorios de código.

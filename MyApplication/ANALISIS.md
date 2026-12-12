# Clase 01 — Análisis y evidencias

## Comparación entre Android e iOS

1. **Lenguajes y entorno de desarrollo.** En Android se utilizan principalmente Kotlin y Java, normalmente con Android Studio. En iOS se utiliza principalmente Swift con Xcode. Esto importa porque cambia el lenguaje y las herramientas que necesitamos aprender para desarrollar una aplicación en cada plataforma.
2. **Apertura y personalización.** La base de Android, AOSP, es de código abierto y permite más posibilidades de adaptación y personalización. iOS es un sistema más cerrado y controlado por Apple. Esto influye en la libertad que tienen los fabricantes y los usuarios para modificar el sistema y adaptarlo a sus necesidades.
3. **Dispositivos compatibles.** Android funciona en dispositivos de diferentes fabricantes, mientras que iOS se utiliza en los iPhone de Apple. Esto importa porque Android ofrece una mayor variedad de equipos y configuraciones, que también debemos tener en cuenta al probar una aplicación.

## Dos razones para usar Kotlin

1. **Permite hacer más con menos código.** Me resulta más cómodo porque su sintaxis es más sencilla y reduce el código repetitivo necesario para realizar muchas tareas. Esto facilita el desarrollo.
2. **Facilita la lectura y el mantenimiento.** Al tener un código más claro y fácil de entender, resulta más sencillo corregir errores, realizar cambios y seguir ampliando un producto.

## Empresa que utiliza Kotlin

Google utiliza Kotlin para desarrollar sus aplicaciones Android, entre ellas Google Maps. La documentación oficial de Android confirma que sus ingenieros lo utilizan también en aplicaciones como Home, Play, Drive y Mensajes.

Fuente: [Enfoque de prioridad de Kotlin en Android — Android Developers](https://developer.android.com/kotlin/first?hl=es-419), sección «También usamos Kotlin». Consultada el 12 de diciembre de 2026.

## Evidencias pendientes

- Captura de la app y del dispositivo conectado.
- Captura de System.out en Logcat con miPresentacion().

## Estructura verificada en el proyecto
- Entrada: app/src/main/AndroidManifest.xml, MainActivity.
- Dependencias: app/build.gradle.kts.
- minSdk es 29: esta configuración requiere Android 10 o superior.
- compose = true habilita el soporte de Compose.
- El saludo está en res/values/strings.xml.

No se presentan predicciones ni capturas simuladas como observaciones reales.

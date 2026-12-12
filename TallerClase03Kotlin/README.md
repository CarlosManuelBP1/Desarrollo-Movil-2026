# TallerClase03Kotlin

Proyecto Kotlin/JVM de consola. Abrir esta carpeta en IntelliJ o Android Studio. No es una aplicación Android.

Ejecutar: `gradlew.bat run`. Verificar: `gradlew.bat test`. Requiere JDK compatible con Gradle 9.5 (se utilizó el JBR de Android Studio).

Antes de entregar: agregar las capturas propias y completar el cuestionario cuando se disponga del enunciado con las 15 preguntas.

## Mini-retro personal

### Dificultades
Una de las cosas que más se me dificultó al usar Kotlin fue manejar los estados de la aplicación y actualizar correctamente los datos. Por ejemplo, en una aplicación que estoy desarrollando de manera independiente, al registrar una serie de ejercicio tenía que diferenciar las repeticiones planeadas de las que realmente realizaba el usuario.

Lo resolví utilizando un ViewModel para controlar los estados y actualizando la base de datos al finalizar la serie. Esto me ayudó a comprender mejor cómo trabajar con Kotlin y Jetpack Compose, especialmente al mostrar información que cambia mientras el usuario utiliza la aplicación.

### Aplicación en Android
Usaría una sealed class al obtener datos de una API, porque me permitiría representar los diferentes estados de una pantalla: Loading mientras se cargan los datos, Success cuando se obtienen correctamente, Error cuando ocurre un problema y Empty cuando no se encuentra información.

Esto me ayudaría a organizar lo que debe mostrar la interfaz en cada situación y a entender mejor qué está ocurriendo con los datos. Para mí, su utilidad principal sería facilitar la organización del código que maneja esos estados.

### Tres aprendizajes
1. Aprendí a utilizar mejor Kotlin para escribir código más sencillo y fácil de entender.
2. Comprendí mejor cómo manejar los estados de una aplicación Android y actualizar la información que ve el usuario.
3. Aprendí a utilizar Jetpack Compose para construir interfaces gráficas.

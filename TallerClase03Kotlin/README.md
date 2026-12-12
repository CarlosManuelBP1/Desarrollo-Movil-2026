# Taller Clase 03 - Kotlin

**Estudiante:** Carlos Manuel Botero Patiño

## Descripción

Taller de programación en Kotlin en el que se trabajan funciones, condicionales, manejo de valores nulos, programación orientada a objetos y lambdas.

## Actividades

1. **Perfil y métricas:** cálculo y clasificación del IMC.
2. **Envío seguro:** cálculo del costo de envío, descuentos y validación de cupones.
3. **Inventario:** manejo de productos, ventas, reposición y valor del inventario.
4. **Lambdas:** filtrado, transformación y conteo de productos.

## Ejecución

Abrir el proyecto en Android Studio y ejecutar la función `main()` del archivo `Main.kt`.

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

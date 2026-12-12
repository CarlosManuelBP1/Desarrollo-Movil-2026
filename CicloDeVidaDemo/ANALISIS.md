# Análisis - Taller Clase 04

## Estructura del proyecto

La Activity principal es `ActivityA`, que se encuentra declarada en el archivo `AndroidManifest.xml` mediante MAIN y LAUNCHER.

Si dos Activities tienen esta configuración, pueden aparecer dos accesos a la aplicación desde el menú de aplicaciones del dispositivo.

La configuración del SDK se encuentra en `app/build.gradle.kts`.

- **minSdk (29):** versión mínima de Android necesaria para instalar la aplicación.
- **targetSdk (37):** versión de Android a la que está dirigida la aplicación.
- **compileSdk (37):** versión del SDK utilizada para compilar el proyecto.

El `applicationId` identifica la aplicación dentro del sistema Android, mientras que el package permite organizar las clases y archivos del código.

## Ciclo de vida de una Activity

| Método | Función |
|---|---|
| onCreate | Inicializa la Activity. |
| onStart | La Activity se hace visible. |
| onResume | Permite interactuar con la Activity. |
| onPause | La Activity pierde el foco. |
| onStop | La Activity deja de estar visible. |
| onRestart | Se ejecuta cuando una Activity detenida vuelve a iniciarse. |
| onDestroy | Se ejecuta cuando la Activity es destruida, aunque no está garantizado si el proceso termina directamente. |

Estos métodos se registran mediante Logcat para poder analizar el comportamiento de la aplicación.

## Análisis del problema

Guardar una referencia a una Activity dentro de un `companion object` puede provocar problemas de memoria, porque la referencia puede seguir existiendo incluso después de destruir la Activity.

Un contador almacenado en una variable estática puede conservarse al girar la pantalla, pero su valor se pierde si el sistema termina el proceso de la aplicación.

Para conservar el estado temporal de la interfaz se utiliza `onSaveInstanceState`, que permite guardar información en un Bundle y recuperarla cuando se crea nuevamente la Activity.

## Navegación entre Activities

La aplicación utiliza Intent para enviar información entre las tres Activities.

La Activity A envía un mensaje y el contador a B. Después, B envía un número a C, donde se puede modificar y devolver mediante `setResult`.

Para recibir el resultado se utiliza `ActivityResultContracts.StartActivityForResult`.

La navegación también permite comprender el funcionamiento de la pila de Activities o Back Stack.

## Conservación del estado

Al girar la pantalla, Android normalmente destruye y vuelve a crear la Activity. Por esta razón es importante guardar los datos que deben mantenerse durante ese cambio.

La opción No conservar actividades permite comprobar qué sucede cuando una Activity es destruida al pasar a segundo plano. Sin embargo, esto no significa necesariamente que se haya terminado todo el proceso de la aplicación.

`onSaveInstanceState` permite conservar información temporal, pero no reemplaza una base de datos cuando se necesita guardar información de manera permanente.

## Inicio de la aplicación

Se utiliza la clase `MiApp`, que hereda de Application, para registrar el inicio del proceso mediante Logcat.

Esto permite diferenciar cuándo se inicia un nuevo proceso de la aplicación y cuándo se regresa a una aplicación cuyo proceso todavía se encuentra activo.

## Experimentos y evidencias

Los resultados de ejecución y las capturas de Logcat se incorporarán después de realizar las pruebas correspondientes.

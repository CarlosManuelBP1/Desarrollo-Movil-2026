# Taller Clase 04 - Ciclo de vida

**Estudiante:** Carlos Manuel Botero Patiño

## Descripción

Aplicación desarrollada en Kotlin para comprender el ciclo de vida de las Activities en Android, la comunicación entre pantallas y la conservación de datos.

## Contenido

- Ciclo de vida de una Activity.
- Registro de eventos mediante Logcat.
- Navegación entre Activities.
- Envío y recepción de datos mediante Intent.
- Conservación del estado al girar la pantalla.
- Uso de `onSaveInstanceState`.
- Diferencias entre el inicio en frío y el regreso a una aplicación.

## Funcionamiento

La aplicación cuenta con tres Activities:

- **Activity A:** permite modificar un contador y enviar datos a la Activity B.
- **Activity B:** recibe los datos de A y permite enviar un valor a la Activity C.
- **Activity C:** permite modificar el valor recibido y devolverlo a la Activity B.

## Ejecución

Abrir el proyecto en Android Studio y ejecutar la aplicación en un emulador o dispositivo Android.

## Documentación

[Análisis del taller](ANALISIS.md)

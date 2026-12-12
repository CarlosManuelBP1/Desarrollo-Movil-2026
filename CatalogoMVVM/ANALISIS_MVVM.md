# Análisis - Taller Clase 08

## Arquitectura MVVM

MVVM significa Model-View-ViewModel. Esta arquitectura permite separar los datos, la interfaz gráfica y la lógica encargada de manejar el estado de la aplicación.

- **Model:** representa los datos de los personajes y sus características.
- **View:** corresponde a las pantallas y componentes creados con Jetpack Compose.
- **ViewModel:** se encarga de manejar los datos y el estado que utiliza la interfaz.

Esta separación facilita la organización del código y permite realizar cambios en la interfaz sin tener que modificar directamente la lógica de los datos.

## ViewModel

Se utiliza la clase `CatalogoViewModel` para administrar la lista de personajes, el estado de carga y los favoritos.

El ViewModel es compartido entre las pantallas de lista y detalle, permitiendo que ambas utilicen la misma información.

Por ejemplo, al marcar un personaje como favorito desde su detalle, el cambio también debe reflejarse en la lista principal.

## StateFlow y MutableStateFlow

`MutableStateFlow` permite almacenar y modificar un estado, mientras que `StateFlow` permite observar su valor.

En el proyecto se utilizan variables privadas de tipo MutableStateFlow para realizar los cambios desde el ViewModel.

La interfaz recibe estos valores mediante StateFlow y los observa utilizando `collectAsStateWithLifecycle()`.

De esta manera, la interfaz no modifica directamente los datos, sino que solicita los cambios al ViewModel.

## Carga de datos

Para simular la carga de información se utiliza una corrutina mediante `viewModelScope`.

Inicialmente, la lista se encuentra vacía y el estado de carga está activo.

Después de un segundo, se asigna la lista de personajes y se desactiva el indicador de carga.

## Análisis del problema

El problema de utilizar una variable adicional como `cursosCache` es que modificarla no implica necesariamente que la interfaz detecte el cambio.

Si la pantalla está observando un StateFlow, pero los cambios solamente se realizan en otra variable, la información mostrada puede quedar desactualizada.

Para evitar este problema, se mantiene una única fuente de datos en el ViewModel y se actualiza directamente el estado que observa la interfaz.

## Manejo de favoritos

Cada personaje tiene una propiedad llamada `esFavorito`.

Cuando se selecciona un favorito, se utiliza la función `map` para recorrer la lista y `copy` para actualizar el personaje correspondiente.

El contador de favoritos se obtiene a partir de la misma lista de personajes. Esto evita tener que actualizar manualmente un contador independiente.

## Diferencia entre remember y ViewModel

`remember` permite conservar información durante las recomposiciones de una pantalla, pero por sí solo no garantiza que los datos se mantengan al girar el dispositivo.

ViewModel permite conservar el estado durante los cambios de configuración de la Activity, como la rotación de pantalla.

Además, permite separar la lógica de la interfaz y compartir el estado entre diferentes pantallas.

Para conservar los favoritos después de cerrar completamente la aplicación o terminar su proceso, sería necesario implementar otro mecanismo de almacenamiento o restauración de estado.

## Pruebas unitarias

El proyecto incluye pruebas para comprobar:

- El estado inicial de carga.
- La carga de los 12 personajes.
- La selección y eliminación de favoritos.
- La actualización del contador de favoritos.
- El comportamiento al utilizar un identificador inexistente.

## Referencias

[Android Developers - ViewModel](https://developer.android.com/topic/libraries/architecture/viewmodel)

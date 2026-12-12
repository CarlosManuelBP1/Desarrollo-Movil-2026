# Análisis - Taller Clase 06

## Modelo de datos

Se utiliza una data class llamada `Nombres` para representar la información de cada personaje.

Cada personaje cuenta con un identificador, nombre, imagen, descripción, superpoderes, universo y clasificación como héroe o villano.

También se utilizan enum class para representar los universos Marvel y DC, y diferenciar entre héroes y villanos.

## Listas y búsqueda

Para mostrar los personajes se utiliza `LazyColumn`, que permite cargar los elementos de una lista a medida que se necesitan en la pantalla.

La búsqueda se realiza mediante la función `filter`, comparando el texto ingresado por el usuario con el nombre de cada personaje.

Los filtros también permiten seleccionar el universo y la clasificación de los personajes.

## Componentes reutilizables

Se creó el componente `HeroCard` para mostrar la información de los personajes.

Este componente se utiliza tanto en la lista principal como en la pantalla de favoritos y en el detalle, evitando repetir código.

También se utiliza Coil para cargar las imágenes de los personajes desde Internet.

## Navegación

La aplicación cuenta con tres pantallas: lista de personajes, detalle y favoritos.

Para navegar entre ellas se utiliza Navigation Compose mediante NavHost y NavController.

Al seleccionar un personaje, se envía su identificador como argumento de navegación. La pantalla de detalle utiliza ese identificador para buscar y mostrar la información correspondiente.

Para regresar a la pantalla anterior se utiliza `popBackStack()`.

## Análisis del problema de navegación

Al llamar varias veces a `navigate()`, se pueden agregar destinos repetidos a la pila de navegación.

Esto puede ocasionar que el usuario tenga que presionar varias veces el botón de regresar para volver a una pantalla anterior.

Para evitar copias consecutivas del mismo destino en la parte superior de la pila se utiliza `launchSingleTop = true`.

Esta opción se aplica al navegar hacia el detalle de los personajes y la pantalla de favoritos.

## Manejo del estado

Se utiliza `rememberSaveable` para conservar la búsqueda, los filtros y los identificadores de los personajes favoritos.

Al agregar o eliminar un favorito, se actualiza la lista de identificadores para que Compose pueda detectar el cambio y actualizar la interfaz.

Los favoritos se pueden consultar desde una pantalla independiente.

## Back Stack

El Back Stack funciona como una pila que almacena los destinos de navegación.

Cuando se abre una nueva pantalla, esta se agrega a la pila. Al regresar mediante `popBackStack()`, se retira el destino actual y se vuelve al anterior.

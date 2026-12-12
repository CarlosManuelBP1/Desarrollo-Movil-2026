# Análisis - Taller Clase 05

## Manejo del estado

En Jetpack Compose es importante manejar correctamente el estado de los componentes para que la interfaz se actualice cuando cambian los datos.

En esta aplicación se utiliza `rememberSaveable` para conservar el nombre, el contador de publicaciones y la lista de logros cuando se vuelve a crear la Activity.

## Análisis del problema

El problema de utilizar `mutableListOf` dentro de `remember` es que Compose no necesariamente detecta cuando se agrega o elimina un elemento de la lista.

Esto puede hacer que los datos cambien, pero que la interfaz no se actualice correctamente.

Para solucionar este problema se utiliza un estado observable y se reasigna la lista cada vez que se agrega un nuevo logro.

## Diferencia entre remember y rememberSaveable

`remember` permite conservar un valor durante las recomposiciones de la interfaz.

Por otro lado, `rememberSaveable` también permite recuperar valores compatibles cuando se vuelve a crear la Activity, por ejemplo, al girar la pantalla del dispositivo.

Esto resulta útil para evitar que el contador y otros datos de la interfaz se pierdan durante un cambio de orientación.

Sin embargo, no reemplaza una base de datos para guardar información de forma permanente.

## Uso de Modifier

- `clip(CircleShape)`: permite dar una forma circular al avatar.
- `background`: establece el color de fondo.
- `fillMaxWidth`: permite que un componente ocupe todo el ancho disponible.
- `padding`: agrega espacio entre los elementos.
- `size`: permite establecer el tamaño de un componente.

El orden de los modificadores es importante porque puede cambiar la apariencia final de los componentes.

## Validaciones

Se evita que el contador de publicaciones sea menor que cero. También se valida que el nombre y los nuevos logros no estén vacíos.

Cuando se guarda un nombre vacío, la aplicación muestra el texto "Usuario sin nombre".

## Animaciones

Se utiliza `AnimatedVisibility` para mostrar u ocultar el formulario de edición del nombre.

## Referencias

[Android Developers - Guardar estados de la interfaz](https://developer.android.com/develop/ui/compose/state-saving)

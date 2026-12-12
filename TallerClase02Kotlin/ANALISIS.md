# Análisis - Taller Clase 02

## Variables y tipos de datos

La diferencia entre `val` y `var` es que una variable declarada con `val` no se puede reasignar, mientras que una declarada con `var` sí permite cambiar su valor.

Por ejemplo, el nombre se puede declarar con `val`, mientras que la edad se puede declarar con `var` para permitir modificarla.

Kotlin también permite reconocer automáticamente el tipo de dato de una variable, aunque no se indique explícitamente.

Para realizar conversiones se pueden utilizar funciones como `toInt()` y `toString()`.

## Manejo de valores nulos

En Kotlin se utiliza `?` después del tipo de dato para indicar que una variable puede contener un valor nulo.

- `?.` permite acceder a una propiedad cuando el valor no es nulo.
- `?:` permite asignar un valor alternativo cuando se encuentra un null.
- `let` permite ejecutar un bloque de código con el valor no nulo cuando se utiliza junto con `?.`.
- `!!` fuerza el uso del valor y puede generar un error si es nulo.

Es preferible validar los valores antes de utilizarlos para evitar errores durante la ejecución.

## Control de flujo

El ciclo `while` comprueba la condición antes de ejecutar las instrucciones, mientras que `do-while` ejecuta las instrucciones al menos una vez.

La expresión `when` permite evaluar diferentes condiciones de una forma más organizada que utilizar varios `if` consecutivos.

También existe una diferencia entre los rangos `1..5` y `1 until 5`. El primero incluye el número 5 y el segundo no.

## Sistema de calificaciones

Se utiliza `when` para clasificar las notas según su valor. También se calcula el promedio de las calificaciones y se determina si el estudiante aprueba o reprueba.

Se valida que las notas estén entre 0 y 100 y que la lista no esté vacía antes de mostrar el promedio.

## Validación de entradas

La función `toIntOrNull()` permite convertir un texto en un número entero. Si el dato ingresado no es válido, devuelve null en lugar de generar una excepción.

Esto resulta útil al trabajar con formularios y datos ingresados por los usuarios en aplicaciones Android.

# Clase 02 — Explicación técnica y trabajo personal pendiente

## Variables
nombre, estatura, esEstudiante e inicial son val porque no se reasignan. edad es var porque se incrementa. Los tipos inferidos de a–e son Int, Long, Double, Float y String. La conversión a centímetros usa toInt; la conversión de edad usa toString.

## Null safety
String? admite null. Una llamada directa a length no garantiza un receptor válido. ?. solo accede cuando hay valor; ?: proporciona el resultado alternativo; let ejecuta el bloque con el valor no nulo. !! fuerza la comprobación y puede lanzar NullPointerException: la clase exacta se imprime al ejecutar el experimento. Es preferible expresar la garantía con tipos y validaciones.

## Control de flujo
while puede ejecutar cero iteraciones; do-while ejecuta al menos una, útil al mostrar un menú antes de validar una opción. when como expresión debe producir un valor para todos los casos. 1..5 incluye 5; 1 until 5 lo excluye. average evita la división entera y la lista vacía se resuelve devolviendo null.

## Bonus
toIntOrNull permite manejar texto inválido sin una excepción. Una entrada vacía produce null. Para entrada real: gradlew.bat run --args=--interactivo.

## Evidencia personal pendiente
1. Reasignar temporalmente un val y copiar el mensaje exacto del compilador.
2. Probar apodo.length con String? y copiar el error; restaurar después el código válido.
3. Probar un when no exhaustivo y registrar el error.
4. Adjuntar salidas y capturas de las partes ejecutadas.
5. Revisar estos conceptos y explicar con palabras propias las decisiones. No se han inventado observaciones personales.

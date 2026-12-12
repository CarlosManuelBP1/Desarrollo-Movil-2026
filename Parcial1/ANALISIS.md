# Clase 06 — Lista y navegación

## Implementación
Doce personajes con id, nombre, descripción corta y larga, imágenes, búsqueda por nombre y categorías Héroes Marvel, Héroes DC y Villanos. Se conservan los filtros por universo y bando del proyecto original, además de favoritos. El detalle recibe el id, consulta el modelo y permite regresar con popBackStack. Los favoritos se guardan como IDs y se reasignan para notificar cambios.

## Bug y corrección
Cada navigate agrega un destino. launchSingleTop = true evita otra copia del mismo destino en el tope. No impide navegar legítimamente a dos personajes distintos. Se aplica tanto a detalles como al destino favoritos. La búsqueda usa rememberSaveable; LazyColumn conserva su estado dentro del destino de navegación.

## Pendiente de evidencia real
1. Registrar una predicción personal antes de repetir el experimento.
2. En una copia temporal, retirar launchSingleTop y pulsar varias veces la misma tarjeta; documentar lo observado.
3. Restaurar launchSingleTop y repetir; guardar evidencia antes/después.
4. Probar dos tarjetas distintas, búsqueda activa, regreso y posición del scroll.
5. Capturar lista filtrada y detalle. Repetir lista → detalle → volver cinco veces.

Los resultados esperados de esta guía no se presentan como pruebas ya realizadas por el estudiante.

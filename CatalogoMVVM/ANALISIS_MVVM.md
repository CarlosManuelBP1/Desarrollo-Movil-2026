# Clase 08 — MVVM

## Implementación y única fuente de verdad
CatalogoViewModel expone elementos y cargando como StateFlow de solo lectura. La lista comienza vacía; viewModelScope espera un segundo y publica los doce personajes. marcarFavorito actualiza la lista con copy/map. El conteo de favoritos se deriva con map/stateIn; no existe un contador manual duplicado. El ViewModel no importa Compose. La UI observa con collectAsStateWithLifecycle.

El ViewModel se crea por encima del NavHost. Lista y detalle observan la misma instancia y ambos envían acciones al ViewModel. Al rotar, Android conserva esta instancia. No se promete persistencia de favoritos después de terminar el proceso: eso requeriría SavedStateHandle o almacenamiento persistente.

## Bug del enunciado
Una variable cursosCache arbitraria no es observable por Compose. Actualizar solo esa variable deja intacto el StateFlow observado. La solución elimina la copia paralela y actualiza directamente el flujo privado. La pantalla no modifica estado del ViewModel por su cuenta.

## Verificación automatizada
CatalogoViewModelTest comprueba carga inicial, doce elementos, cambio de favorito, conteo derivado, desmarcado e id inexistente.

## Evidencia personal pendiente
- Predicción inicial y comparación honesta con lo observado.
- Reproducir el bug de caché en una copia de trabajo; registrar síntoma y restaurar la versión corregida.
- Marcar 2–3 favoritos, abrir detalle y rotar: capturar el resultado real.
- Comparar temporalmente con remember y documentar las diferencias.
- Capturar carga, lista y detalle. Completar reflexión propia.

Fuente técnica: https://developer.android.com/topic/libraries/architecture/viewmodel

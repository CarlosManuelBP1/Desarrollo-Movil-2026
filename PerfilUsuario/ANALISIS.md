# Clase 05 — Perfil de usuario

## Implementación
El nombre, borrador, contador, edición y logros usan rememberSaveable. Los logros son una ArrayList<String> pequeña guardable en Bundle y se actualizan por reasignación: logros = ArrayList(logros + nuevoLogro). No hay una lista mutable que cambie silenciosamente sin notificar al estado observable. El contador no baja de cero. El nombre vacío se normaliza a Usuario sin nombre. Las iniciales se generan desde el nombre. AnimatedVisibility muestra el formulario.

## Diagnóstico técnico del bug del enunciado
Mutar una mutableListOf dentro de remember no constituye por sí mismo una escritura de estado de Compose. Reasignar el valor de mutableStateOf sí notifica el cambio. remember conserva objetos durante recomposiciones; rememberSaveable puede restaurar el estado desde el Bundle cuando se recrea la Activity. Esto no sustituye una base de datos para información permanente.

## Modifier
- clip(CircleShape) antes de background recorta el fondo del avatar.
- fillMaxWidth en Card ocupa el ancho disponible; padding dentro del contenido separa texto y bordes.
- padding del Scaffold evita que el contenido quede detrás de las barras del sistema; después se añade el margen visual de 24 dp.

## Evidencia y reflexión pendientes
- Predicción personal: escribir lo que se esperaba, indicando si se hace después de conocer la solución.
- Captura de perfil estático y de nombre vacío.
- En una copia experimental, usar remember { mutableListOf(...) }, registrar el síntoma y devolver la implementación corregida. No introducir el bug en la entrega final.
- Comparar temporalmente remember y rememberSaveable al rotar con contador=5; capturar ambos resultados.
- Explicar con palabras propias lo observado, las dificultades y por qué se corrigió.

Fuente técnica: https://developer.android.com/develop/ui/compose/state-saving

# Pruebas de funcionamiento

**Fecha:** 12 de diciembre de 2026.

**Dispositivo:** Emulador Android API 36.

## Resultados

| Prueba | Resultado |
|---|---|
| Inicio de la aplicación | El perfil se muestra correctamente. |
| Rotación de pantalla | El contador conserva su valor de 5. |
| Validación del nombre vacío | Se muestra Usuario sin nombre. |
| Agregar un logro | El nuevo elemento aparece en la lista. |

## Evidencias

### Perfil inicial

![Perfil inicial](capturas/01_perfil.png)

### Conservación del contador al girar la pantalla

![Rotación de pantalla](capturas/02_rotacion_contador_5.png)

### Validación del nombre vacío

![Nombre vacío](capturas/03_nombre_vacio.png)

### Registro de un nuevo logro

![Nuevo logro](capturas/04_logro_agregado.png)

## Alcance

Estas pruebas corresponden a la versión actual de la aplicación. La comparación experimental entre `remember` y `rememberSaveable` todavía no se ha realizado.

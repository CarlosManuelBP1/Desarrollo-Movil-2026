# Verificación real — 12 de diciembre de 2026

Dispositivo: emulador Medium_Phone_API_36.0. APK debug generado con Gradle.

| Comprobación | Resultado | Evidencia |
|---|---|---|
| Abrir MainActivity | Correcto; perfil visible | capturas/01_perfil.png |
| Pulsar + cinco veces y rotar a horizontal | El contador conserva 5 | capturas/02_rotacion_contador_5.png |
| Editar nombre, borrar todo y guardar | Muestra Usuario sin nombre | capturas/03_nombre_vacio.png |
| Escribir Prueba de estado y agregar logro | La lista muestra el nuevo elemento | capturas/04_logro_agregado.png |

Los resultados se comprobaron mediante la jerarquía de accesibilidad del emulador y capturas reales. Se restauró su configuración de rotación automática después de la prueba.

Al iniciar el emulador apareció una espera de System UI; se esperó a que respondiera y las comprobaciones anteriores se realizaron después. No se observó ese diálogo como error de la aplicación.

No se ejecutó aquí el experimento comparativo con una versión defectuosa de remember/mutableListOf. Esa evidencia y la reflexión personal siguen pendientes según ANALISIS.md.

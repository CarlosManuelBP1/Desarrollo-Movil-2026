# Clase 04 — Ciclo de vida

## Código
ActivityA es la entrada del manifest. A transmite texto y contador a B. B usa ActivityResultContracts.StartActivityForResult para abrir C y recibir el valor modificado. A y C guardan su contador en Bundle. MiApp registra el arranque del proceso. Las tres Activities registran los siete callbacks con identidad de instancia. B también preserva el resultado recibido al recrearse.

## Configuración actual
applicationId/namespace: com.universidad.ciclodevidademo. minSdk=29, targetSdk=37, compileSdk=37. Dependencias en app/build.gradle.kts. ActivityA exportada como launcher; B y C no exportadas.

## Diagnóstico
Guardar una referencia estática a la Activity puede retenerla después de su destrucción. Un contador estático puede sobrevivir a rotación mientras vive el proceso, pero no a la muerte del proceso. El Bundle sirve para estado transitorio de UI, no para guardar datos de forma permanente.

## Aclaración importante del experimento
“No conservar actividades” destruye Activities al dejarlas; no equivale a matar el proceso. Una rotación también puede recrear la Activity conservando el proceso. Para comprobar muerte de proceso, enviar la app a segundo plano y terminar su proceso con am kill; force-stop no reproduce la misma restauración. El orden exacto de onSaveInstanceState respecto de los callbacks depende del nivel de Android: registrar la secuencia real.

## Evidencias pendientes
- Predicciones personales, claramente distinguidas de explicaciones posteriores.
- Logcat real: abrir, Home/Recientes, rotar, Atrás y A → B → C → B → A.
- Contador=5 antes/después de rotación y de No conservar actividades.
- Verificar por separado muerte de proceso en segundo plano.
- Capturas de cold start (MiApp.onCreate) y regreso sin reiniciar proceso.

El análisis anterior se conserva en ANALISIS_ORIGINAL_POR_VERIFICAR.md. Sus trazas y afirmaciones de observación no se certifican sin contrastarlas con una ejecución real.

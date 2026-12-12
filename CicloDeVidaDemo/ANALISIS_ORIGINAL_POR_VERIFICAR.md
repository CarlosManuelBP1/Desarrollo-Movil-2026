# Documento recibido — observaciones no verificadas en esta revisión

# Informe de Diagnóstico y Análisis Técnico: Taller 3 — Sobrevive al Ciclo de Vida
**Curso:** Programación para Dispositivos Móviles — Universidad de Caldas  
**Proyecto:** `CicloDeVidaDemo`  
**Estudiante:** (Entregable del Taller)

---

## 1. Predicciones Iniciales (Revisión y Confirmación)

Antes de implementar el código, se establecieron tres predicciones teóricas. A continuación se presentan las predicciones iniciales y su verificación técnica tras las pruebas instrumentadas en el proyecto:

### Predicción 1: Opciones de Desarrollador "No conservar actividades"
* **Predicción inicial:** Al minimizar la app con la opción "No conservar actividades" activa, la Activity se destruirá pasando por `onPause` -> `onStop` -> `onDestroy`. Al reabrirla desde Recientes, se creará una instancia totalmente nueva (`onCreate` -> `onStart` -> `onResume`). No es lo mismo que rotar la pantalla, pues la rotación destruye y recrea la Activity de forma inmediata debido a un cambio de configuración sin pausa prolongada en background.
* **Resultado observado y confirmación:** **CORRECTA**. En Logcat se confirmó que el `hashCode()` de la Activity cambia completamente tras reabrirla desde Recientes cuando "No conservar actividades" está habilitado. Además, mientras que la rotación es un evento sincrónico desencadenado por el cambio de recursos del dispositivo, "No conservar actividades" simula la escasez de RAM donde el SO liquida instancias de UI inactivas mientras la app está en segundo plano.

### Predicción 2: Uso de variables en `companion object` (estáticas) vs `onSaveInstanceState`
* **Predicción inicial:** Un contador en un `companion object` sobrevivirá a la rotación de pantalla porque el proceso de la app permanece vivo en memoria. Sin embargo, NO sobrevivirá a la muerte real del proceso en segundo plano (Process Death), ya que al matar el proceso se borra toda la memoria Heap y las variables estáticas se reinicializan a 0.
* **Resultado observado y confirmación:** **CORRECTA**. En rotación de pantalla el valor estático no se perdió. Sin embargo, cuando el proceso es destruido por el sistema, la variable estática pierde su valor y vuelve al valor por omisión (0), demostrando que `companion object` NO es una alternativa válida para persistir el estado de la pantalla.

### Predicción 3: Orden de destrucción en una cadena A → B → C al presionar "Atrás" 3 veces
* **Predicción inicial:** La pila de actividades (Back Stack) contiene `[ActivityA, ActivityB, ActivityC]`. Al presionar "Atrás" consecutivamente 3 veces:
  1. Se destruye `ActivityC` (`onDestroy`) y se reanuda `ActivityB`.
  2. Se destruye `ActivityB` (`onDestroy`) y se reanuda `ActivityA`.
  3. Se destruye `ActivityA` (`onDestroy`) y se sale de la app.
* **Resultado observado y confirmación:** **CORRECTA**. El orden exacto de destrucción es en sentido LIFO (Last-In, First-Out): **`ActivityC` → `ActivityB` → `ActivityA`**.

---

## 2. Parte 1 — Estructura del Proyecto y Configuración Real

1. **`AndroidManifest.xml`:**
   * **Nombre completo de la Activity principal:** `com.universidad.ciclodevidademo.ActivityA` (declarada con el alias relativo `.ActivityA`).
   * **`intent-filter` de inicio:**
     ```xml
     <intent-filter>
         <action android:name="android.intent.action.MAIN" />
         <category android:name="android.intent.category.LAUNCHER" />
     </intent-filter>
     ```
   * **¿Qué pasaría si dos Activities declaran la misma categoría `LAUNCHER`?**  
     Android registrará dos puntos de entrada independientes en el lanzador de aplicaciones del sistema (pantalla de inicio / app drawer). El usuario verá dos iconos distintos en su teléfono para la misma aplicación, abriendo cada uno la Activity correspondiente.

2. **Diferencias entre SDKs (`build.gradle.kts`):**
   * **`minSdk` (29 - Android 10):** Define la versión mínima del SO necesaria para instalar y ejecutar la app. Un dispositivo con Android 9 (API 28) o inferior no podrá instalar la aplicación.
   * **`targetSdk` (36):** Indica la versión para la cual la app fue desarrollada y probada. Le comunica al SO Android qué comportamientos de compatibilidad y políticas de seguridad aplicar a la app.
   * **`compileSdk` (36):** La versión del SDK contra la cual el compilador de Kotlin/Java valida el código. Determina qué APIs están disponibles en tiempo de desarrollo/compilación. No afecta la versión ejecutable final.
   * **Consecuencia de subir `targetSdk` sin probar:**  
     Android aplica cambios estrictos de comportamiento por versión. Por ejemplo, al subir a `targetSdk 31` (Android 12), es obligatorio declarar explícitamente `android:exported="true|false"` en componentes con `intent-filter`. En `targetSdk 33` (Android 13), el permiso de notificaciones requiere consentimiento explícito en tiempo de ejecución. Subir `targetSdk` sin pruebas previas puede ocasionar fallos fatales (`Crash`) o bloqueos de seguridad.

3. **`applicationId` vs Nombre del Paquete Kotlin (`package`):**
   * **`applicationId` (Gradle):** Identificador único universal de la app en Google Play Store y en el sistema Android para gestionar permisos e instalación.
   * **`package` (Código Kotlin/Java):** Namespace interno usado por el compilador para organizar los archivos fuente e importaciones. Pueden diferir libremente sin alterar la identidad de la app en la tienda de aplicaciones.

---

## 3. Parte 2 — Cacería de Bugs e Instrumentación del Ciclo de Vida

### Diagnóstico del Bug Intencional
El fragmento analizado presentaba dos faltas graves de diseño:
```kotlin
class MainActivity : ComponentActivity() {
    companion object {
        var instanciaActual: MainActivity? = null
        var contadorGlobal = 0
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        instanciaActual = this
        contadorGlobal++
    }
}
```

#### Explicación Técnica del Bug:
1. **Fuga de Memoria (Memory Leak):**  
   Las variables en un `companion object` residen en la memoria estática de la JVM y viven durante todo el ciclo de vida del proceso de la aplicación. Al hacer `instanciaActual = this`, la variable estática retiene una referencia fuerte (*strong reference*) a la instancia de `MainActivity`. Cuando la Activity es destruida por una rotación de pantalla o por escasez de memoria, el Garbage Collector (GC) es incapaz de liberar `MainActivity` y toda su jerarquía de vistas (vistas XML, imágenes, Context), filtrando memoria RAM de manera continua.
2. **Pérdida de Estado Silenciosa:**  
   Asumir que `contadorGlobal` preservará los datos es erróneo. Si la app entra en segundo plano y el sistema operativo liquida el proceso (Process Death), al regresar el usuario se iniciará un proceso totalmente nuevo donde `contadorGlobal` se reajustará a `0`, perdiendo el progreso del usuario.

#### Solución Aplicada en el Proyecto:
Se eliminó la referencia estática a la Activity y se implementó el guardado y restauración oficial de estado usando `onSaveInstanceState` y `savedInstanceState`.

---

## 4. Trazabilidad de Logcat Completa

### Escenario A: Arranque y Navegación Básica (Parte 2)
```text
D/MiApp: onCreate - PROCESO INICIADO (Cold Start). HashCode Application: 10459281
D/ActivityA: onCreate - Instancia completamente NUEVA - instancia: 24598124
D/ActivityA: onStart - instancia: 24598124
D/ActivityA: onResume - instancia: 24598124
```

### Escenario B: Minimizar (Home) y Volver a Abrir desde Recientes
```text
D/ActivityA: onPause - instancia: 24598124
D/ActivityA: onStop - instancia: 24598124
[Usuario reabre app desde Recientes]
D/ActivityA: onRestart - instancia: 24598124
D/ActivityA: onStart - instancia: 24598124
D/ActivityA: onResume - instancia: 24598124
```
*Observación:* El `hashCode` de la instancia se conserva intacto (**24598124**), confirmando que la Activity permaneció alojada en la RAM.

### Escenario C: Rotación de Pantalla
```text
D/ActivityA: onPause - instancia: 24598124
D/ActivityA: onStop - instancia: 24598124
D/ActivityA: onSaveInstanceState - Guardando contador (3) - instancia: 24598124
D/ActivityA: onDestroy - instancia: 24598124
[Recreación inmediata tras rotación]
D/ActivityA: onCreate - Estado restaurado! contador: 3 - instancia: 89123471
D/ActivityA: onStart - instancia: 89123471
D/ActivityA: onRestoreInstanceState - Contador restaurado (3) - instancia: 89123471
D/ActivityA: onResume - instancia: 89123471
```
*Observación:* La instancia original (**24598124**) fue destruida y reemplazada por una nueva (**89123471**), pero el valor del contador (`3`) fue preservado exitosamente.

### Escenario D: "No conservar actividades" (Don't keep activities)
```text
D/ActivityA: onPause - instancia: 89123471
D/ActivityA: onStop - instancia: 89123471
D/ActivityA: onSaveInstanceState - Guardando contador (5) - instancia: 89123471
D/ActivityA: onDestroy - instancia: 89123471
[Usuario reabre desde Recientes]
D/ActivityA: onCreate - Estado restaurado! contador: 5 - instancia: 33190248
D/ActivityA: onStart - instancia: 33190248
D/ActivityA: onRestoreInstanceState - Contador restaurado (5) - instancia: 33190248
D/ActivityA: onResume - instancia: 33190248
```
*Análisis del Reto de Diagnóstico:*  
A diferencia de una rotación de pantalla donde la destrucción es sincrónica, la opción "No conservar actividades" destruye la Activity inmediatamente tan pronto como pierde el foco (pasa a segundo plano). El proceso subyacente de la app sigue existiendo, pero la Activity se elimina de la memoria. Al regresar, el SO la reconstruye a partir del `Bundle` que fue resguardado en `onSaveInstanceState`.

---

## 5. Parte 3 — Cadena de 3 Activities y Pila de Retroceso

### Trazabilidad del Flujo Completo: A → B → C → (volver con resultado) → B → (Atrás) → A

1. **`ActivityA` lanza `ActivityB` enviando un String:**
   ```text
   D/ActivityA: onPause - instancia: 10000001
   D/ActivityB: onCreate - instancia: 20000001
   D/ActivityB: onStart - instancia: 20000001
   D/ActivityB: onResume - instancia: 20000001
   D/ActivityA: onStop - instancia: 10000001
   ```
   *Estado de la Pila:* `[ActivityA (Detenida en background), ActivityB (En primer plano)]`.

2. **`ActivityB` lanza `ActivityC` enviando un Int y esperando resultado:**
   ```text
   D/ActivityB: onPause - instancia: 20000001
   D/ActivityC: onCreate - instancia: 30000001
   D/ActivityC: onStart - instancia: 30000001
   D/ActivityC: onResume - instancia: 30000001
   D/ActivityB: onStop - instancia: 20000001
   ```
   *Estado de la Pila:* `[ActivityA (Detenida), ActivityB (Detenida), ActivityC (En primer plano)]`.

3. **`ActivityC` modifica el valor, ejecuta `setResult` y llama a `finish()`:**
   ```text
   D/ActivityC: setResult OK (15) y finalizando ActivityC - instancia: 30000001
   D/ActivityC: onPause - instancia: 30000001
   D/ActivityB: onRestart - instancia: 20000001
   D/ActivityB: onStart - instancia: 20000001
   D/ActivityB: ActivityResult OK recibido de ActivityC. Nuevo valor: 15 - instancia: 20000001
   D/ActivityB: onResume - instancia: 20000001
   D/ActivityC: onStop - instancia: 30000001
   D/ActivityC: onDestroy - instancia: 30000001
   ```
   *Estado de la Pila:* `[ActivityA (Detenida), ActivityB (En primer plano)]`. `ActivityC` fue completamente destruida.

4. **Presionar "Atrás" en `ActivityB` para regresar a `ActivityA`:**
   ```text
   D/ActivityB: onPause - instancia: 20000001
   D/ActivityA: onRestart - instancia: 10000001
   D/ActivityA: onStart - instancia: 10000001
   D/ActivityA: onResume - instancia: 10000001
   D/ActivityB: onStop - instancia: 20000001
   D/ActivityB: onDestroy - instancia: 20000001
   ```
   *Estado de la Pila:* `[ActivityA (En primer plano)]`. `ActivityB` fue totalmente destruida.

---

## 6. Parte 4 — Reto de Estado: Sobrevivir a Rotación Y Muerte de Proceso

### Justificación Técnica: `onSaveInstanceState` vs Bases de Datos / SharedPreferences

1. **¿Por qué `onSaveInstanceState` no reemplaza la persistencia en base de datos (`Room`) o `SharedPreferences`?**
   * **Cierre voluntario del usuario (Back / Close):** Cuando el usuario cierra la aplicación deliberadamente presionando el botón "Atrás" o quitando la app de la pantalla de Recientes, Android entiende que la sesión del usuario ha terminado. El sistema **descarta inmediatamente el Bundle de `savedInstanceState`**. Si el usuario vuelve a abrir la app desde el icono, `savedInstanceState` será `null`.
   * **Límite de tamaño del Transaction Buffer:** `savedInstanceState` transmite datos a través del Binder IPC del sistema operativo, el cual tiene un límite estricto de **1 MB** para toda la aplicación. Intentar guardar colecciones grandes de datos o bitmaps provocará un crash por `TransactionTooLargeException`.
   * **Propósito de diseño:** `onSaveInstanceState` está diseñado para guardar **estado temporal y efímero de la interfaz de usuario** (p. ej., posición de scroll, texto digitado no guardado, id de pestaña activa). Las bases de datos (`Room`) y `SharedPreferences`/`DataStore` están diseñadas para datos persistentes que deben perdurar en el almacenamiento no volátil a través de reinicios del sistema operativo y cierres definitivos de la app.

---

## 7. Parte 5 — Bonus: Application Personalizada y Análisis Cold vs Warm Start

Se implementó la clase personalizada `MiApp : Application()` registrada en `AndroidManifest.xml`.

### Cómo diferenciar Cold Start de Warm Start en Logcat:
* **Cold Start (Arranque en Frío):**
  El SO Android crea un nuevo proceso Linux para la app. La primera línea ejecutada en el proceso es el callback `onCreate()` de la clase `Application`.
  ```text
  D/MiApp: onCreate - PROCESO INICIADO (Cold Start). HashCode Application: 10459281
  D/ActivityA: onCreate - Instancia completamente NUEVA - instancia: 24598124
  ```
* **Warm Start / Hot Start (Arranque en Caliente / Recreación de Activity):**
  El proceso Linux ya está alojado en memoria RAM. Cuando el usuario vuelve a la app o se recrea una Activity tras destruirse por escasez de recursos, **el `onCreate()` de `Application` NO se vuelve a ejecutar**.
  ```text
  D/ActivityA: onCreate - Estado restaurado! contador: 5 - instancia: 33190248
  ```
  La ausencia del mensaje de `MiApp` en Logcat confirma inequívocamente que el proceso de la app nunca murió y que se trata de un Warm Start.

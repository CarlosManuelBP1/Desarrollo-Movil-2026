package clase02

fun clasificarNota(nota: Int): String {
 require(nota in 0..100) { "La nota debe estar entre 0 y 100" }
 return when(nota) { in 90..100 -> "A"; in 80..89 -> "B"; in 70..79 -> "C"; in 60..69 -> "D"; else -> "F" }
}
fun promedio(notas: List<Int>): Double? {
 require(notas.all { it in 0..100 }) { "Notas fuera de rango" }
 return notas.takeIf { it.isNotEmpty() }?.average()
}
fun edadSegura(entrada: String?): Int? = entrada?.trim()?.toIntOrNull()?.takeIf { it >= 0 }

fun variablesYTipos() {
 val nombre: String = "Carlos Manuel Botero Patiño"
 var edad: Int = 20 // Dato de ejemplo: reemplazar por la edad actual.
 val estatura: Double = 1.75 // Dato de ejemplo.
 val esEstudiante: Boolean = true
 val inicial: Char = 'C'
 println("$nombre ($inicial), $edad años, $estatura m, estudiante: $esEstudiante")
 edad++
 println("Edad incrementada: $edad")
 val a=10; val b=10L; val c=10.0; val d=10.0f; val e="10"
 listOf(a,b,c,d,e).forEach { println("$it: "+it::class.simpleName) }
 println("Estatura en cm: "+(estatura*100).toInt())
 println("Edad como texto: "+edad.toString())
 try { "abc".toInt() } catch(error: NumberFormatException) { println("Error observado: "+error.javaClass.name+": "+error.message) }
}
fun nullSafety() {
 val apodo: String? = null
 println("Longitud: "+(apodo?.length ?: 0))
 // Experimento aislado: el fallo se captura para permitir ejecutar el resto del taller.
 try { println(apodo!!.length) } catch(error: NullPointerException) { println("Error observado con !!: "+error.javaClass.name) }
 listOf<String?>("carlos@ejemplo.com",null).forEach { correo ->
  correo?.let { println("El correo '$it' tiene "+it.length+" caracteres") } ?: println("No hay correo registrado")
 }
}
fun controlDeFlujo() {
 println("Nota 85 -> "+clasificarNota(85))
 for(i in 1..10) println("7 x $i = "+7*i)
 for(i in 10 downTo 1) println(i)
 println("¡Despegue!")
 var suma=0; var i=1
 while(i<=100) { suma+=i; i++ }
 println("La suma de 1 a 100 es $suma")
}
fun calificaciones(notas: List<Int>) {
 val media=promedio(notas) ?: run { println("No hay notas registradas"); return }
 for(nota in notas) println("Nota $nota -> "+clasificarNota(nota))
 println("Promedio: $media")
 println("Estado: "+if(media>=70) "Aprobado" else "Reprobado")
}
fun main(args: Array<String>) {
 println("PARTE 1 — Variables"); variablesYTipos()
 println("PARTE 2 — Null safety"); nullSafety()
 println("PARTE 3 — Control de flujo"); controlDeFlujo()
 println("PARTE 4 — Calificaciones"); calificaciones(listOf(85,92,67,78,95)); calificaciones(emptyList())
 println("BONUS — Entrada segura")
 listOf("25","abc","",null).forEach { println("Entrada '$it': "+(edadSegura(it)?.toString() ?: "Entrada inválida")) }
 if("--interactivo" in args) { println("Ingresa tu edad:"); println(edadSegura(readlnOrNull()) ?: "Entrada inválida") }
}

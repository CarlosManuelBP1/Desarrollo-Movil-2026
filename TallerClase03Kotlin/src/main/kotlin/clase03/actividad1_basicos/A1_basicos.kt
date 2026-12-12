package clase03.actividad1_basicos
fun calcularIMC(pesoKg: Double, estaturaM: Double): Double {
 require(pesoKg.isFinite() && pesoKg>0 && estaturaM.isFinite() && estaturaM>0)
 return pesoKg/(estaturaM*estaturaM)
}
fun presentacion(nombre: String, edad: Int, imc: Double) = "$nombre tiene $edad años y un IMC de "+"%.2f".format(java.util.Locale.US,imc)
fun clasificarIMC(imc: Double): String = when { imc<18.5 -> "Bajo peso"; imc<25 -> "Normal"; imc<30 -> "Sobrepeso"; else -> "Obesidad" }
fun ejecutar() { val imc=calcularIMC(62.5,1.68); println(presentacion("Ana Gómez",21,imc)); println("Categoría: "+clasificarIMC(imc)) }

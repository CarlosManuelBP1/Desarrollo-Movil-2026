// Archivo: taller1.kt
// Estudiante: Carlos Manuel Botero Patiño

fun ejercicio1_Temperatura() {
    // Declara la variable celsius
    val celsius = 25.0

    // Calcula fahrenheit usando la fórmula: F = (C * 9/5) + 32
    val fahrenheit = (celsius * 9 / 5) + 32

    // Imprime el resultado
    println("$celsius°C equivale a $fahrenheit°F")
}

fun ejercicio2_IMC() {
    // Declara peso y altura
    val peso = 70.0
    val altura = 1.75

    // Calcula el IMC: peso / (altura * altura)
    val imc = peso / (altura * altura)

    // Usa when para clasificar
    val clasificacion = when {
        imc < 18.5 -> "Bajo peso"
        imc in 18.5..24.9 -> "Peso normal"
        imc in 25.0..29.9 -> "Sobrepeso"
        else -> "Obesidad"
    }

    // Imprime los resultados
    println("Peso: ${peso}kg, Altura: ${altura}m")
    println("IMC: %.2f".format(imc))
    println("Clasificación: $clasificacion")
}

fun ejercicio3_ParImpar() {
    // Declara la variable numero
    val numero = 42

    // Usa if como expresión evaluando el operador módulo
    val resultado = if (numero % 2 == 0) "Par" else "Impar"

    // Imprime el resultado
    println("El número $numero es: $resultado")
}

fun ejercicio4_NumeroPrimo() {
    val numero = 17
    var esPrimo = true

    // Verifica si el número es menor o igual a 1
    if (numero <= 1) {
        esPrimo = false
    } else {
        // Usa un for loop para buscar divisores
        for (i in 2 until numero) {
            // Si encuentra un divisor, no es primo
            if (numero % i == 0) {
                esPrimo = false
                break // Rompemos el ciclo si ya encontramos que no es primo
            }
        }
    }

    // Imprime el resultado
    if (esPrimo) {
        println("El número $numero ES primo")
    } else {
        println("El número $numero NO es primo")
    }
}

fun ejercicio5_SumaPares() {
    var suma = 0

    // Usa un for loop del 1 al 100
    for (i in 1..100) {
        // Verifica si i es par y súmalo
        if (i % 2 == 0) {
            suma += i
        }
    }

    // Imprime el resultado
    println("La suma de números pares del 1 al 100 es: $suma")
}

fun ejercicio6_Factorial() {
    val numero = 5
    var factorial: Long = 1

    // Usa un for loop de 1 hasta numero
    for (i in 1..numero) {
        factorial *= i
    }

    // Imprime el resultado
    println("El factorial de $numero es: $factorial")
}

fun ejercicio7_Palindromo() {
    val palabra = "oxxo"

    // Verifica si es palindromo comparando con su versión invertida
    val esPalindromo = palabra == palabra.reversed()

    // Usa if para crear el mensaje
    val resultado = if (esPalindromo) "ES un palindromo" else "NO es un palindromo"

    // Imprime el resultado
    println("La palabra '$palabra' $resultado")
}

// FUNCIÓN MAIN - NO MODIFICAR (Solo se actualizó el nombre del estudiante)
fun main() {
    println("=".repeat(50))
    println("TALLER 1: KOTLIN FUNDAMENTALS")
    println("Nombre: Carlos Manuel Botero Patiño")
    println("=".repeat(50))
    println()

    println("--- Ejercicio 1: Conversor de Temperatura ---")
    ejercicio1_Temperatura()
    println()

    println("--- Ejercicio 2: Calculadora de IMC ---")
    ejercicio2_IMC()
    println()

    println("--- Ejercicio 3: Número Par o Impar ---")
    ejercicio3_ParImpar()
    println()

    println("--- Ejercicio 4: Números Primos ---")
    ejercicio4_NumeroPrimo()
    println()

    println("--- Ejercicio 5: Suma de Números Pares ---")
    ejercicio5_SumaPares()
    println()

    println("--- Ejercicio 6: Factorial ---")
    ejercicio6_Factorial()
    println()

    println("--- Ejercicio 7: Palindromo ---")
    ejercicio7_Palindromo()
    println()

    println("=".repeat(50))
    println("FIN DEL TALLER")
    println("=".repeat(50))
}
package com.universidad.talleres
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState); enableEdgeToEdge()
  setContent { MaterialTheme { Scaffold { p -> Column(Modifier.padding(p).verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
   Text("Kotlin básico", style = MaterialTheme.typography.headlineMedium)
   val imc = 70.0 / (1.75 * 1.75)
   val resultados = listOf(
    "Temperatura: 25 °C = "+(25.0*9/5+32)+" °F",
    "IMC: %.2f — Peso normal".format(imc),
    "42 es "+if(42%2==0) "par" else "impar",
    "17 es primo: "+(2 until 17).none { 17%it==0 },
    "Suma pares 1–100: "+(1..100).filter { it%2==0 }.sum(),
    "Factorial de 5: "+(1..5).fold(1L) { a,n -> a*n },
    "oxxo es palíndromo: "+("oxxo"=="oxxo".reversed())
   )
   resultados.forEach { Card(Modifier.fillMaxWidth()) { Text(it, Modifier.padding(16.dp)) } }
  } } } }
 }
}

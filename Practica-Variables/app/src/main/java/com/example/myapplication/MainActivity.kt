package com.example.myapplication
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
  setContent { MaterialTheme { Scaffold { p -> Column(Modifier.padding(p).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
   Text("Variables en Kotlin", style = MaterialTheme.typography.headlineMedium)
   Text("val conserva su valor; var permite reasignarlo.")
   var edad by rememberSaveable { mutableIntStateOf(20) }
   Text("Carlos Manuel Botero Patiño · $edad años")
   Button(onClick = { edad++ }) { Text("Incrementar edad") }
   Text("Los ejercicios completos de consola están en TallerClase02Kotlin.")
  } } } }
 }
}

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

fun miPresentacion(): String {
 val nombre = "Carlos Manuel Botero Patiño"
 val programa = "Ingeniería de Sistemas y Computación"
 val mensaje = "Soy $nombre, estudiante de $programa en la Universidad de Caldas"

 println(mensaje)
 android.util.Log.i("MiPresentacion", mensaje)

 return mensaje
}
class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState); enableEdgeToEdge()
  val presentacion = miPresentacion()
  setContent { MaterialTheme { Scaffold { padding ->
   Column(Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
    Text("Mi primera aplicación", style = MaterialTheme.typography.headlineMedium)
    Text(androidx.compose.ui.res.stringResource(R.string.saludo), style = MaterialTheme.typography.titleLarge)
    Card { Text(presentacion, Modifier.padding(20.dp)) }
    Text("Programación para Dispositivos Móviles · Universidad de Caldas")
   }
  } } }
 }
}

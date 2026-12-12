package com.ucaldas.perfil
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

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState); enableEdgeToEdge()
  setContent { MaterialTheme { Scaffold { p -> PerfilScreen(Modifier.padding(p)) } } }
 }
}
fun inicialesDe(nombre: String) = nombre.trim().split(Regex("\\s+")).filter { it.isNotBlank() }.take(2).joinToString("") { it.first().uppercase() }.ifBlank { "?" }
@Composable fun PerfilScreen(modifier: Modifier = Modifier) {
 var nombre by rememberSaveable { mutableStateOf("Carlos Manuel Botero Patiño") }
 var publicaciones by rememberSaveable { mutableIntStateOf(0) }
 var editando by rememberSaveable { mutableStateOf(false) }
 var borrador by rememberSaveable { mutableStateOf(nombre) }
 var nuevoLogro by rememberSaveable { mutableStateOf("") }
 // ArrayList<String> es guardable en Bundle. Siempre se reasigna para notificar a Compose.
 var logros by rememberSaveable { mutableStateOf(arrayListOf("Mi primera aplicación Android")) }
 Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
  Text("Mi perfil", style = MaterialTheme.typography.headlineLarge)
  Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
   Box(Modifier.size(72.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer), contentAlignment = Alignment.Center) {
    Text(inicialesDe(nombre), style = MaterialTheme.typography.headlineMedium)
   }
   Column(Modifier.weight(1f)) {
    Text(nombre.ifBlank { "Usuario sin nombre" }, style = MaterialTheme.typography.headlineSmall)
    Text("Ingeniería de Sistemas y Computación", style = MaterialTheme.typography.bodyMedium)
   }
  }
  OutlinedButton(onClick = { borrador = nombre; editando = !editando }) { Text(if(editando) "Cancelar edición" else "Editar nombre") }
  AnimatedVisibility(editando) {
   Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
    OutlinedTextField(borrador, { borrador = it }, label = { Text("Nombre") }, singleLine = true, modifier = Modifier.fillMaxWidth())
    Button(onClick = { nombre = borrador.trim().ifBlank { "Usuario sin nombre" }; editando = false }) { Text("Guardar") }
   }
  }
  Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
   Text("Publicaciones", style = MaterialTheme.typography.titleLarge)
   Text(publicaciones.toString(), style = MaterialTheme.typography.displayMedium)
   Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
    OutlinedButton(onClick = { if(publicaciones>0) publicaciones-- }, enabled = publicaciones>0) { Text("−") }
    Button(onClick = { publicaciones++ }) { Text("+") }
   }
  } }
  Text("Mis logros", style = MaterialTheme.typography.titleLarge)
  logros.forEach { logro -> Card(Modifier.fillMaxWidth()) { Text(logro, Modifier.padding(16.dp)) } }
  OutlinedTextField(nuevoLogro, { nuevoLogro = it }, label = { Text("Nuevo logro") }, singleLine = true, modifier = Modifier.fillMaxWidth())
  Button(onClick = { logros = ArrayList(logros + nuevoLogro.trim()); nuevoLogro = "" }, enabled = nuevoLogro.isNotBlank()) { Text("Agregar logro") }
 }
}

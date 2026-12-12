package com.universidad.catalogomvvm.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.universidad.catalogomvvm.CatalogoViewModel
import com.universidad.catalogomvvm.ui.components.CardMode
import com.universidad.catalogomvvm.ui.components.HeroCard

@Composable fun AppNavigation(vm: CatalogoViewModel = viewModel()) {
 // Este ViewModel pertenece a la Activity, por encima del NavHost: lista y detalle comparten estado.
 val elementos by vm.elementos.collectAsStateWithLifecycle()
 val cargando by vm.cargando.collectAsStateWithLifecycle()
 val total by vm.totalFavoritos.collectAsStateWithLifecycle()
 val nav = rememberNavController()
 var busqueda by rememberSaveable { mutableStateOf("") }
 var categoria by rememberSaveable { mutableStateOf("Todas") }
 val scroll = rememberLazyListState()
 NavHost(navController = nav, startDestination = "lista") {
  composable("lista") {
   Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
    Text("Catálogo de héroes", style = MaterialTheme.typography.headlineMedium)
    Text("MVVM · $total favoritos")
    OutlinedTextField(busqueda, {busqueda=it}, label={Text("Buscar personaje")}, singleLine=true, modifier=Modifier.fillMaxWidth())
    Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
     FilterChip(categoria=="Todas", {categoria="Todas"}, label={Text("Todos")})
     FilterChip(categoria=="Favoritos", {categoria="Favoritos"}, label={Text("Favoritos")})
    }
    if(cargando) { CircularProgressIndicator(); Text("Cargando personajes…") }
    else {
     val filtrados=elementos.filter { it.nombre.contains(busqueda,ignoreCase=true) && (categoria!="Favoritos" || it.esFavorito) }
     if(filtrados.isEmpty()) Text("No hay personajes que coincidan.")
     LazyColumn(state=scroll, verticalArrangement=Arrangement.spacedBy(12.dp), modifier=Modifier.weight(1f)) {
      items(filtrados,key={it.id}) { heroe ->
       HeroCard(hero=heroe,mode=CardMode.COMPACT,esFavorito=heroe.esFavorito,
        onToggleFavorito={vm.marcarFavorito(heroe.id)},
        onClick={nav.navigate("detalle/"+heroe.id){launchSingleTop=true}})
      }
     }
    }
   }
  }
  composable("detalle/{id}",arguments=listOf(navArgument("id"){type=NavType.IntType})) { entry ->
   val heroe=elementos.firstOrNull { it.id==entry.arguments?.getInt("id") }
   LazyColumn(contentPadding=PaddingValues(16.dp),verticalArrangement=Arrangement.spacedBy(16.dp)) {
    if(cargando) item { CircularProgressIndicator() }
    else if(heroe==null) item { Text("Personaje no encontrado") }
    else {
     item { HeroCard(hero=heroe,mode=CardMode.DETAILED,esFavorito=heroe.esFavorito,onToggleFavorito={vm.marcarFavorito(heroe.id)}) }
     item { Text(heroe.categoria); Text(heroe.descripcionLarga) }
    }
    item { Button(onClick={nav.popBackStack()}) {Text("Volver")} }
   }
  }
 }
}

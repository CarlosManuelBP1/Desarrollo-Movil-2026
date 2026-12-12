package com.universidad.catalogomvvm
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.universidad.catalogomvvm.model.Nombres
import com.universidad.catalogomvvm.model.listaNombres
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CatalogoViewModel : ViewModel() {
 private val _elementos = MutableStateFlow<List<Nombres>>(emptyList())
 val elementos: StateFlow<List<Nombres>> = _elementos.asStateFlow()
 private val _cargando = MutableStateFlow(true)
 val cargando: StateFlow<Boolean> = _cargando.asStateFlow()
 val totalFavoritos: StateFlow<Int> = elementos.map { lista -> lista.count { it.esFavorito } }
  .stateIn(viewModelScope, SharingStarted.Eagerly, 0)
 init {
  viewModelScope.launch {
   delay(1000)
   _elementos.value = listaNombres
   _cargando.value = false
  }
 }
 fun marcarFavorito(id: Int) {
  _elementos.update { lista -> lista.map { if(it.id==id) it.copy(esFavorito = !it.esFavorito) else it } }
 }
}

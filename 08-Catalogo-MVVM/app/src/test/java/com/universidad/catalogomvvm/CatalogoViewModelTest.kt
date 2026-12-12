package com.universidad.catalogomvvm
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.Assert.*
import org.junit.Test
@OptIn(ExperimentalCoroutinesApi::class)
class CatalogoViewModelTest {
 @Test fun cargaYFavoritoCompartido() = runTest {
  Dispatchers.setMain(StandardTestDispatcher(testScheduler))
  try {
   val vm = CatalogoViewModel()
   assertTrue(vm.cargando.value)
   assertTrue(vm.elementos.value.isEmpty())
   advanceUntilIdle()
   assertFalse(vm.cargando.value)
   assertEquals(12, vm.elementos.value.size)
   val id=vm.elementos.value.first().id
   vm.marcarFavorito(id); runCurrent()
   assertTrue(vm.elementos.value.first {it.id==id}.esFavorito)
   assertEquals(1,vm.totalFavoritos.value)
   vm.marcarFavorito(id); runCurrent()
   assertFalse(vm.elementos.value.first {it.id==id}.esFavorito)
   assertEquals(0,vm.totalFavoritos.value)
   vm.marcarFavorito(-1)
   assertEquals(12,vm.elementos.value.size)
  } finally { Dispatchers.resetMain() }
 }
}

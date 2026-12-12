package clase03
import clase03.actividad1_basicos.*
import clase03.actividad2_condicionales_null.*
import clase03.actividad3_poo.Producto
import org.junit.Test
import org.junit.Assert.*
class ActividadesTest {
 @Test fun limitesImc() { assertEquals("Normal",clasificarIMC(24.99)); assertEquals("Sobrepeso",clasificarIMC(25.0)); assertEquals("Obesidad",clasificarIMC(30.0)) }
 @Test(expected=IllegalArgumentException::class) fun alturaCero() { calcularIMC(70.0,0.0) }
 @Test fun envio() { assertEquals(12000,costoEnvioConCupon(149999,null)); assertEquals(0,costoEnvioBase(150000)); assertEquals(0,costoEnvioConCupon(100000,"ENVIOGRATIS")); assertEquals(162000,totalCompra(180000,null,true)) }
 @Test fun inventario() { val p=Producto("A",2,3); assertFalse(p.vender(-1)); assertFalse(p.vender(4)); assertEquals(3,p.stock); assertTrue(p.vender(3)); assertEquals(0,p.stock); assertFalse(p.reponer(-1)); assertTrue(p.reponer(2)); assertEquals(4,p.valorInventario); val copia=p.copy(); copia.vender(1); assertEquals(2,p.stock) }
}

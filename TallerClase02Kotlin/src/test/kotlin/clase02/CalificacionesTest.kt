package clase02
import org.junit.Test
import org.junit.Assert.*
class CalificacionesTest {
 @Test fun limites() { assertEquals("F",clasificarNota(59)); assertEquals("D",clasificarNota(60)); assertEquals("C",clasificarNota(70)); assertEquals("B",clasificarNota(80)); assertEquals("A",clasificarNota(90)); assertEquals("A",clasificarNota(100)) }
 @Test fun promedioVacioYDecimal() { assertNull(promedio(emptyList())); assertEquals(83.4,promedio(listOf(85,92,67,78,95))!!,0.001) }
 @Test(expected=IllegalArgumentException::class) fun notaInvalida() { clasificarNota(101) }
 @Test fun entradaInvalida() { assertNull(edadSegura("abc")); assertNull(edadSegura("")); assertNull(edadSegura(null)); assertNull(edadSegura("-1")); assertEquals(25,edadSegura("25")) }
}

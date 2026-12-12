package clase03.actividad3_poo
data class Producto(val nombre: String, val precio: Int, var stock: Int) {
 init { require(precio>=0); require(stock>=0) }
 fun vender(cantidad: Int): Boolean {
  if(cantidad<=0 || cantidad>stock) return false
  stock-=cantidad; return true
 }
 fun reponer(cantidad: Int): Boolean {
  if(cantidad<=0 || stock>Int.MAX_VALUE-cantidad) return false
  stock+=cantidad
  return true
 }
 val valorInventario: Int get()=Math.multiplyExact(precio,stock)
}
fun ejecutar() {
 val inventario=mutableListOf(Producto("Teclado",120_000,15),Producto("Mouse",45_000,30),Producto("Monitor",850_000,4))
 inventario[0].vender(3)
 inventario[1].vender(50)
 inventario[2].reponer(2)
 inventario.forEach { println("${it.nombre}: stock=${it.stock}, valor=${it.valorInventario}") }
 println("Valor total del inventario: "+inventario.sumOf {it.valorInventario})
 val original=Producto("Teclado",120_000,15)
 val enOferta=original.copy(precio=95_000)
 println(original); println(enOferta)
}

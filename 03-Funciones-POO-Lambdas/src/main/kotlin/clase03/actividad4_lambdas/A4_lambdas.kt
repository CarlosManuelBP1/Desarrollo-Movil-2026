package clase03.actividad4_lambdas
data class Producto(val nombre: String, val precio: Int, val disponible: Boolean)
fun filtrarProductos(productos: List<Producto>, criterio: (Producto)->Boolean) = productos.filter(criterio)
fun transformarProductos(productos: List<Producto>, transformar: (Producto)->String) = productos.map(transformar)
fun <T> List<T>.contarSi(criterio: (T)->Boolean): Int = count(criterio)
val catalogo=listOf(Producto("Teclado",120_000,true),Producto("Mouse",45_000,true),Producto("Monitor",850_000,false),Producto("Cable USB",15_000,true),Producto("Webcam",95_000,false))
fun ejecutar() {
 println("Disponibles: "+filtrarProductos(catalogo){it.disponible}.map {it.nombre})
 println("Económicos: "+filtrarProductos(catalogo){it.precio<100_000}.map {it.nombre})
 println("Caros: "+filtrarProductos(catalogo){it.precio>=100_000}.map {it.nombre})
 println("Ofertas: "+filtrarProductos(catalogo){it.disponible && it.precio<100_000}.map {it.nombre})
 println("Disponibles: "+catalogo.contarSi {it.disponible})
 println("Baratos: "+catalogo.contarSi {it.precio<50_000})
}

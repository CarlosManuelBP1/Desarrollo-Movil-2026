package clase03.actividad2_condicionales_null
fun costoEnvioBase(subtotal: Int): Int { require(subtotal>=0); return if(subtotal>=150_000) 0 else 12_000 }
fun costoEnvioConCupon(subtotal: Int, cupon: String?): Int {
 val base=costoEnvioBase(subtotal)
 val gratis=cupon?.trim()?.uppercase()=="ENVIOGRATIS"
 return if(gratis) 0 else base
}
fun descuentoPremium(subtotal: Int, esPremium: Boolean): Int {
 require(subtotal>=0)
 return if(esPremium) (subtotal*0.10).toInt() else 0
}
fun totalCompra(subtotal: Int, cupon: String?, premium: Boolean): Int {
 require(subtotal>=0)
 val descuento=descuentoPremium(subtotal,premium)
 return subtotal-descuento+costoEnvioConCupon(subtotal,cupon)
}
fun ejecutar() {
 for(cupon in listOf("ENVIOGRATIS",null,"OTRO")) {
  cupon?.let { println("Cupón aplicado: $it") }
  println("Envío: "+costoEnvioConCupon(100_000,cupon))
  println("Total: "+totalCompra(100_000,cupon,false))
 }
 val subtotal=180_000; val cupon="ENVIOGRATIS"; val premium=false
 cupon.let { println("Cupón aplicado: $it") }
 println("Subtotal: $subtotal")
 println("Descuento: "+descuentoPremium(subtotal,premium))
 println("Envío: "+costoEnvioConCupon(subtotal,cupon))
 println("TOTAL: "+totalCompra(subtotal,cupon,premium))
}

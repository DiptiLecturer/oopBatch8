//Product Validation
class Product(val name: String, price: Double) {
    var printedPrice=price
    init {
        if (price < 0.0) {
            println("price cannot be negative")
           this.printedPrice = 0.0
        }else{
            this.printedPrice = price
        }
        println("Price = ${this.printedPrice}")
    }
}
fun main() {
    val productOne = Product("Soap", -3.0)
    val productTwo = Product("Soap", 13.0)
}
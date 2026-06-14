class Dhaka(A:Int,B:Int,C:Int) {
    init {
        val sum = A + B + C
        println("Sum: $sum")
        println( sub(10,7))
    }
    fun sub(a:Int,b:Int):Int {
        return a-b
    }
}
fun main() {
    val a= Dhaka(10,20,30)
}

